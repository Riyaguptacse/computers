package computers.ibm;

import computers.api.*;
import computers.ibm.impl.*;

import java.util.Arrays;
import java.util.List;

public class IBMPCFactory implements IComputerFactory {

    @Override
    public ICPU createCPU() { return new IBMCpu(); }

    @Override
    public IRAM createRAM() { return new IBMRam(); }

    @Override
    public IStorage createStorage() { return new IBMStorage(); }

    @Override
    public IMotherboard createMotherboard() { return new IBMMotherboard(); }

    @Override
    public IComputerCase createCase() { return new IBMComputerCase(); }

    @Override
    public List<IPeripheral> createPeripherals() {
        return Arrays.asList(
                new IBMKeyboard(),
                new IBMMonitor()
        );
    }
}
