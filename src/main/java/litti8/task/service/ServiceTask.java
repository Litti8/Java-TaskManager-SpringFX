package litti8.task.service;

import litti8.task.model.Task;
import litti8.task.repository.RepositoryTask;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ServiceTask implements IServiceTask{

    private final RepositoryTask repositoryTask;

    public ServiceTask(RepositoryTask repositoryTask) {
        this.repositoryTask = repositoryTask;
    }

    @Override
    public List<Task> getTask() {
        return repositoryTask.findAll();
    }

    @Override
    public Task findTaskById(Integer taskId) {

        return repositoryTask.findById(taskId).orElse(null);
    }

    @Override
    @Transactional
    public void saveTask(Task task) {

        repositoryTask.save(task);
    }

    @Override
    @Transactional
    public void deleteTask(Task task) {

        repositoryTask.delete(task);
    }
}
