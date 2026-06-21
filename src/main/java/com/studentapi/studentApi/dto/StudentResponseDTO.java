package com.studentapi.studentApi.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class StudentResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String Email;
    private int age;


}
