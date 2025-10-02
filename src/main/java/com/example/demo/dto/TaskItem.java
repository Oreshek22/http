package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class TaskItem {
    @NotBlank
    private String name;        // например, "convert"
    private List<Object> metadata;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Object> getMetadata() { return metadata; }
    public void setMetadata(List<Object> metadata) { this.metadata = metadata; }
}
