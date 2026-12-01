
abstract class EnergySource
{
    int SourceID;
    String SourceName;
    double EnergyGenerated;

    EnergySource(int id, String name, double energy)
    {
        SourceID = id;
        SourceName = name;
        EnergyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display()
    {
        System.out.println("Source ID: " + SourceID);
        System.out.println("Source Name: " + SourceName);
        System.out.println("Energy Generated: " + EnergyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource
{
    SolarEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }

    double calculateEfficiency()
    {
        return (EnergyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource
{
    WindEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }

    double calculateEfficiency()
    {
        return (EnergyGenerated / 8000) * 100;
    }
}

class EnergyDemo
{
    public static void main(String args[])
    {
        EnergySource e;

        e = new SolarEnergy(101, "Solar Panel", 4000);

        System.out.println("Solar Energy Details");
        e.display();

        e = new WindEnergy(102, "Wind Turbine", 6000);

        System.out.println("\nWind Energy Details");
        e.display();
    }
}
