package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Data
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotNull(message = "Name Cannot Be Empty")
    private String name;

    @NotNull(message = "City Cannot Be Empty")
    private String city;

    @NotNull(message = "Age Cannot Be Empty")
    private int age;

    @NotNull(message = "Marks Cannot Be Empty")
    private int marks;

    @NotNull(message = "Department Cannot Be Empty")
    private String department;

}
