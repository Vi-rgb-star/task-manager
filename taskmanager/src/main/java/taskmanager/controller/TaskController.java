package taskmanager.controller;

import  java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import taskmanager.entity.Task;
import taskmanager.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    @Autowired
    private TaskService taskService;

    //Create task API
    @PostMapping

    public Task createTask(@RequestBody Task task){
    return taskService.createTask(task);
}
//Get All tasks API
@GetMapping
public List<Task>getAllTasks(){
return taskService.getAllTasks();
}
}

