package com.tw.step.rover.roversystem;

import com.tw.step.rover.boundary.InfinitePlateau;
import com.tw.step.rover.boundary.Plateau;
import com.tw.step.rover.commands.MoveCommand;
import com.tw.step.rover.commands.RoverCommands;
import com.tw.step.rover.commands.TurnLeftCommand;
import com.tw.step.rover.position.Coordinate;
import com.tw.step.rover.position.Direction;
import com.tw.step.rover.position.Navigator;
import com.tw.step.rover.rover.Rover;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoverSystemTest {
    @Test
    void shouldExecuteCommandsForAddedRover() {
        RoverSystem roverSystem = new RoverSystem();
        Rover rover = new Rover(new Coordinate(0, 0), Direction.N);
        RoverCommands commands = new RoverCommands();
        commands.add(new MoveCommand(Navigator.create(), new InfinitePlateau()));

        roverSystem.addRover(rover);
        roverSystem.addCommands(commands);
        roverSystem.execute();

        assertEquals("0 1 N LIVE", roverSystem.toString());
    }

    @Test
    void shouldExecuteTurnCommandsForLiveRover() {
        RoverSystem roverSystem = new RoverSystem();
        Rover rover = new Rover(new Coordinate(0, 0), Direction.N);
        RoverCommands commands = new RoverCommands();
        commands.add(new TurnLeftCommand(Navigator.create(), new InfinitePlateau()));

        roverSystem.addRover(rover);
        roverSystem.addCommands(commands);
        roverSystem.execute();

        assertEquals("0 0 W LIVE", roverSystem.toString());
    }

    @Test
    void shouldNotExecuteMoveCommandsForLiveRover() {
        RoverSystem roverSystem = new RoverSystem();
        Rover rover = new Rover(new Coordinate(0, 0), Direction.N);
        RoverCommands commands = new RoverCommands();

        Plateau plateau =  new Plateau(new Coordinate(0,0),new Coordinate(1,1));
        Navigator navigator = Navigator.create();

        commands.add(new MoveCommand(navigator,plateau));
        commands.add(new MoveCommand(navigator,plateau));

        roverSystem.addRover(rover);
        roverSystem.addCommands(commands);
        roverSystem.execute();

        assertEquals("0 1 N LOSS", roverSystem.toString());
    }
}
