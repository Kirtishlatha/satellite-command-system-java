package satellite.commands;

import satellite.Satellite;

public class ActivatePanelsCommand implements Command {
    @Override
    public void execute(Satellite satellite) {
        satellite.activatePanels();
    }

    @Override
    public String toString() {
        return "activatePanels()";
    }
}