package computers;

import computers.api.IComputerFactory;

public class Main {
    public static void main(String[] args) {

        // Try "IBM", "APPLE", or "AMIGA"
        IComputerFactory factory = ComputerFactorySelector.select("APPLE");
        Computer c = new Computer(factory);
        c.specs();
    }
}
