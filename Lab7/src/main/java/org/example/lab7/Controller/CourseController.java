package org.example.lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab7.Api.ApiResponse;
import org.example.lab7.Model.Course;
import org.example.lab7.Service.CourseSystem;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseSystem courseSystem;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses(){
        if (courseSystem.getAllCourses().isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("your study schedule is empty"));
        }
        return ResponseEntity.status(200).body(courseSystem.getAllCourses());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addNewCourse(@RequestBody @Valid Course course , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        courseSystem.addNewCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("added course successfully"));
    }

    @PutMapping("/update/{crn}")
    public ResponseEntity<?> updateCourse(@PathVariable String crn , @RequestBody @Valid Course course , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean updated = courseSystem.updateCourses(crn , course);
        if (updated){
            return ResponseEntity.status(200).body(new ApiResponse("updated course successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("not found"));
    }


    @DeleteMapping("/delete/{crn}")
    public ResponseEntity<?> deleteCourse(@PathVariable String crn ){

        boolean deleted = courseSystem.deleteCourses(crn);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Not found"));
    }

    @GetMapping("/searchByInstructorName/{name}")
    public ResponseEntity<?> getCoursesByInstructorName(@PathVariable String name){
        if (courseSystem.getCoursesByInstructorName(name).isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("There is no instructor by that name"));
        }
        return ResponseEntity.status(200).body(courseSystem.getCoursesByInstructorName(name));
    }

    @GetMapping("/countOfCourses")
    public ResponseEntity<?> getCountOfCourse(){
        if (courseSystem.countOfCourse() == 0 ){
            return ResponseEntity.status(404).body(new ApiResponse("you have no course"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("you have " + courseSystem.countOfCourse() + " courses"));
    }


    @GetMapping("/coursesByCollege/{college}")
    public ResponseEntity<?> getCoursesByCollege(@PathVariable String college){
        if (courseSystem.getCourseByCollege(college).isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("college "+ college +" has not yet released its course schedule for this semester"));
        }
        return ResponseEntity.status(200).body(courseSystem.getCourseByCollege(college));
    }

    @GetMapping("/searchBuKeyword/{keyword}")
    public ResponseEntity<?> searchInDescriptionByKeyword(@PathVariable String keyword){
        if (courseSystem.searchInDescriptionByKeyword(keyword).isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("sorry! there is no courses has same your keyword"));
        }
        return ResponseEntity.status(200).body(courseSystem.searchInDescriptionByKeyword(keyword));
    }


}
