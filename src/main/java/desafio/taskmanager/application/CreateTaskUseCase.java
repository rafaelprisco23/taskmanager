package desafio.taskmanager.application;

import desafio.taskmanager.application.input.CreateTaskInput;
import desafio.taskmanager.application.output.TaskOutput;
import desafio.taskmanager.domain.Task;
import desafio.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {
    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }


    public TaskOutput execute(CreateTaskInput input){
        var task = new Task(input.title(), input.description());
        var saved = repository.save(task);
        return TaskOutput.from(saved);

    }
}
