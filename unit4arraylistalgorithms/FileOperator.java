package unit4arraylistalgorithms;
import java.util.*;
import java.io.*;

public class FileOperator {
    private static File myfile;
    private static Scanner fileReader;
    public static ArrayList<String> getStringData(String filename) throws Exception{
        ArrayList<String> list = new ArrayList<>();
        try{
        myfile = new File(filename);
        fileReader = new Scanner(myfile);
        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        while(fileReader.hasNextLine()){
            list.add(fileReader.nextLine());
        }


        return list;
    }
    
}
