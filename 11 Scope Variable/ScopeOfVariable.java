public class ScopeOfVariable {

    //Menber Variable(Class Lv. Scope)
    private int sum;
    private int max;

    public void process(){
        //Local Variable(Method Lv. Scope)
        int newMax = 50;
        this.max = newMax;

        for(int i = 0; i<max;i++){
            sum = sum+i;

            //Loop Variable (Loop Lv. Scope)
            String detail = "No.";
            detail = detail+i;

            System.out.print("Loop" + detail);
        }
    }
    
}
