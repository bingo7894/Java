import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class demoCallException {
    public void demoCallException(){
        try{
        demoException();
        }catch(IOException e){
        e.printStackTrace();
        }
    }

    public void demoException() throws IOException{
        InputStream in = null;
        try{
            File file = new File("c:\\java.doc");
            in = new FileInputStream(file);
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }finally{
            if(in!= null){
                try{
                    in.close();
                }catch(IOException e){
                    e.printStackTrace();
                    throw e;
                }
            }
        }
    }
}
