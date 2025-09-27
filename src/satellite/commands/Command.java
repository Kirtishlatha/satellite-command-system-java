package satellite.commands;


import satellite.Satellite;
import satellite.exceptions.SatelliteException;

public interface Command {
    void execute(Satellite satellite) throws SatelliteException;
}