package model;

import exception.InvalidDataException;

public class Doctor extends Person implements Treatable {
    private String specialization;
    private int experience;

    public Doctor() {}

    public Doctor(String name, int age, String phone,
                  String specialization, int experience)
            throws InvalidDataException {
        super(name, age, phone);
        setSpecialization(specialization);
        setExperience(experience);
    }

    @Override
    public void work() {
        System.out.println("Doctor " + name + " is treating patients");
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    @Override
    public void treatPatient() {
        System.out.println("Doctor " + name + " is performing treatment");
    }


    public String getSpecialization() { return specialization; }
    public int getExperience() { return experience; }


    public void setSpecialization(String specialization) throws InvalidDataException {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidDataException("Specialization cannot be empty");
        }
        this.specialization = specialization;
    }

    public void setExperience(int experience) throws InvalidDataException {
        if (experience < 0) {
            throw new InvalidDataException("Experience cannot be negative");
        }
        this.experience = experience;
    }

    @Override
    public String toString() {
        return super.toString() + " | Specialization: " + specialization +
                " | Experience: " + experience + " years";
    }
}
