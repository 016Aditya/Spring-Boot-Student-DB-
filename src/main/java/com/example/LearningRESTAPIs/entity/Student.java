package com.example.LearningRESTAPIs.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data               // ✅ getters + setters + equals + hashCode + toString
@NoArgsConstructor  // ✅ ModelMapper needs this to instantiate
@AllArgsConstructor // ✅ useful for manual object creation
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;
}