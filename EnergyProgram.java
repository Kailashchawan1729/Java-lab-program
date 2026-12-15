abstract class EnergySource {
    private int sourceId;
    private String sourceName;
    private double energyGenerated;

    public EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    public double getEnergyGenerated() {
        return energyGenerated;
    }

    public void display() {
        System.out.println("source id:" + sourceId);
        System.out.println("source name:" + sourceName);
        System.out.println("energy generated:" + energyGenerated + "kwh");
        System.out.printf("efficiency:%.2f%%%n", calculateEfficiency());
    }

    public abstract double calculateEfficiency();
}

class SolarEnergy extends EnergySource {
    public SolarEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (getEnergyGenerated() / 5000.0) * 100;
    }
}

class WindEnergy extends EnergySource {
    public WindEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (getEnergyGenerated() / 8000.0) * 100;
    }
}

public class EnergyProgram {
    public static void main(String[] args) {
        EnergySource s = new SolarEnergy(101, "solar farm", 4000);
        s.display();
        System.out.println();
        EnergySource w = new WindEnergy(102, "wind farm", 5000);
        w.display();
    }
}
