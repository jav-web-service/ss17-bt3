package com.bt3;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service("taskService")
public class TaskService {

    public boolean isTaskOwner(UUID taskId, String username) {
        // Giả lập logic kiểm tra
        return true;
    }

    public String getTaskCreator(UUID taskId) {
        // Giả lập logic lấy creator
        return "some_username";
    }
}
