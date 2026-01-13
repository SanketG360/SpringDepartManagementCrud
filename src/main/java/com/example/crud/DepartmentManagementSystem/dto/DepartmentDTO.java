package com.example.crud.DepartmentManagementSystem.dto;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {
    private  Long id;
    @NotNull(message = "title should not be blank")
    @NotEmpty(message = "title should not be empty")
    private  String title;


    private  boolean isActive;
    private LocalDate createdAt;

}
