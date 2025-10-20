package hotel;

public class Employee {
    private String name;
    private String position;
    private double salary;

    public Employee(String name, String position, double salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    public void performDuty() {
        System.out.println(name + " виконує обов’язки: " + position);
    }
}
