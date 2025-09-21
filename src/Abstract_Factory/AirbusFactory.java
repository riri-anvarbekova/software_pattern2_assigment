package Abstract_Factory;

public class AirbusFactory implements AirplaneFactoryAbstract {
    @Override
    public Plane createPassengerPlane() {
        return new AirbusA380();
    }
}

