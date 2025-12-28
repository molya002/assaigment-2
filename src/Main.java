public class Main {
    public static void main(String[] args) {

        Zoo zoo = new Zoo();

        Animal a1 = new Animal("Leo", "Lion", 5);
        Animal a2 = new Mammal("Molly", "Monkey", 2, true);

        zoo.addAnimal(a1);
        zoo.addAnimal(a2);

        zoo.showAnimals();
    }
}
