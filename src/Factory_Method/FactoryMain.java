package Factory_Method;

public class FactoryMain {
    public static void main(String[] args) {
        AirplaneFactory factory = new AirplaneFactory();

        Airplane boeing = factory.createAirplane("boeing777");
        Airplane airbus = factory.createAirplane("airbusa380");

        boeing.fly();
        airbus.fly();
    }
}
