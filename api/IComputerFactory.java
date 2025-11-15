package computers.api;

import java.util.List;

public interface IComputerFactory {
    ICPU createCPU();
    IRAM createRAM();
    IStorage createStorage();
    IMotherboard createMotherboard();
    IComputerCase createCase();
    List<IPeripheral> createPeripherals();
}
