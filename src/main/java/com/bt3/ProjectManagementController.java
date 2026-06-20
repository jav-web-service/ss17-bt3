package com.bt3;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProjectManagementController {

    // Giả định TaskService được inject thông qua @Autowired hoặc Constructor
    @org.springframework.beans.factory.annotation.Autowired
    private TaskService taskService;

    @PostMapping("/projects")
    @PreAuthorize("hasRole('PO')")
    public String createProject() {
        return "Dự án mới đã được tạo bởi Product Owner.";
    }

    @PutMapping("/sprints/{id}")
    @PreAuthorize("hasRole('SM')")
    public String manageSprint(@PathVariable UUID id) {
        return "Sprint " + id + " đã được quản lý bởi Scrum Master.";
    }

    @PutMapping("/tasks/{taskId}/status")
    // Chỉ DEV hoặc QA được phép cập nhật VÀ họ phải là chủ sở hữu (owner) của task đó
    @PreAuthorize("(hasRole('DEV') or hasRole('QA')) and @taskService.isTaskOwner(#taskId, authentication.name)")
    public String updateTaskStatus(@PathVariable UUID taskId) {
        // Logic cập nhật trạng thái task
        return "Trạng thái tác vụ " + taskId + " đã được cập nhật.";
    }

    @DeleteMapping("/tasks/{taskId}")
    // PO được quyền xóa mọi task HOẶC người tạo task đó mới được xóa
    @PreAuthorize("hasRole('PO') or @taskService.getTaskCreator(#taskId) == authentication.name")
    public String deleteTask(@PathVariable UUID taskId) {
        return "Tác vụ " + taskId + " đã được xóa.";
    }

    // --- Các phương thức hỗ trợ giả định trong TaskService ---
    // Bạn có thể hình dung các phương thức này sẽ được gọi từ PreAuthorize
    // public boolean isTaskOwner(UUID taskId, String username) { /* ... */ return true; }
    // public String getTaskCreator(UUID taskId) { /* ... */ return "some_username"; }
}
