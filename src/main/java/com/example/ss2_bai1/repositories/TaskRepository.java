package com.example.ss2_bai1.repositories;

import com.example.ss2_bai1.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        tasks.add(new Task(1, "Thiết kế cơ sở dữ liệu", "Thiết kế ERD cho dự án quản lý công việc", "HIGH", 1));
        tasks.add(new Task(2, "Khởi tạo Spring Boot", "Tạo cấu trúc dự án chuẩn 3-Layer Architecture", "HIGH", 2));
        tasks.add(new Task(3, "Cấu hình Spring Security", "Thiết lập phân quyền đăng nhập cho các API", "MEDIUM", 1));
        tasks.add(new Task(4, "Xây dựng RESTful API User", "Tạo các endpoint CRUD cho tài khoản", "MEDIUM", 2));
        tasks.add(new Task(5, "Xây dựng RESTful API Task", "Tạo các endpoint CRUD cho công việc", "HIGH", 3));
        tasks.add(new Task(6, "Viết Unit Test cho Service", "Kiểm thử các phương thức trong UserService và TaskService", "LOW", 3));
        tasks.add(new Task(7, "Tích hợp Swagger OpenAPI", "Tạo tài liệu hướng dẫn cho API", "LOW", 2));
        tasks.add(new Task(8, "Tối ưu hóa truy vấn Database", "Đánh index cho các trường tìm kiếm thường xuyên", "MEDIUM", 1));
        tasks.add(new Task(9, "Sửa lỗi CORS", "Cho phép Frontend truy cập vào Backend API", "HIGH", 3));
        tasks.add(new Task(10, "Deploy dự án lên Server", "Đưa ứng dụng lên môi trường thử nghiệm", "MEDIUM", 1));
    }

    public  List<Task> findAll (){
        return  tasks;
    }
    public  void  createdTask ( Task newTask){
        System.out.println(newTask.toString());
        tasks.add(newTask);
    }
}