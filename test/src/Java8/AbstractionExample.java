package Java8;

abstract class Animal{
    public static int id;
    public String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}


public class AbstractionExample extends Animal {
    public String description;

    public AbstractionExample(String name, String description) {
        super(name);
        this.description = description;
    }

    public AbstractionExample(String name) {
        super(name);
    }

}
