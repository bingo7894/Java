import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.File; //

public class demoCallExceptionAi {

    public static void main(String[] args) {
        demoCallException demo = new demoCallException();
        demo.runDemo();
    }

    public void runDemo() {
        try {
            demoExceptionModern();
        } catch (IOException e) {
            System.out.println("--- Main catch block caught an error ---");
            e.printStackTrace();
        }
    }

    // ⭐️ ดูวิธีเขียนแบบใหม่ ⭐️
    public void demoExceptionModern() throws IOException {
        
        File file = new File("c:\\java.doc");

        // ย้ายการสร้าง InputStream มาไว้ใน ( ) ของ try
        // Java จะรับประกันว่า .close() จะถูกเรียกเสมอ
        // ไม่ว่า code จะสำเร็จ หรือ Error
        try (InputStream in = new FileInputStream(file)) {
            
            System.out.println("File opened successfully.");
            // ... ทำการอ่านไฟล์ ...

        } catch (FileNotFoundException e) {
            // ดักจับเฉพาะตอนที่ "หาไฟล์ไม่เจอ"
            System.out.println("--- ERROR: File not found ---");
            e.printStackTrace();
        }
        // (เราไม่ต้องเขียน finally .close() เองอีกต่อไป)
    }
}
