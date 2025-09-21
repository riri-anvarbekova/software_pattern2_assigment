package Factory_Method;

public class AirbusA380 implements Airplane {
    private int engines = 4; // 4 двигателя

    @Override
    public void fly() {
        System.out.println("Airbus A320 fly on " + engines + "engines");
    }
}

