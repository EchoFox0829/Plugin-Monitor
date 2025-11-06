package io.level114.domain;

public final class Player {
    private String name;
    private String uuid;
    private double power;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }

    public double getPower() { return power; }
    public void setPower(double power) { this.power = power; }
}
