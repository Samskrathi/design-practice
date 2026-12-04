package sam.learning.command;

import java.util.Arrays;
import java.util.List;

public interface Command {

    boolean matches(String input);

    void execute(String input);

    default String getCommand(String input) {

        //register tantia email password
        //tokenize ["tantia", "email", "password"]
        return getTokens(input).getFirst();
    }

    default List<String> getTokens(String input) {
        return Arrays.asList(input.split(" "));
    }

}
