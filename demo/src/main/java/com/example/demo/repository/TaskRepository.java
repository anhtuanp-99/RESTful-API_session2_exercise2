package com.example.demo.repository;

import com.example.demo.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        // Khởi tạo 10 task giả lập
        tasks.add(new Task(1L, "Viết báo cáo", "Báo cáo tuần", "HIGH", "john_doe"));
        tasks.add(new Task(2L, "Fix bug #123", "Lỗi đăng nhập", "HIGH", "jane_smith"));
        tasks.add(new Task(3L, "Thiết kế database", "Sơ đồ ERD", "MEDIUM", "admin"));
        tasks.add(new Task(4L, "Viết unit test", "Test service layer", "MEDIUM", "john_doe"));
        tasks.add(new Task(5L, "Deploy lên server", "Deploy bản v1.2", "HIGH", "admin"));
        tasks.add(new Task(6L, "Họp team", "Họp sprint planning", "LOW", "jane_smith"));
        tasks.add(new Task(7L, "Code review", "Review PR của John", "MEDIUM", "admin"));
        tasks.add(new Task(8L, "Viết tài liệu API", "Swagger doc", "LOW", "john_doe"));
        tasks.add(new Task(9L, "Tối ưu query", "Tối ưu truy vấn DB", "HIGH", "jane_smith"));
        tasks.add(new Task(10L, "Update dependencies", "Cập nhật libs mới", "LOW", "admin"));
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }
}
