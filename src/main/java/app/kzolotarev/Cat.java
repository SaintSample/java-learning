package app.kzolotarev;

public class Cat extends Animal implements IFlyable{
    public String catColor;

    public Cat(int age, int weight, String name, String color)
    {
        super(age, weight, name);

        this.catColor = color;
    }

    @Override
    public String speak() {
        return String.format("%s говоит мяу", this.name);
    }

    @Override
    public void flyForward() {
        System.out.println("Я лечу");
    }
}
