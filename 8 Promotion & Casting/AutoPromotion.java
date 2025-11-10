public class AutoPromotion {
    public static void main(String[] args) {
        byte byteValue1 = 1;
        byte byteValue2 = 1;
        //ทำไม่ได้เนื่องจากเกิด autoPromotion
        byte plusByteValue = byteValue1+byteValue2;
        //มี2วิธีแก้
        //1.Casting
        byte plusByteValue2 = (byte)(byteValue1+byteValue2);
        //2.Promote
        int plusByteValue3 = byteValue1+byteValue2;
        
    }
}
