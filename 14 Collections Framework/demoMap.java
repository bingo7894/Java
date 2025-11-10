import java.util.HashMap;
import java.util.Map; // สำหรับ Map.Entry

public class demoMap {
    public static void main(String[] args) {
        HashMap<Integer, MyDate> myDates = new HashMap<>();

        MyDate date1 = new MyDate();
        date1.setYear(2018);

        MyDate date2 = new MyDate();
        date2.setYear(2019);
        MyDate date3 = date2; // date3 อ้างถึง same object กับ date2

        myDates.put(1, date1);
        myDates.put(2, date2);
        myDates.put(3, date3);
        myDates.put(4, date1);

        for (Map.Entry<Integer, MyDate> entry : myDates.entrySet()) {
            System.out.println("key " + entry.getKey() + " year " + entry.getValue().getYear());
        }

        MyDate result = myDates.get(2);
        System.out.println("year from key 2: " + result.getYear());
    }
}
