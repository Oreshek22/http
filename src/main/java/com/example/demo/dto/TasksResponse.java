package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class TasksResponse {
    @JsonProperty("upload_url")
    private String uploadUrl;

    @JsonProperty("tasks_id")
    private List<String> tasksId;

    public TasksResponse(String uploadUrl, List<String> tasksId) {
        this.uploadUrl = uploadUrl;
        this.tasksId = tasksId;
    }

    public String getUploadUrl() { return uploadUrl; }
    public List<String> getTasksId() { return tasksId; }
}
