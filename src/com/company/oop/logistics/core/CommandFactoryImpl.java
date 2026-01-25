package com.company.oop.logistics.core;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.enums.CommandType;
import com.company.oop.logistics.core.contracts.CommandFactory;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.utils.ParsingHelpers;

public class CommandFactoryImpl implements CommandFactory {

    private static final String INVALID_COMMAND_ERROR = "Invalid command with name: %s";


    @Override
    public Command createCommandFactoryFromCommandName(String commandAsAString, LogisticsRepository logisticsRepository) {
        CommandType commandType = ParsingHelpers.tryParseEnum(commandAsAString, CommandType.class, String.format(INVALID_COMMAND_ERROR, commandAsAString));

        switch (commandType) {
            case CREATEDELIVERYPACKAGE:
            case CREATEDELIVERYROUTE:
            case SEARCHROUTE:
            case UPDATEDELIVERYROUTE:
            case VIEWROUTES:
            case VIEWPACKAGES:
            case VIEWTRUCKS:
                throw new RuntimeException("Not implemented yet!");
            default:
                throw new IllegalArgumentException(String.format(INVALID_COMMAND_ERROR, commandAsAString));
        }
    }


}
