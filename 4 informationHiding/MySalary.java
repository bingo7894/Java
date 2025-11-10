public class MySalary {
    private int salary = 15000;
    private int bonus = 2000;
    
    public int getSalary(){
        return salary;
    }
    public int getBonus(){
        return bonus;
    }
    public void setSalary(String role, int newSalary){
        if (!"admin".equals(role)) {
            System.out.println("Error: Role '" + role + "' does not have permission.");
            return; 
        }
        
        this.salary = newSalary;
        System.out.println("Success: Salary updated by " + role);
    }

    public void setBonus(String role, int newBonus){
        if (!"admin".equals(role)) {
            System.out.println("Error: Role '" + role + "' does not have permission.");
            return;
        }
        this.bonus = newBonus;
        System.out.println("Success: Bonus updated by " + role);
    }
}