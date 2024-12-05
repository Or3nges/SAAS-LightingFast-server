package be.howest.adria.application.taskly;

import be.howest.adria.application.contracts.EventNotifier;
import be.howest.adria.application.contracts.repositories.UserRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.User;

public class CreateUser implements UseCase<Void> {

    private final UserRepository userRepository;
    private final OutputPort<CreateUserOutput> outputPort;

    private final EventNotifier eventNotifier;

    public CreateUser(UserRepository userRepository, OutputPort<CreateUserOutput> outputPort, EventNotifier eventNotifier) {
        this.userRepository = userRepository;
        this.outputPort = outputPort;
        this.eventNotifier = eventNotifier;
    }

    @Override
    public void execute(Void input) {
        User user = User.create();
        userRepository.save(user);
        outputPort.present(new CreateUserOutput(user.getId()));
        eventNotifier.publish("User created");
    }
}
