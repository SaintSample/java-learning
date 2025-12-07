package app.kzolotarev;

public class Animal {
    public int age;
    public int weight;
    public String name;

    Animal(int age, int weight, String name)
    {
        this.age = age;
        this.weight = weight;
        this.name = name;
    }

    public String speak()
    {
        return "Some animal sound";
    }

    public void moveForward()
    {
        System.out.printf("%s сделал шаг вперед%n", this.name);
    }


    public void moveBackward()
    {
        System.out.printf("%s сделал шаг назад%n", this.name);
    }


    public void moveLeft()
    {
        System.out.printf("%s сделал шаг влево%n", this.name);
    }


    public void moveRight()
    {
        System.out.printf("%s сделал шаг вправо%n", this.name);
    }
}
