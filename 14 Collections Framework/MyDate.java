public class MyDate {
    private int day;
    private int month;
    private int year; //ไม่ใช้ Defualt Constructor

    public int getDay(){
        return day;
    }
    public void setDay(int day){
        if(day<1||day>31)return;
        this.day = day;
    }
    public int getMonth(){
        return month;
    }
    public void setMonth(int month){
        if(month<1||month>12) return;
        this.month = month;
    }
    public int getYear(){
        return year;
    }
    public void setYear(int year){
        this.year = year;
    }
}
