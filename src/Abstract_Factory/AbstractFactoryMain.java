package Abstract_Factory;

public class AbstractFactoryMain {
    public static void main(String[] args) {
        AirplaneFactoryAbstract boeingFactory = new BoeingFactory();
        Plane boeing777 = boeingFactory.createPassengerPlane();
        boeing777.accommodates();

        AirplaneFactoryAbstract airbusFactory = new AirbusFactory();
        Plane airbusA380 = airbusFactory.createPassengerPlane();
        airbusA380.accommodates();
    }
}

