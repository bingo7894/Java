public class Employee {
    public String name;
    public int salary;

    public String getDetails(){
        this.name = "Jimmy";
        this.salary = 10000;
        return "Name: " + name + "Salary: " + salary;
    }

    public void setDetails(String name,int salary){
        this.name = name;
        this.salary = salary;
    }
}
