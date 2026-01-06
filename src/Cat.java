package clinic;

public class Cat extends Pet {

    private String color;

    public Cat(int id, String name, int age, boolean vaccinated, String color) {
        super(id, name, "Cat", age, vaccinated);
        this.color = color;
    }

    public String getColor() { return color; }

    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

    @Override
    public String toString() {
        return super.toString() + ", color=" + color;
    }
}

