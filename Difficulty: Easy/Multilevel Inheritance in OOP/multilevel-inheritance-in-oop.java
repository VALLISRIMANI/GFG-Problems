class Person {
    protected String name;
    protected int age;

    public void setPersonDetails(String n, int a) {
        name = n;
        age = a;
    }
}

class Employee extends Person {
    protected int id;
    
    // Add setEmpId() method here
    public void setEmpId(int id) {
        this.id = id;
    }
}

class Manager extends Employee {
    protected int teamSize;
    // Add setTeamSize() and display() methods here
    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
    
    public void display() {
        System.out.println(name + " " + age + " " + id + " " + teamSize);
    }
}