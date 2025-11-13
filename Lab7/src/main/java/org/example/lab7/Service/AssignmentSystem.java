package org.example.lab7.Service;

import org.example.lab7.Model.Assignment;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class AssignmentSystem {

    ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAllAssignments(){
        return assignments;
    }

    public void addNewAssignment(Assignment assignment){
        assignments.add(assignment);
    }

    public boolean updateAssignment(String id , Assignment assignment){
        for (int i = 0 ; i < assignments.size() ; i++){
            if (assignments.get(i).getId().equalsIgnoreCase(id)){
                assignments.set(i , assignment);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAssignment(String id){
        for (int i = 0 ; i < assignments.size() ; i++){
            if (assignments.get(i).getId().equalsIgnoreCase(id)){
                assignments.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Assignment> getAssignmentWithinDays(int days){
        LocalDate now = LocalDate.now();
        LocalDate pastDate = now.minusDays(days);
        ArrayList<Assignment> assignmentWithinDays = new ArrayList<>();

        for (Assignment a : assignments){
            if (a.getDeadline().isAfter(pastDate) && a.getDeadline().isBefore(now)){
                assignmentWithinDays.add(a);
            }
        }
        return assignmentWithinDays;
    }


    public ArrayList<Assignment> assignmentsDueToday(){
        ArrayList<Assignment> assignmentsDueToday = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Assignment s : assignments){
            if (s.getDeadline().equals(today)){
                assignmentsDueToday.add(s);
            }
        }
        return assignmentsDueToday;
    }

    public int countOfAssignment(){
        int count = 0;
        for (Assignment a : assignments){
            count += 1;
        }
        return count;
    }

    public ArrayList<Assignment> getAssignmentByTitle(String title){
        ArrayList<Assignment> getByTitle = new ArrayList<>();
        for (Assignment a : assignments){
            if (a.getTitle().equalsIgnoreCase(title)){
                getByTitle.add(a);
            }
        }
        return getByTitle;
    }

    public ArrayList<Assignment> getAssignmentHasSameCourse(String course){
        ArrayList<Assignment> sameCourse = new ArrayList<>();
        for (Assignment a : assignments){
            if (a.getCourse().equalsIgnoreCase(course)){
                sameCourse.add(a);
            }
        }
        return sameCourse;
    }


}
