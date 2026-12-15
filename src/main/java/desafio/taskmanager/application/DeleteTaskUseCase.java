package desafio.taskmanager.application;

import desafio.taskmanager.domain.TaskId;
import desafio.taskmanager.domain.TaskNotFoundException;
import desafio.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteTaskUseCase {
    private final TaskRepository repository;

    public DeleteTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public void execute(TaskId taskId){
        if (repository.findById(taskId).isEmpty()){
            throw new TaskNotFoundException(taskId);
        }

        repository.delete(taskId);
    }
}
