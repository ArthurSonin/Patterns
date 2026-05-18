package creational.prototype;

import java.util.Objects;

public class Burber implements Prototype {
    private final String name;
    private final int age;

    public Burber(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Burber burber = (Burber) o;
        return age == burber.age && Objects.equals(name, burber.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public Prototype doClone() {
        return new Burber(name, age);
    }  
}
