import java.io.*;
import java.util.Scanner;

/**
 * This class analyzes sales data and outputs weekly reports and a monthly summary.
 * It calculates total and average daily sales for each week. It also calculates
 * total and average sales for the month and identifies highest and lowest earning
 * weeks.
 *
 * @author Jon Cesena
 * @version v1.0
 * @since 5/9/2026
 */
public class SalesAnalysis
{
    public static int WEEKS_IN_MONTH = 4;

    //vars
    private double[] weeklyTotal;
    private String inputFile;
    private int lineNumber = 0;

    /**
     * Constructor for objects of class SalesAnalysis
     * 
     * @param inputFile path to file from Demo
     */
    public SalesAnalysis(String inputFile)
    {
        weeklyTotal = new double[WEEKS_IN_MONTH];
        this.inputFile = inputFile;
    }

    /**
     * This method reads and processes the input file. It splits the input by
     * commas, allowing the input files contents to be processed.
     */
    public void processFile() throws IOException
    {
        File file = new File(inputFile);
        Scanner input = new Scanner(file);

        //create while loop to read in lines
        while(input.hasNextLine()){
            String[] days = input.nextLine().split(",");
            setArrayElement(days);
        }
        input.close();
    }

    /**
     * This method sums the daily sales values from the input file.
     * 
     * @param inArray array of daily sales
     */
    private void setArrayElement(String[] inArray){
        double total = 0;
        for(String value:inArray){
            total+=Double.parseDouble(value);
        }
        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }

    /**
     * This method prints a formatted output of weekly sales summary. It then
     * prints a monthly summary section.
     */
    public void writeOutput(){
        double sales;   //weekly sales number  
        double min, max;    //used for min/max weeks
        double dailySales;  //average daily sales per week
        int minWeek=0, maxWeek=0;   //indicies for min and max
        double totalSales=0;    //accumulator to add weeklyTotal
        min = max = weeklyTotal[0]; //sets min/max to first weeklyTotal number
        System.out.println();   //separation from input file dialogue

        //for look to process weeklyTotal
        for(int i=0;i<weeklyTotal.length;i++){
            sales = weeklyTotal[i]; //grab weekly total value
            totalSales+=sales;      //add weekly total to totalSales
            if(sales<min){
                min = sales;
                minWeek = i+1;
            }if(sales>max){
                max = sales;
                maxWeek = i+1;
            }

            System.out.println("Week" + (i+1) + " Info");
            System.out.printf("Total Sales: $%,.2f\n",sales);
            dailySales = sales/7;
            System.out.printf("Avg Daily Sales for Week: $%,.2f\n\n",dailySales);
        }
        
        //summary for the month
        System.out.printf("Total Sales for all Weeks: $%,.2f\n",totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f\n",totalSales/WEEKS_IN_MONTH);
        System.out.println("Week" + maxWeek + " had the highest amount of sales");
        System.out.println("Week" + minWeek + " had the lowest amount of sales");
    }
}






