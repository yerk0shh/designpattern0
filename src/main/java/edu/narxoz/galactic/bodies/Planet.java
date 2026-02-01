package edu.narxoz.galactic.bodies;

public class Planet extends CelestialBody {
    private String athmosphereType;

    public Planet(String name, double x, double y, String athmosphereType ) {
        super(name, x, y);
        this.athmosphereType = athmosphereType;
    }

    public String getAthmosphereType() {
        return athmosphereType;
    }
}
