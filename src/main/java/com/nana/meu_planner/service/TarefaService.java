package com.nana.meu_planner.service;
import com.nana.meu_planner.model.Task;
import com.nana.meu_planner.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {
    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Object getTaskById(id Task){
        return taskRepository.findById(id);
    }

}