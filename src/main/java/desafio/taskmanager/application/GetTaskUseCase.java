package desafio.taskmanager.application;

import desafio.taskmanager.application.output.TaskOutput;
import desafio.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class GetTaskUseCase {
    private final TaskRepository repository;

    public GetTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public List<TaskOutput> execute(){
        return repository.findAll().stream().map(TaskOutput::from).toList();
    }

}
