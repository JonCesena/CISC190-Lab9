import java.util.Scanner;
import java.io.*;

/**
 * Application to run weekly/months sales numbers. Gets a sales
 * summary text file from the user and verifies it is valid.
 * Then calls the SalesAnalsis class to analyze the file's data.
 *
 * @author Jon Cesena
 * @version v1.0
 * @since 05/09/2026
 */
public class SalesAnalysisDemo{
    public static void main (String[] args) throws IOException{
        //vars
        String input;
        File file;
        
        //get user input and ensure file exists
        Scanner keyboard = new Scanner (System.in);
        System.out.print("Please enter path to SalesData.txt file: ");
        input = keyboard.nextLine();
        
        //Ensure file path exists
        file = new File(input);
        while (!file.exists()){
            System.out.print("File not found/Incorrect file path!");
            System.out.print("Please enter path to SalesData.txt file: ");
            input = keyboard.nextLine();
        }
        SalesAnalysis numbers = new SalesAnalysis(input);
        numbers.processFile();
        numbers.writeOutput(); 
    }
}