import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        String filePath = "C:\\arquivosJava\\txt.txt";
        String msg = "Eu amo a Maria\n";
        try(FileWriter writer = new FileWriter(filePath, true)){
            int i = 0;
            for (i = 0; i < 5; i++){
                writer.write(i+1 + " "  + msg);
                System.out.println("File has been written");
            }

        }
        catch(FileNotFoundException e){
            System.out.println("Could not find the path");

        }
        catch(IOException e){
            System.out.println("Could not write the file");
        }

    }

}
