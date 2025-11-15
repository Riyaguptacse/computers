package computers;

import computers.api.IComputerFactory;
import computers.ibm.IBMPCFactory;
import computers.apple.AppleMacFactory;
import computers.amiga.AmigaFactory;

public class ComputerFactorySelector {

    public static IComputerFactory select(String family) {
        return switch (family.toUpperCase()) {
            case "IBM" -> new IBMPCFactory();
            case "APPLE" -> new AppleMacFactory();
            case "AMIGA" -> new AmigaFactory();
            default -> throw new IllegalArgumentException("Unknown family: " + family);
        };
    }
}
