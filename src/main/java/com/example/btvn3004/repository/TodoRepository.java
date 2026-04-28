package com.example.btvn3004.repository;

import com.example.btvn3004.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

//data jpa tự tạo CRUD: save(),findAll(), findById(), deleteById()
//phải sdung interface
public interface TodoRepository extends JpaRepository<Todo,Long> {
}
