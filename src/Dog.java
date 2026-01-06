package clinic;

public class Dog extends Pet {

    private String breed;
    public Dog(int id, String name, int age, boolean vaccinated, String breed) {
        super(id, name, "Dog", age, vaccinated);
        this.breed = breed;
    }

    public String getBreed() { return breed; }

    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }

    @Override
    public String toString() {
        return super.toString() + ", breed=" + breed;
    }
}
