package model;

import exception.InvalidDataException;

public abstract class Person {
    protected int id;
    protected String name;
    protected int age;
    protected String phone;

    public Person() {}

    public Person(String name, int age, String phone) throws InvalidDataException {
        setName(name);
        setAge(age);
        setPhone(phone);
    }

    public abstract void work();
    public abstract String getRole();


    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getPhone() { return phone; }


    public void setId(int id) { this.id = id; }

    public void setName(String name) throws InvalidDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Name cannot be empty");
        }
        this.name = name;
    }

    public void setAge(int age) throws InvalidDataException {
        if (age < 0 || age > 120) {
            throw new InvalidDataException("Age must be between 0 and 120");
        }
        this.age = age;
    }

    public void setPhone(String phone) throws InvalidDataException {
        if (phone == null || phone.length() < 5) {
            throw new InvalidDataException("Phone must be at least 5 characters");
        }
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age +
                " | Phone: " + phone + " | Role: " + getRole();
    }
}
