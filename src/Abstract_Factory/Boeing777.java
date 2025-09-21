package Abstract_Factory;

public class Boeing777 implements Plane {
    private int max_capacity = 451;

    @Override
    public void accommodates() {
        System.out.println("Boeing 777 can accommodate a maximum of " + max_capacity + " passengers.");
    }
}

