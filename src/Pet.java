package clinic;

public class Pet {

    private int id;
    private String name;
    private String species;
    private int age;
    private boolean vaccinated;

    public Pet(int id, String name, String species, int age, boolean vaccinated) {
        setId(id);
        setName(name);
        setSpecies(species);
        setAge(age);
        this.vaccinated = vaccinated;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }
    public boolean isVaccinated() { return vaccinated; }

    // Setters with validation
    public void setId(int id) { this.id = id > 0 ? id : 0; }
    public void setName(String name) { this.name = (name != null && !name.trim().isEmpty()) ? name : "Unknown"; }
    public void setSpecies(String species) { this.species = (species != null && !species.trim().isEmpty()) ? species : "Unknown"; }
    public void setAge(int age) { this.age = age >= 0 ? age : 0; }

    public void vaccinate() { this.vaccinated = true; }

    // Overridable method
    public void makeSound() {
        System.out.println("Unknown sound");
    }

    @Override
    public String toString() {
        return "Pet{id=" + id +
                ", name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", age=" + age +
                ", vaccinated=" + vaccinated +
                '}';
    }
}

