package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.view.ViewRoutesCommand;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ViewRoutesCommandTests {



    @Test
    public void should_Throw_Exception_when_No_Routes(){


        LogisticsRepository logisticsRepository = new LogisticsRepositoryImpl();
        ViewRoutesCommand command = new ViewRoutesCommand(logisticsRepository);

        String result = command.execute(List.of());

        Assertions.assertEquals(CommandsConstants.NO_ROUTES_CREATED, result);


    }
}
