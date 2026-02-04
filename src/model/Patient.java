package model;

import exception.InvalidDataException;

public class Patient extends Person {
    private String problem;

    public Patient() {}

    public Patient(String name, int age, String phone, String problem)
            throws InvalidDataException {
        super(name, age, phone);
        setProblem(problem);
    }

    @Override
    public void work() {
        System.out.println("Patient " + name + " is receiving treatment");
    }

    @Override
    public String getRole() {
        return "Patient";
    }


    public String getProblem() { return problem; }

    public void setProblem(String problem) throws InvalidDataException {
        if (problem == null || problem.trim().isEmpty()) {
            throw new InvalidDataException("Problem cannot be empty");
        }
        this.problem = problem;
    }

    @Override
    public String toString() {
        return super.toString() + " | Problem: " + problem;
    }
}


