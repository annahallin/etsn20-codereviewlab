import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class searchFile{
    public static void main(String[] args) throws IOException {
        if(args.length!=2){
            System.out.println("skriv in 2 kommando"); 
            return; 
        }
        String word = args[0]; 
        String file = args[1]; 
        Scanner myScanner = new Scanner(System.in);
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