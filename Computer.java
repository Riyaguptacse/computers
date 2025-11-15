package computers;

import computers.api.*;

import java.util.List;

public class Computer {

    private final ICPU cpu;
    private final IRAM ram;
    private final IStorage storage;
    private final IMotherboard motherboard;
    private final IComputerCase computerCase;
    private final List<IPeripheral> peripherals;

    public Computer(IComputerFactory factory) {
        this.cpu = factory.createCPU();
        this.ram = factory.createRAM();
        this.storage = factory.createStorage();
        this.motherboard = factory.createMotherboard();
        this.computerCase = factory.createCase();
        this.peripherals = factory.createPeripherals();
    }

    public void specs() {
        System.out.println("CPU:         " + cpu.getClass().getSimpleName());
        System.out.println("RAM:         " + ram.getClass().getSimpleName());
        System.out.println("Storage:     " + storage.getClass().getSimpleName());
        System.out.println("Motherboard: " + motherboard.getClass().getSimpleName());
        System.out.println("Case:        " + computerCase.getClass().getSimpleName());
        System.out.println("Peripherals:");
        for (IPeripheral p : peripherals) {
            System.out.println("  - " + p.getClass().getSimpleName());
        }
    }
}
