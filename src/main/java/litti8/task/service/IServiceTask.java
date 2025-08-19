package litti8.task.service;

import litti8.task.model.Task;

import java.util.List;

public interface IServiceTask {

    public List<Task> getTask();

    public Task findTaskById(Integer taskId);

    public void saveTask(Task task);

    public void deleteTask(Task task);
}
