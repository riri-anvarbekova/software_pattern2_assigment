package Factory_Method;

public class Boeing777 implements Airplane {
    private int engines = 2; // 2 двигателя

    @Override
    public void fly() {
        System.out.println("Boeing 777 fly on " + engines + " engines.");
    }
}

