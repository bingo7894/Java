public class Manager extends Employee {
    public String department;

    public String getDetails(){
        this.name = "Mr.Tom";
        this.salary = 50000;
        this.department = "Application Development";
        return department + " Name: " + name + "Salary: " +salary;
    }

    public void setDetails(String name, int salary, String department){
        this.name = name;
        this.salary = salary;
        this.department = department;
    }
}
