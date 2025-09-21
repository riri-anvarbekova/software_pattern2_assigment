package Abstract_Factory;

public class BoeingFactory implements AirplaneFactoryAbstract {
    @Override
    public Plane createPassengerPlane() {
        return new Boeing777();
    }
}
