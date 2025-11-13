package org.example.lab7.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "crn must be not empty")
    private String crn;

    @NotEmpty(message = "name must be not empty")
    private String name;

    @NotEmpty(message = "description must be not be empty")
    private String description;

    @NotEmpty
    @Pattern(regexp = "^computer science|engineering|science$" , message = "choice between computer science or engineering or science")
    private String college;

    @NotEmpty(message = "instructor must be not empty")
    private String instructorName;
}
