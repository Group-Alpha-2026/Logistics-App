package com.company.oop.logistics.utils;

import com.company.oop.logistics.models.VehicleImpl;
import com.company.oop.logistics.models.contracts.Identifiable;

import java.awt.print.Printable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ListingHelpers {

    public static <T extends Identifiable> String elementsToSting(Map<Integer, T> elementsMap) {


        List<String> result = new ArrayList<>();
        for (T element : elementsMap.values()) {
            result.add(element.toString().trim());
        }
        String delimiter = System.lineSeparator() + System.lineSeparator();

        return String.join(delimiter, result).trim();
    }

    public static <T extends Identifiable> String elementsToSting(List<T> elementsList) {


        List<String> result = new ArrayList<>();
        for (T element : elementsList) {
            result.add(element.toString().trim());
        }
        String delimiter = System.lineSeparator() + System.lineSeparator();

        return String.join(delimiter, result).trim();
    }

}
