package com.nana.meu_planner.repository;

import com.nana.meu_planner.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TaskRepository extends JpaRepository<Task, Long> {

}