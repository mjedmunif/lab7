package org.example.lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab7.Api.ApiResponse;
import org.example.lab7.Model.Assignment;
import org.example.lab7.Service.AssignmentSystem;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentSystem assignmentSystem;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAssignments(){
        if (assignmentSystem.getAllAssignments().isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("you dont have assignments"));
        }
        return ResponseEntity.status(200).body(assignmentSystem.getAllAssignments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewAssignments(@RequestBody @Valid Assignment assignment , Errors errors){

            if(errors.hasErrors()){
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }
            assignmentSystem.addNewAssignment(assignment);
            return ResponseEntity.status(200).body(new ApiResponse("added new assignment successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id , @RequestBody @Valid Assignment assignment , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(200).body(message);
        }
        boolean isUpdated = assignmentSystem.updateAssignment(id , assignment);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("updated assignment successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable String id ){
        boolean isDeleted = assignmentSystem.deleteAssignment(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted assignment successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("not found"));
    }

    @GetMapping("/dueToday")
    public ResponseEntity<?> assignmentDueToday(){
        if (assignmentSystem.assignmentsDueToday().isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("there are no assignments due today"));
        }
        return ResponseEntity.status(200).body(assignmentSystem.assignmentsDueToday());
    }

    @GetMapping("/countAssignment")
    public ResponseEntity<?> countOfAssignment(){
        if (assignmentSystem.countOfAssignment() == 0){
            return ResponseEntity.status(404).body(new ApiResponse("you have no assignment"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("you have " + assignmentSystem.countOfAssignment() + " assignments" ));
    }

    @GetMapping("/assignmentWithDays/{days}")
    public ResponseEntity<?> getAssignmentWithinDays(@PathVariable int days){
        if (assignmentSystem.getAssignmentWithinDays(days).isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("there are no assignment during these days"));
        }
        return ResponseEntity.status(200).body(assignmentSystem.getAssignmentWithinDays(days));
    }

    @GetMapping("/courseAssignment/{course}")
    public ResponseEntity<?> getAssignmentSameCourse(@PathVariable String course){
        if (assignmentSystem.getAssignmentHasSameCourse(course).isEmpty()){
        return ResponseEntity.status(404).body(new ApiResponse("this course has no assignment"));
        }
        return ResponseEntity.status(200).body(assignmentSystem.getAssignmentHasSameCourse(course));
    }

    @GetMapping("/searchByTitle/{title}")
    public ResponseEntity<?> getAssignmentByTitle(@PathVariable String title){
        if (assignmentSystem.getAssignmentByTitle(title).isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("there is no assignment with this title"));
        }
        return ResponseEntity.status(200).body(assignmentSystem.getAssignmentByTitle(title));
    }
}
