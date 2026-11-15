import DuckApp.*;

public class Main {
    public static void main(String[] args) {
        seperator();

        Duck mallard = new MallardDuck();

        mallard.performFly();
        mallard.performQuack();
        mallard.display();
        mallard.swim();

        mallard.setFlyBehavior(new FlyRocketPowered());

        seperator();

        mallard.performFly();

        seperator();

    }

    private static void seperator() {
        System.out.println("\n\n=====================================\n");
    }
}