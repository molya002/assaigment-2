public class Mammal extends Animal {
    private boolean hasFur;

    public Mammal(String name, String species, int age, boolean hasFur) {
        super(name, species, age);
        this.hasFur = hasFur;
    }

    @Override
    public String toString() {
        return super.toString() + ", fur: " + hasFur;
    }
}

