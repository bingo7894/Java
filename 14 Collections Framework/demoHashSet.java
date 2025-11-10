import java.util.HashSet;

public class demoHashSet {
    public static void main(String[] args) {
        HashSet<MyDate> myDates = new HashSet<MyDate>();
        MyDate date1 = new MyDate();
        date1.setYear(2018);
        
        MyDate date2 = new MyDate();
        date2.setYear(2019);
        MyDate date3 = date2;

        myDates.add(date1);
        myDates.add(date2);
        myDates.add(date3); //ใส่ไม่ได้เนื่องจาก date3 ชี้ไปที่ MyDateg เดียวกับ date2

        for(MyDate myDate: myDates){
            System.out.println(myDate.getYear());
        }

    }
    
}
