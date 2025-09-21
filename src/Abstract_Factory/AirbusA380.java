package Abstract_Factory;

public class AirbusA380 implements Plane {
    private int max_capacity = 868;

    @Override
    public void accommodates() {
        System.out.println("Airbus A380 can accommodate a maximum of " + max_capacity + " passengers.");
    }
}

