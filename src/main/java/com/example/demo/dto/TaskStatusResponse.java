package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskStatusResponse {
    @JsonProperty("task_id")
    private String taskId;
    private String status;           // processing | done | fail
    @JsonProperty("result_url")
    private String resultUrl;        // если done
    private String error;            // если fail

    public TaskStatusResponse(String taskId, String status, String resultUrl, String error) {
        this.taskId = taskId;
        this.status = status;
        this.resultUrl = resultUrl;
        this.error = error;
    }

    // удобные фабричные методы
    public static TaskStatusResponse processing(String id) {
        return new TaskStatusResponse(id, "processing", null, null);
    }

    public static TaskStatusResponse done(String id, String url) {
        return new TaskStatusResponse(id, "done", url, null);
    }

    public static TaskStatusResponse fail(String id, String err) {
        return new TaskStatusResponse(id, "fail", null, err);
    }

    // геттеры
    public String getTaskId() { return taskId; }
    public String getStatus() { return status; }
    public String getResultUrl() { return resultUrl; }
    public String getError() { return error; }
}
