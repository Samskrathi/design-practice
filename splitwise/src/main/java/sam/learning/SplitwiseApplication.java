package sam.learning;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import sam.learning.command.*;
import sam.learning.dto.CreateExpenseDto;

import java.util.Scanner;

@SpringBootApplication
@EnableJpaAuditing
public class SplitwiseApplication implements CommandLineRunner {

    private CommandExecutor commandExecutor;
    private Scanner scanner;

    public SplitwiseApplication(CommandExecutor commandExecutor,
                                CreateUserCommand command,
                                CreateGroupCommand groupCommand,
                                CreateUserExpenseCommand userExpenseCommand,
                                CreateGroupExpenseCommand groupExpenseCommand,
                                CreateExpenseCommand createExpenseCommand
    ) {
        this.scanner =  new Scanner(System.in);
        this.commandExecutor = commandExecutor;
        this.commandExecutor.addCommand(command);
        this.commandExecutor.addCommand(groupCommand);
        this.commandExecutor.addCommand(userExpenseCommand);
        this.commandExecutor.addCommand(groupExpenseCommand);
        this.commandExecutor.addCommand(createExpenseCommand);
    }

    public static void main(String[] args) {
        SpringApplication.run(SplitwiseApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        while (true) {
            System.out.println("Enter command:");
            String command = scanner.nextLine();
            commandExecutor.execute(command);
        }

    }
}

//create group and expense commands
