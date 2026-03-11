package com.empotask;
import java.util.Objects;

class EmployeeSearch {
    private int id;
    private String name;
    private double salary;

    public EmployeeSearch(int id, String name, double salary) throws InvalidSalaryException {
        if (salary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative");
        }
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        EmployeeSearch other = (EmployeeSearch) obj;
        return id == other.id;
    }

  
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
    }

