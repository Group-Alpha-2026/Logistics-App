package com.company.oop.logistics;

import com.company.oop.logistics.core.LogisticsEngineImpl;
import com.company.oop.logistics.core.contracts.Engine;

public class StartUp {
    public static void main(String[] args) {

        Engine engine = new LogisticsEngineImpl();

        engine.start();

    }
}
