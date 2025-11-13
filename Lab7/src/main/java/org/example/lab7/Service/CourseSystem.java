package org.example.lab7.Service;


import org.example.lab7.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseSystem {

    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getAllCourses(){
        return courses;
    }

    public void addNewCourse(Course course){
        courses.add(course);
    }

    public boolean updateCourses(String crn , Course course){
        for (int i = 0 ; i < courses.size() ; i++){
            if (courses.get(i).getCrn().equals(crn)){
                courses.set(i , course);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourses(String crn){
        for (int i = 0 ; i < courses.size() ; i++){
            if (courses.get(i).getCrn().equals(crn)){
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Course> getCoursesByInstructorName(String name){
        ArrayList<Course> instructor = new ArrayList<>();
        for (Course c : courses){
            if (c.getInstructorName().equals(name)){
                instructor.add(c);
            }
        }
        return instructor;
    }

    public int countOfCourse(){
        int count = 0;
        for (Course c : courses){
            count += 1;
        }
        return count;
    }

    public ArrayList<Course> getCourseByCollege(String college){
        ArrayList<Course> coursesByCollege = new ArrayList<>();
        for (Course c : courses){
            if (c.getCollege().equals(college)){
                coursesByCollege.add(c);
            }
        }
        return coursesByCollege;
    }

    public ArrayList<Course> searchInDescriptionByKeyword(String keyword){
        ArrayList<Course> hasKeyword = new ArrayList<>();
        for (Course c : courses){
            if (c.getDescription().contains(keyword)){
                hasKeyword.add(c);
            }
        }
        return hasKeyword;
    }
}
