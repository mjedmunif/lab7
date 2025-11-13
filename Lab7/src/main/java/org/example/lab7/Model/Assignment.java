package org.example.lab7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Assignment {

    @NotEmpty(message = "id must be not empty")
    private String id;

    @NotEmpty(message = "title must be not empty")
    private String title;

    @NotEmpty(message = "course must be not empty")
    private String course;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "date must be future of present")
    private LocalDate deadline;

    @NotNull(message = "max grade must be not empty")
    @Min(value = 5 , message = "grade Must be greater than 5")
    @Max(value = 25 , message = "grade must be less than 25")
    private int maxGrade;

}
