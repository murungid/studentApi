package com.studentapi.studentApi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name= "students")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private int age;
}
