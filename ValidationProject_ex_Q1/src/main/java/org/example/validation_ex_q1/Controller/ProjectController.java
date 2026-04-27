package org.example.validation_ex_q1.Controller;

import jakarta.validation.Valid;
import org.example.validation_ex_q1.ApiResponse.ApiResponse;
import org.example.validation_ex_q1.Model.Project;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/add")
    public ResponseEntity<?> addProject(@Valid @RequestBody Project project, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("Project added successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getProjects() {
        if(projects.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Projects not found"));
        }
        return ResponseEntity.status(200).body(projects);
    }

    @PutMapping("/put/{index}")
    public ResponseEntity<?> updateProject(@PathVariable int index, @Valid @RequestBody Project project, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (index < 0 || index >= projects.size()) {
            return ResponseEntity.status(400).body(new ApiResponse("Project not found at this index"));
        }
        projects.set(index, project);
        return ResponseEntity.status(200).body(new ApiResponse("Project updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteProject(@PathVariable int index) {
        if (index < 0 || index >= projects.size()) {
            return ResponseEntity.status(400).body(new ApiResponse("Project not found"));
        }
        projects.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Project deleted successfully"));
    }

    @PutMapping("/change-status/{index}")
    public ResponseEntity<?> changeStatus(@PathVariable int index, @RequestBody String newStatus) {
        if (index < 0 || index >= projects.size()) {
            return ResponseEntity.status(400).body(new ApiResponse("Project not found"));
        }

        String currentStatus = projects.get(index).getStatus();

        if (currentStatus.equalsIgnoreCase("Not Started")) {
            if (newStatus.equalsIgnoreCase("in Progress")) {
                projects.get(index).setStatus("in Progress");
            } else {
                return ResponseEntity.status(400).body(new ApiResponse("From 'Not Started', you can only move to 'in Progress'"));
            }
        }
        else if (currentStatus.equalsIgnoreCase("in Progress")) {
            if (newStatus.equalsIgnoreCase("Completed")) {
                projects.get(index).setStatus("Completed");
            } else {
                return ResponseEntity.status(400).body(new ApiResponse("From 'in Progress', you can only move to 'Completed'"));
            }
        }
        else if (currentStatus.equalsIgnoreCase("Completed")) {
            return ResponseEntity.status(400).body(new ApiResponse("Project is already Completed and cannot be changed"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Status updated to " + projects.get(index).getStatus()));
    }


    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchTitle(@PathVariable String title) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(projects.get(i));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No project found with this title"));
    }

    @GetMapping("/company/{name}")
    public ResponseEntity<?> getByCompany(@PathVariable String name) {
        ArrayList<Project> foundProjects = new ArrayList<>();
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getCompanyName().equalsIgnoreCase(name)) {
                foundProjects.add(projects.get(i));
            }
        }

        if (foundProjects.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No projects found for this company"));
        }
        return ResponseEntity.status(200).body(foundProjects);
    }
}

