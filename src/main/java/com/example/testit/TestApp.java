package com.example.testit;

import org.junit.jupiter.api.Test;  
import org.springframework.beans.factory.annotation.Autowired;  
import org.springframework.boot.test.context.SpringBootTest;

import com.example.testit.model.Task;
import com.example.testit.service.TaskService;  

 
@SpringBootTest  
public class TestApp {  
 
    @Autowired  
    private TaskService taskService;  
 
    @Test  
    void testOrderCreation() {  
        Task task = taskService.createTask();  
        assert task.getId() != null;  
    
    }  
}  