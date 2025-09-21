package Factory_Method;

public class AirplaneFactory {
    public Airplane createAirplane(String model) {
        switch (model.toLowerCase()) {
            case "boeing777":
                return new Boeing777();
            case "airbusa380":
                return new AirbusA380();
            default:
                throw new IllegalArgumentException("Unknown model: " + model);
        }
    }
}


