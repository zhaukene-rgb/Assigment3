package clinic;

public class Veterinarian {

    private String name;
    private int age;
    private int experience;

    public Veterinarian(String name, int age, int experience) {
        setName(name);
        setAge(age);
        setExperience(experience);
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public int getExperience() { return experience; }

    public void setName(String name) {
        this.name = (name != null && !name.isEmpty()) ? name : "Unknown";
    }

    public void setAge(int age) {
        this.age = age >= 0 ? age : 0;
    }

    public void setExperience(int experience) {
        this.experience = experience >= 0 ? experience : 0;
    }

    public String getLevel() {
        if (experience < 3) return "Junior";
        else if (experience < 7) return "Middle";
        else if (experience < 15) return "Senior";
        else return "Expert";
    }

    @Override
    public String toString() {
        return "Veterinarian{name='" + name +
                "', age=" + age +
                ", experience=" + experience +
                ", level=" + getLevel() +
                '}';
    }
}