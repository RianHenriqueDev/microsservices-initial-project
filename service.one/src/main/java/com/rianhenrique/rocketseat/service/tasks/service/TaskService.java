package com.rianhenrique.rocketseat.service.tasks.service;

import com.rianhenrique.rocketseat.service.tasks.dto.NotificationRequest;
import com.rianhenrique.rocketseat.service.tasks.entities.TasksEntity;
import com.rianhenrique.rocketseat.service.tasks.repositories.NotificationClient;
import com.rianhenrique.rocketseat.service.tasks.repositories.TasksRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private TasksRepository tasksRepository;
    private NotificationClient notificationClient;


    public TaskService(TasksRepository tasksRepository, NotificationClient notificationClient) {
        this.tasksRepository = tasksRepository;
        this.notificationClient = notificationClient;
    }

    public void sendNotificationDueTasks() {
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1);
        List<TasksEntity> tasks = tasksRepository.findTasksDueWithinDeadline(tomorrow);

        for (TasksEntity task : tasks) {
            NotificationRequest request = new NotificationRequest("Sua tarefa está prestes a vencer: " + task.getTitle(), task.getEmail());
           this.notificationClient.sendNotification(request);
            task.setNotified(true);
            this.tasksRepository.save(task);
        }
    }
}
