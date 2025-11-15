package computers.apple;

import computers.api.*;
import computers.apple.impl.*;

import java.util.Arrays;
import java.util.List;

public class AppleMacFactory implements IComputerFactory {

    @Override
    public ICPU createCPU() { return new MacCpu(); }

    @Override
    public IRAM createRAM() { return new MacRam(); }

    @Override
    public IStorage createStorage() { return new MacStorage(); }

    @Override
    public IMotherboard createMotherboard() { return new MacMotherboard(); }

    @Override
    public IComputerCase createCase() { return new MacComputerCase(); }

    @Override
    public List<IPeripheral> createPeripherals() {
        return Arrays.asList(
                new MacKeyboard(),
                new MacMonitor()
        );
    }
}
