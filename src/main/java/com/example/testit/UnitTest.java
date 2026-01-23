package com.example.testit;



import com.example.testit.controller.TaskController;
import com.example.testit.service.TaskService;
import com.example.testit.model.Task;
import com.example.testit.adapter.user;
import org.hibernate.annotations.TimeZoneStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;


import com.fasterxml.jackson.databind.ObjectMapper;

@WebMVCTest(TaskController.class)


public class UnitTest {
    

    
    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @MockBean private TaskService service;

    @Test
    public void testAddTask() throws Exception { // renvoie 400
        Task newTask = new Task();
 
        String requestBody = objectMapper.writeValueAsString(newTask);
 
        mockMvc.perform(post().contentType("application/json")
                .content(requestBody))
                .andExpect(status().isBadRequest())
                .andDo(print())
        ;
    }

    @Test
    public void testDeleteTask() throws Exception { // renvoie 404
        Long Id = 123L;
        String requestURI = "/" + Id;
 
    Mockito.doThrow(UserNotFoundException.class).when(service).delete(Id);;
 
    mockMvc.perform(delete(requestURI))
        .andExpect(status().isNotFound())
        .andDo(print());
    }

    @Test
    public void testGetById() throws Exception {
        Long Id = 123L;
        String requestURI = "/" + Id;
 
    Mockito.when(service.get(Id)).thenThrow(UserNotFoundException.class);
 
    mockMvc.perform(get(requestURI))
        .andExpect(status().isNotFound())
        .andDo(print());
    }

    @Test
    public void testGetByUserId() throws Exception {
        Long userId = 123L;
        String requestURI = "/user/" + userId;
 
    Mockito.when(service.get(userId)).thenThrow(UserNotFoundException.class);
 
    mockMvc.perform(get(requestURI))
        .andExpect(status().isNotFound())
        .andDo(print());

    }
}