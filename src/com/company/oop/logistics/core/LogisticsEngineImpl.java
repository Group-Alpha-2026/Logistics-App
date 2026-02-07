package com.company.oop.logistics.core;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.*;
import com.company.oop.logistics.core.repositories.DistanceRepositoryImpl;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import com.company.oop.logistics.core.repositories.VehicleRepositoryImpl;
import com.company.oop.logistics.models.enums.City;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class LogisticsEngineImpl implements Engine {

    private static final String TERMINATION_COMMAND = "Exit";
    private static final String EMPTY_COMMAND_ERROR = "Command can not be empty!";

    private final CommandFactory commandFactory;
    private final LogisticsRepository logisticsRepository;
    private final VehicleRepository vehicleRepository;
//    private final DistanceRepository distanceRepository;



    public LogisticsEngineImpl(){

        this.commandFactory =new CommandFactoryImpl();
        this.logisticsRepository = new LogisticsRepositoryImpl();
        this.vehicleRepository = new VehicleRepositoryImpl();
//        this.distanceRepository = new DistanceRepositoryImpl();
    }


    @Override
    public void start() {
        Scanner scanner = new Scanner(System.in);
        while(true) {


            try {

                String input = scanner.nextLine();
                if (input.isBlank()) {
                    System.out.println(EMPTY_COMMAND_ERROR);
                    continue;
                }
                if (input.equalsIgnoreCase(TERMINATION_COMMAND)) {
                    break;
                }
                processCommand(input);
            } catch (Exception e) {
                System.out.println(e.getMessage());

            }
        }
    }

    // The method is extracting the command.
    // Creating a command form commandFactory.
    // Then extracting the parameters from the input and assigning the to the list of stings,
    // Executes parameters
    // Prints the result
    private void processCommand(String input){

        String commandName = extractCommandName(input);
        Command command = commandFactory.createCommandFactoryFromCommandName(commandName, logisticsRepository, vehicleRepository);
        List<String> parameters = extractCommandParameters(input);
        String executeResult = command.execute(parameters);
        System.out.println(executeResult);

    }



    // Extracts only the first word of the input which is the command.
    private String extractCommandName(String input){return input.split(" ")[0];}

    // returns parameters as a list of strings. It extracts everything without the first word which is command.
    private List<String> extractCommandParameters(String input){

        String[] commandParts = input.split(" ");

        return new ArrayList<>(Arrays.asList(commandParts).subList(1, commandParts.length));
    }

}
