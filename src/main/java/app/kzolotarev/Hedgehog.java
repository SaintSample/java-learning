package app.kzolotarev;

public class Hedgehog extends Animal {
    public int spikesCount;
    public boolean fogInTheHead;

    public Hedgehog(
            int age,
            int weight,
            String name,
            int spikesCount,
            boolean fogInTheHead
    ) {
        this.spikesCount = spikesCount;
        this.fogInTheHead = fogInTheHead;

        super(age, weight, name);
    }

    @Override
    public String speak() {
        return "Фырь-фырь";
    }
}
