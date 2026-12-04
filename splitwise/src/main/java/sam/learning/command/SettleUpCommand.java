package sam.learning.command;

import static sam.learning.command.Commands.SETTLE_UP;

public class SettleUpCommand implements Command {
    @Override
    public boolean matches(String input) {
        return getCommand(input).equals(SETTLE_UP);
    }

    @Override
    public void execute(String input) {

    }
}
