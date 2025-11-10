public class demoArrayOneDimension {
public static void main(String[] args) {
    String[] names = new String[10];
    names[0] = "Meaw";
    names[1] = "Jimmy";
    for(int i = 0; i<names.length;i++){
        System.out.println("name ["+ i +"]" + names[i]);
    }

    String[] fullNames = {"Meaw","Jimmy"};
    for(int i = 0;i<fullNames.length;i++){
        System.out.println("fullname["+i+"]"+fullNames[i]);
    }
    int[] values = new int[5];
    values[0] = 1;
    values[1] = 2;
    for(int i =0;i<values.length;i++){
        System.out.println("value["+i+"]"+values[i]);
    }

    int[] scores = {10,20,30,40,50};
    for(int i =0;i<scores.length;i++){
        System.out.println("score["+i+"]"+scores[i]);
    }
}
}
