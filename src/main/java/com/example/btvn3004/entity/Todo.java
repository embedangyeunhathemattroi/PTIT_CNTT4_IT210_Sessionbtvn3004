package com.example.btvn3004.entity;


import jakarta.persistence.*; //mappinf db
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "todos")//dat teb bang trong DB
@Getter
@Setter
@NoArgsConstructor //constructor rong
@AllArgsCon         //constructor full
public class Todo {
    @Id  //khoa chinh
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "noi dung khong dc de trong")
    private String content;

    @FutureOrPresent(message = "ngay phai lon hon hien tai")
    private LocalDate dueDate;

    private String status;   // DONE / TODO
    private String priority; // HIGH / MEDIUM / LOW
}
