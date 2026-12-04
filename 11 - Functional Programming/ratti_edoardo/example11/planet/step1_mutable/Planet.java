package example11.planet.step1_mutable;

import java.util.Date;

public final class Planet {
    private final String name;
    private final Date discovery;

    public Planet(String name, Date discovery) {
        this.name = name;
        this.discovery = discovery;
    }

    public String getName() {
        return name;
    }

    public Date getDiscovery() {
        return discovery;
    }

    public static void main(String[] args) {
        Date date = new Date(100);
        Planet neptune = new Planet("Neptune", date);

        // through the constructor argument
        date.setTime(200);
        System.out.println(neptune.getDiscovery().getTime());

        // through the getter
        neptune.getDiscovery().setTime(300);
        System.out.println(neptune.getDiscovery().getTime());
    }
}
