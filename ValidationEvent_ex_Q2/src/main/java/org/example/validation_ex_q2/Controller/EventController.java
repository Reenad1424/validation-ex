package org.example.validation_ex_q2.Controller;

import jakarta.validation.Valid;
import org.example.validation_ex_q2.ApiResponse.ApiResponse;
import org.example.validation_ex_q2.Model.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RestController
@RequestMapping("/api/v1/event")

public class EventController {
    ArrayList<Event> events =new ArrayList<>();


    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@Valid @RequestBody Event event, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(event.getEndDate().isBefore(event.getStartDate())) {
            return ResponseEntity.status(400).body(new ApiResponse("End date must be after start date"));
        }

        events.add(event);

        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully"));

    }

    @GetMapping("/get")
    public ResponseEntity<?> getEvents(){
        if(events.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Events not found"));
        }
        return ResponseEntity.status(200).body(events);
    }

    @PutMapping("/put/{index}")
    public ResponseEntity<?> updateEvent(@PathVariable int index, @Valid @RequestBody Event event, Errors errors){
        if(index < 0 || index >= events.size()){
            return ResponseEntity.status(400).body(new ApiResponse("event not found"));
        }
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(event.getEndDate().isBefore(event.getStartDate())) {
            return ResponseEntity.status(400).body(new ApiResponse("End date must be after start date"));
        }

        events.set(index, event);
        return ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEvent(@PathVariable int index){
        if(index < 0 || index >= events.size()){
            return ResponseEntity.status(400).body(new ApiResponse("event not found"));
        }
        events.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("event deleted successfully"));
    }

    @PutMapping("/change-capacity/{index}/{capacity}")
    public ResponseEntity<?> changeCapacity(@PathVariable int index, @PathVariable int capacity){
        if(index < 0 || index >= events.size()){
            return ResponseEntity.status(400).body(new ApiResponse("event not found"));
        }
        if(capacity <= 25) {
            return ResponseEntity.status(400).body(new ApiResponse("Capacity must be more than 25"));
        }

        events.get(index).setCapacity(capacity);
        return ResponseEntity.status(200).body(new ApiResponse("Capacity Changed successfully"));
    }
    @GetMapping("/search/{id}")
    public ResponseEntity<?> searchEvent(@PathVariable String id) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equalsIgnoreCase(id)) {
                return ResponseEntity.status(200).body(events.get(i));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }
}

