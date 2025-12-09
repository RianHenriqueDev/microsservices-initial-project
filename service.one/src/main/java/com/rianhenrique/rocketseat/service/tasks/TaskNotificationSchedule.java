package com.rianhenrique.rocketseat.service.tasks;

import com.rianhenrique.rocketseat.service.tasks.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskNotificationSchedule {


    private TaskService taskService;


    public TaskNotificationSchedule(TaskService taskService) {
        this.taskService = taskService;
    }

    @Scheduled(fixedRate = 60)
    public void runTask() {
    this.taskService.sendNotificationDueTasks();
    }
}
