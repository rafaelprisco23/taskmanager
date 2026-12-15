package desafio.taskmanager.application;

import desafio.taskmanager.application.input.UpdateTaskInput;
import desafio.taskmanager.application.output.TaskOutput;
import desafio.taskmanager.domain.TaskId;
import desafio.taskmanager.domain.TaskNotFoundException;
import desafio.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateTaskUseCase {
    private final TaskRepository repository;

    public UpdateTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskOutput execute(TaskId id, UpdateTaskInput input){
        var task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        task.update(input.title(), input.description(), input.status());
        var updated = repository.save(task);
        return TaskOutput.from(updated);
    }
}
