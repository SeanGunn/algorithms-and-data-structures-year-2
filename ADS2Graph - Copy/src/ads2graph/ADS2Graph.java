package ads2graph;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ADS2Graph {

    @SuppressWarnings("empty-statement")
    public static void main(String[] args) throws FileNotFoundException {
        
        String[] nameList = new String[100];
        String[] currentLine;
        int counter = 0;
        try (Scanner scanner = new Scanner(new File("StreetName.csv"))) {           
            scanner.useDelimiter("\r\n"); 
            while(scanner.hasNext()){
                currentLine = scanner.next().split("\",\"");
                nameList[counter++]=currentLine[0];                
            }                
        }
        catch (FileNotFoundException e)
        {
            System.err.println("File error");
        } 
        
        //Create a graph after finishing Step 2
        ADS2AdMGraph HallamLocalMap = new ADS2AdMGraph(counter);
        
        
        try (Scanner scanner = new Scanner(new File("Distance.csv"))) {           
            scanner.useDelimiter("\r\n"); 
            while(scanner.hasNext()){
                currentLine = scanner.next().split(",");
                //Add edges after finishing Step 3
                HallamLocalMap.AddEdge(Integer.parseInt(currentLine[0])-1, Integer.parseInt(currentLine[1])-1, Integer.parseInt(currentLine[2]));                
            }                
        }
        catch (FileNotFoundException e)
        {
            System.err.println("File error");
        } 
        
        
        
        //Print the graph after finishing Step 5
        HallamLocalMap.DFT(0);
        HallamLocalMap.ShortestPath(0, 26, nameList);
        HallamLocalMap.PrintMatrix();
        //HallamLocalMap.MST();
    }
    
}
