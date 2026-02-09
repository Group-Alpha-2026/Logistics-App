package com.company.oop.logistics.commands.view;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.RouteImpl;
import com.company.oop.logistics.utils.ListingHelpers;

import java.util.List;

public class ViewRoutesCommand implements Command {

    private List<RouteImpl> routes;

    public ViewRoutesCommand(LogisticsRepository logisticsRepository){
        routes = logisticsRepository.getRoutes();
    }

    @Override
    public String execute(List<String> parameters) {
        return ListingHelpers.elementsToSting(routes);
    }
}
