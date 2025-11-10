public class demoArrayMultiDimension {
    public static void main(String[] args) {
        String[][] names = new String[3][2];
        names[0][1] = "Pokpong";
        names[1][0] = "Patchangrit";
            for(int i=0;i<names.length;i++){
                for(int j=0;j<names[i].length;j++){
                    System.out.println("["+i+"]["+j+"]" + names[i][j]);
            }
         }
         System.out.println("----------------------------------------------------------");

        String[][] fullNames = {{"Pokpong","Patchangrit"},{}};
        for(int i=0;i<fullNames.length;i++){
            for(int j=0;j<fullNames[i].length;j++){
                System.out.println("["+i+"]["+j+"]" + fullNames[i][j]);
            }
        }
        System.out.println("----------------------------------------------------------");

        int[][] values = new int[3][2];
        values[0][1] = 2;
        values[1][0] = 3;
        values[1][1] = 4;
        values[2][0] = 5;
        for(int i =0;i<values.length;i++){
            for(int j=0; j<values[i].length; j++ ){
                System.out.println("["+i+"]["+j+"]" + values[i][j]);
            }
        }
        System.out.println("----------------------------------------------------------");

        int[][] scores = {{10,20,30,40,50},{9,99,999}};
        for(int i=0; i<scores.length;i++){
            for(int j=0;j<scores[i].length;j++){
                System.out.println("["+i+"]["+j+"]" + scores[i][j]);
            }
        }


    }
}
