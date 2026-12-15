package desafio.taskmanager.infrastructure.http.request;

import desafio.taskmanager.application.input.UpdateTaskInput;
import desafio.taskmanager.domain.TaskStatus;

import java.util.Optional;

public record UpdateTaskRequest(
        Optional<String> title,
        Optional<String> description,
        Optional<String> status
) {
    public UpdateTaskInput toInput(){
        return new UpdateTaskInput(title,description,status.map(TaskStatus::valueOf));
    }
}
