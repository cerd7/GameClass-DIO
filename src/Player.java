public class Player {
    private String name;
    private int age;
    private TypeHero type;

    public Player(String name, int age, TypeHero type) {
        this.name = name;
        this.age = age;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public TypeHero getType() {
        return type;
    }
}
