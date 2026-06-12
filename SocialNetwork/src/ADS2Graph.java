
import java.util.Arrays;

class ADS2Graph {
    //Step 1: Create a 2D array as underlying AdM
    //Also add a visited list for DFT
    private int[][] graph;
    private boolean [] visited;
    int numOfV;
    final int MAX = 2147483647;
    String name;
    ADS2List nameOfUser;
    //Step 2: Initialise the array  and visited list using the number of vertices 
    ADS2Graph(int numOfV){
        graph = new int[numOfV][numOfV];
        visited = new boolean[numOfV];
    }
    
    
    //Step 3: Link two nodes by an edge
    //After this step, you can create a graph in the main Java class
    public void AddEdge(int index1, int index2, int weight, String Name){
        nameOfUser = new ADS2List(weight,Name);
        graph[index1][index2] = nameOfUser.head.weightData;
        graph[index2][index1] = nameOfUser.head.weightData;

    }
    
    //Step 4:Create some helper functions such as:
    public boolean IsAdjacent(int index1, int index2)
    {
        if(graph[index1][index2]!=0)
            return true;
        return false;
    }
    
    public int GetWeight(int index1, int index2)
    {
        return graph[index1][index2];
    }
    
    public String GetData(int index1, int index2){
        return graph[index1][index2] = nameOfUser.head.data;
    }
    
    
    //Step 5: Use Depth First Traversal to print all the vertices, you need to
    //Use a visited list to record any visited node. 
    public void DFT(int startID){
        visited[startID] = true;
        System.out.print(startID);     
        for(int i = 0 ; i<visited.length ; ++i)
        {
            if(visited[i] == false && IsAdjacent(startID,i))
            {
                System.out.print("->");
                DFT(i);
            }
        }
        //System.out.println();   
    } 
    
    public String FindUserDFT(int startID, String fullName){
        visited[startID] = true;
        //System.out.print(startID);     
        for(int i = 0 ; i<visited.length ; ++i)
        {
            if(visited[i] == false && IsAdjacent(startID,i))
            {
                //System.out.print("->");
                if(GetData(startID, i) != fullName)
                    FindUserDFT(i, fullName);
                else   
                    return GetData(startID, i);
            }
        }
    }
    
    public void ShortestPath(int startID, int destination, String[] nameList){
        //Step 1: Reset your visited list to all false (or all 0s) since you may have 
        //used it for some other algorithms such as traversal.
        Arrays.fill(visited,false);
        
        //Step 2: Create and initialise tentative list 
        //giving them maximum integer value of Java Language i.e. final int MAX = 2147483647
        //The length of the list is same as visited list 
        int[] tentativeList = new int[visited.length];
        Arrays.fill(tentativeList,MAX);
        
        //Step 3: In the tentative list, set the value for startID as 0
        tentativeList[startID] = 0;
        
        //Step 4: Create and initialise "From" list, which can be used for record 
        //the path from one to another. 
        //The length of this list is also the same as visited list. 
        int[] fromList = new int[visited.length];
        Arrays.fill(fromList,-2);
        fromList[startID] = -1;
        
        //Step 5: set current ID as start ID
        int currentID = startID;
        
        //Step 6:In a while loop, if current ID is not the destination and the 
        //tentative value of the current ID is not the MAX
        while(currentID != destination){
            
            //Step 6.1 set current node as visited
            visited[currentID] = true;
            
            //Step 6.2 scan all the unvisited neighbours, update their tentative
            //value if and only if the new tentative offer is smaller.
            //Update the from list if the value is changed.
            for(int i=0; i<graph.length;i++){
                if(!visited[i] && IsAdjacent(currentID,i))
                {
                    if(tentativeList[i] > tentativeList[currentID] + graph[currentID][i])
                    {
                        tentativeList[i] = tentativeList[currentID] + graph[currentID][i];
                        fromList[i] = currentID;
                    }
                }        
            }
            int closestNode = destination;
            for(int i = 0; i < tentativeList.length;i++){
                if(!visited[i] && tentativeList[closestNode] > tentativeList[i] )
                {
                    closestNode = i;  
                }
            }
            currentID = closestNode;
        }
        
        //End of the while loop
        //Step 7: Check the from list and print all the nodes along the path or tell 
        //the user there is no path. 
        int tempValue = destination;
        while(tempValue != startID){
            System.out.println(fromList[tempValue]);
            tempValue = fromList[tempValue];
        }
        
        //Step 8: Print the total lenght of the path (if there is a path)
        System.out.println(tentativeList[destination]);
    }
    
     //Add this method to your graph class we built last week
    public int[][] MST(){
        //Step 1: Reset unvisited list
        Arrays.fill(visited,false);
        
        //Step 2: Set current node to a starting point (we usually the first node in the matrix)
        int currentNode = 0;
        
        //Step 3: Same as shortest path, initialise the tentative list and "from" list
        int[] tentativeList = new int[visited.length];
        Arrays.fill(tentativeList,MAX);
        tentativeList[currentNode] = 0;
        int[] fromList = new int[visited.length];
        Arrays.fill(fromList,-2);
        fromList[currentNode] = -1;
        //Step 4: Create a new graph to store your MST output
        int[][] graphMST = new int[graph.length][graph.length];
        //Step 5: In a while loop, if and only if there are some unvisited nodes
        //in the unvisited list
        while(!CheckAllTrue(visited)){
            //Step 5.1 mark current node as visited
            visited[currentNode] = true;
            //Step 5.2 scan all the unvisited neighbours, update their tentative
            //value if and only if the new tentative offer is smaller.
            //Remember: The new offer is only coming from the edge weight
            //Update the from list if the value is changed.
            for(int i = 0; i<graph.length; i++){
                if(!visited[i] && IsAdjacent(currentNode,i)){
                    if(tentativeList[i] > tentativeList[currentNode]+graph[currentNode][i]){
                        tentativeList[i] = tentativeList[currentNode]+graph[currentNode][i];
                        fromList[i] = currentNode;
                    }
                }
            }
            
            //Step 5.3 find next current node 
            int nextCurrentNode = currentNode;
            for(int i = 0; i<tentativeList.length;i++){
                if(visited[i]=false && tentativeList[nextCurrentNode]>tentativeList[i]){
                    nextCurrentNode = i;
                }
            }

            //Step 5.4 build links in the MST between current nodes and its "from" node
            graphMST[currentNode][nextCurrentNode] = tentativeList[nextCurrentNode];
            graphMST[nextCurrentNode][currentNode] = tentativeList[nextCurrentNode];
            currentNode = nextCurrentNode;
        }
        
        //Step 6: Print out the total weight of the MST
       int totalWeight = 0;
       for(int i = 0; i < fromList.length; i++){
           totalWeight = totalWeight + fromList[i];
       }
        System.out.println(totalWeight);
        
        //Step 7: Return the MST
        return graphMST;        
    }

    //Print a compactable matrix for http://graphonline.ru/en/
    public void PrintMatrix(){
        System.out.print("\n");
        for (int i=0; i<graph.length; i++){
             for (int j=0; j<graph.length; j++){
                System.out.print(graph[i][j]+",");
             }
             System.out.print("\n");
        }        
    }
    
    private boolean CheckAllTrue(boolean[] ifAllTrue){
        for(int i = 0; i< ifAllTrue.length; i++){
            if(ifAllTrue[i]== false){
                return false;
            }
        }
        return true;
    }
}
