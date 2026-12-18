package com.example.exercise13_q1.Controller;


import com.example.exercise13_q1.API.ApiResponse;
import com.example.exercise13_q1.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    ArrayList<Task> tasks = new ArrayList<>();

    @PostMapping("/add-task")
    public ApiResponse addTask(@RequestBody Task task){
        tasks.add(task);
        return new ApiResponse("Task add successfully");
    }

    @GetMapping("/get-tasks")
    public ArrayList<Task> getTasks(){
        return tasks;
    }


    @PutMapping("/update-task/{index}")
    public ApiResponse updateTask(@PathVariable int index , @RequestBody Task task){
        tasks.set(index, task);
        return new ApiResponse("Tas; update successfully");
    }


    @DeleteMapping("/delete-task/{index}")
    public ApiResponse deleteTask(@PathVariable int index){
        tasks.remove(index);
        return new ApiResponse("Task delete successfully");
    }


    @PutMapping("/status/{index}/{state}")
    public ApiResponse changeTaskStatus(@PathVariable int index , @PathVariable boolean state){
        tasks.get(index).setStatus(state);
        return new ApiResponse("Task status updated successfully");
    }



    @GetMapping("/get/{title}")
    public Task getTaskByTitle(@PathVariable String title){
        for (Task task:tasks){
            if (task.getTitle().equalsIgnoreCase(title)){
                return task;
            }
        }
        return null;
    }
}
