package satellite.commands;

import satellite.Satellite;
import satellite.exceptions.InactivePanelsException;

public class CollectDataCommand implements Command {

    @Override
    public void execute(Satellite satellite) throws InactivePanelsException {
        satellite.collectData();
    }

    @Override
    public String toString() {
        return "collectData()";
    }
}