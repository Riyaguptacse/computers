package computers.amiga;

import computers.api.*;
import computers.amiga.impl.*;

import java.util.Arrays;
import java.util.List;

public class AmigaFactory implements IComputerFactory {

    @Override
    public ICPU createCPU() { return new AmigaCpu(); }

    @Override
    public IRAM createRAM() { return new AmigaRam(); }

    @Override
    public IStorage createStorage() { return new AmigaStorage(); }

    @Override
    public IMotherboard createMotherboard() { return new AmigaMotherboard(); }

    @Override
    public IComputerCase createCase() { return new AmigaComputerCase(); }

    @Override
    public List<IPeripheral> createPeripherals() {
        return Arrays.asList(
                new AmigaKeyboard(),
                new AmigaMonitor()
        );
    }
}
