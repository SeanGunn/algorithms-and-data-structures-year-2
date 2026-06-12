
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * You can also develop help functions and new classes for your system. You 
 * can change the skeleton code if you need but you do not allow to remove the
 * methods provided in this class.
 */
public class SocialNetwork {
    
    private ADS2Graph userNetwork;//You may use different container for the social network data
    private ADS2List userNames;//You may use different container for the user name list
   
    public SocialNetwork() throws FileNotFoundException{
        String[] nameList = new String[100];
        String[] currentLine;
        int counter = 0;
        try (Scanner scanner = new Scanner(new File("NameList.csv"))) {           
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
        ADS2Graph Network = new ADS2Graph(counter);
        
        
        try (Scanner scanner = new Scanner(new File("SocialNetworkData.csv"))) {           
            scanner.useDelimiter("\r\n"); 
            while(scanner.hasNext()){
                currentLine = scanner.next().split(",");
                //Add edges after finishing Step 3
               // Network.AddEdge(Integer.parseInt(currentLine[0])-1, Integer.parseInt(currentLine[1])-1, Integer.parseInt(currentLine[2]));                
            }                
        }
        catch (FileNotFoundException e)
        {
            System.err.println("File error");
        } 
    }
    
    /**
     * Loading social network data from files. 
     * The dataset contains two separate files for user names (NameList.csv) and 
     * the network distributions (SocialNetworkData.csv).
     * Use file I/O functions to load the data.You need to choose suitable data 
     * structure and algorithms for an effective loading function
     */
    public void Load(){
        
    }
    
    /**
     * Locating a user from the network
     * @param fullName users full name as a String
     * @return return the ID based on the user list. return -1 if the user do not exist
     * based on your algorithm, you may also need to locate the reference 
     * of the node from the graph. 
     */
    public int FindUserID(String fullName){
        return -1;
    }
    
   
    /**
     * Listing all the friends belongs to the user
     * You need to retrieval all the directly linked nodes and return their full names.
     * Current Skeleton only have some dummy data. You need to replace the output
     * by using your own algorithms.
     * @param currentUserName use FindUserID or other help functions to locate 
     * the user in the graph first.
     * @return You need to return all the user names in a String Array directly
     * linked to the users node.
     */
    public String[] GetMyFriends(String currentUserName){
        String[] myFriends = {"Dummy 1","Dummy 2","Dummy 3","Dummy 4","Dummy 5"};//TO Be replaced by the requested algorithm
        return myFriends;
        
    }
    
    /**
     * Listing the top 3 recommended friends for the user
     * In the task, you need to calculate the shortest distance between the 
     * current user and all other non-directly linked users. Pick up the top three 
     * closest candidates and return their full names.
     * Use some help functions for sorting and shortest distance algorithms 
     * @param currentUserName use FindUserID or other help functions to locate 
     * the user in the graph first.
     * @return You need to return all the user names in a String Array containing 
     * top 3 closest candidates. 
     */
    public String[] GetRecommended (String currentUserName){
        String[] recommended = {"Dummy X","Dummy Y","Dummy Z"};//TO Be replaced by the requested algorithm
        return recommended;
    }
    
    
    
}
