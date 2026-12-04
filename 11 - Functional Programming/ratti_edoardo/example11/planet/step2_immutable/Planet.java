package example11.planet.step2_immutable;

import java.util.Date;

public final class Planet {
    private final String name;
    private final Date discovery;

    public Planet(String name, Date discovery) {
        this.name = name;
        // copy on the way in
        this.discovery = new Date(discovery.getTime());
    }

    public String getName() {
        return name;
    }

    public Date getDiscovery() {
        // copy on the way out
        return new Date(discovery.getTime());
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
