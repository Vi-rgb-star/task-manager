package taskmanager.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import taskmanager.entity.Task;
import taskmanager.repository.TaskRepository;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;

    //Create Task
    public Task createTask(Task task){
        return taskRepository.save(task);
    }
    //Get All Tasks
    public List<Task>getAllTasks(){
        return
         taskRepository.findAll();
    }

}
