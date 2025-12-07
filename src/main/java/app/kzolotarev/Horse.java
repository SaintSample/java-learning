package app.kzolotarev;

public class Horse extends Animal
{
    public int hairLength;

    public Horse(int age, int weight, String name, int hairLength) {
        this.hairLength = hairLength;

        super(age, weight, name);
    }

    @Override
    public String speak() {
        return "И-го-го";
    }
}
