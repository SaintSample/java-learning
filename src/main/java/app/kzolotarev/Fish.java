package app.kzolotarev;

public class Fish extends Animal implements IFlyable {

    Fish(int age, int weight, String name) {
        super(age, weight, name);
    }

    @Override
    public String speak() {
        return "";
    }

    @Override
    public void moveForward() {
        System.out.printf("%s плывет вперед%n", this.name);
    }


    @Override
    public void flyForward() {
        System.out.println("Я рыба и я лечу");
    }
}
