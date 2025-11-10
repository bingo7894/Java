public class Branching {
    public static void main(String[] args) {
        int max = 10;
        for(int i=0;i<max;i++){
            if(i==7){
             max=i;
            break; //สั่งหยุดการทำงานเพื่อออกจาก Loop
            }
            if(i==3){
                continue; //คำสั่งให้โปรแกรมกลับไปทำงานที่ต้น Loop ไม่ทำคำสั่งที่เหลือ
            }
            System.out.println(i);
        }
        if(max == 7){
                return; //คำสั่งหยุดการทำงานเพื่อกลับไปตำแหน่งที่เรียกใช้งาน method
        }
    }
}
