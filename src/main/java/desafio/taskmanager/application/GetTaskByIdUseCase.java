package desafio.taskmanager.application;

import desafio.taskmanager.application.output.TaskOutput;
import desafio.taskmanager.domain.TaskId;
import desafio.taskmanager.domain.TaskRepository;
import desafio.taskmanager.domain.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetTaskByIdUseCase {
        private final TaskRepository repository;

        public GetTaskByIdUseCase(TaskRepository repository)
        {
        this.repository = repository;
        }


        public TaskOutput execute(TaskId id){
            return repository.findById(id).map(TaskOutput::from).orElseThrow(() -> new TaskNotFoundException(id));
        }
    }

