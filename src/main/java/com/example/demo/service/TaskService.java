package com.example.demo.service;

import com.example.demo.dto.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class TaskService {
    private final Map<String, String> status = new ConcurrentHashMap<>();
    private final Map<String, String> result = new ConcurrentHashMap<>();
    private final Map<String, String> error = new ConcurrentHashMap<>();

    // Создание новых задач
    public TasksResponse createTasks(TasksRequest req) {
        String uploadUrl = "https://storage.example.com/upload/" + UUID.randomUUID();
        List<String> ids = new ArrayList<>();

        for (int i = 0; i < req.getTasks().size(); i++) {
            String id = String.valueOf(ThreadLocalRandom.current().nextInt(1000, 9999));
            ids.add(id);
            status.put(id, "processing"); // каждая новая задача стартует в состоянии "processing"
        }

        return new TasksResponse(uploadUrl, ids);
    }

    // Проверка статуса задачи
    public TaskStatusResponse getStatus(String id) {
        String s = status.get(id);

        // если задача не найдена
        if (s == null) {
            return TaskStatusResponse.fail(id, "task not found");
        }

        // если задача пока "processing", есть шанс перейти в другой статус
        if ("processing".equals(s)) {
            int roll = ThreadLocalRandom.current().nextInt(100);

            if (roll < 20) { // 20% вероятность ошибки
                s = "fail";
                error.put(id, "conversion error (mock)");
            } else if (roll < 60) { // 40% вероятность успешного завершения
                s = "done";
                result.put(id, "https://storage.example.com/result/" + id + ".mp4");
            }
            status.put(id, s);
        }

        // финальный возврат в зависимости от состояния
        return switch (s) {
            case "done" -> TaskStatusResponse.done(id, result.get(id));
            case "fail" -> TaskStatusResponse.fail(id, error.getOrDefault(id, "unknown error"));
            default -> TaskStatusResponse.processing(id);
        };
    }
}
