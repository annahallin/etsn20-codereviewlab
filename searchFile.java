import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class searchFile{
    public static void main(String[] args) throws IOException {
        Scanner myScanner = new Scanner(System.in);
        if (!myScanner.hasNextLine()) {
            myScanner.close();
            return;
        }

        String[] command = myScanner.nextLine().trim().split("\\s+", 3);
        if (command.length != 3 || !command[0].equals("search")) {
            System.err.println("Usage: search <pattern> <file>");
            myScanner.close();
            return;
        }
       
        String word = command[1]; 
        String file = command[2]; 
        File inputFile = new File(file);

        if(!inputFile.exists()){
            System.out.println("Type in file"); 
            file = myScanner.nextLine(); 
            inputFile = new File(file);

        }
        
        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        String currentLine;
        int foundings = 0; 

        while((currentLine = reader.readLine()) != null) {
            if(currentLine.contains(word)){
                foundings ++; 

                System.out.println(foundings+". "+currentLine); 
            }
        }
        if(foundings==0){
            System.out.println("No findings"); 

        }
        reader.close(); 
         


    }
}