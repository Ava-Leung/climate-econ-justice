package climate;

import java.util.ArrayList;

/**
 * This class contains methods which perform various operations on a layered 
 * linked list structure that contains USA communitie's Climate and Economic information.
 * 
 * @author Navya Sharma
 */

public class ClimateEconJustice {

    private StateNode firstState; //front
    
    /*
    * Constructor
    * 
    * **** DO NOT EDIT *****
    */
    public ClimateEconJustice() {
        firstState = null;
    }

    /*
    * Get method to retrieve instance variable firstState
    * 
    * @return firstState
    * 
    * **** DO NOT EDIT *****
    */ 
    public StateNode getFirstState () {
        // DO NOT EDIT THIS CODE
        return firstState;
    }

    /**
     * Creates 3-layered linked structure consisting of state, county, 
     * and community objects by reading in CSV file provided.
     * 
     * @param inputFile, the file read from the Driver to be used for
     * @return void
     * 
     * **** DO NOT EDIT *****
     */
    public void createLinkedStructure ( String inputFile ) {
        
        // DO NOT EDIT THIS CODE
        StdIn.setFile(inputFile);
        StdIn.readLine(); // Skips header
        
        // Reads the file one line at a time
        while ( StdIn.hasNextLine() ) {
            // Reads a single line from input file
            String line = StdIn.readLine();
            // IMPLEMENT these methods
            addToStateLevel(line);
            addToCountyLevel(line);
            addToCommunityLevel(line);
        }
    }

    /*
    * Adds a state to the first level of the linked structure.
    * Do nothing if the state is already present in the structure.
    * 
    * @param inputLine a line from the input file
    */
    public void addToStateLevel ( String inputLine ) {

        // WRITE YOUR CODE HERE
        //basically adding to the first level to the end of the linked list
        String state = inputLine.split(",")[2];
        StateNode currentNode = firstState;
        while(currentNode != null){ //check if the currentNode is not at the end of the list
            if(currentNode.getName().equals(state)){ //if currentNode is in the file, then get out
                return;
            }
            currentNode = currentNode.next;
        }
        if(firstState == null){ //if at the end of the list
            firstState = new StateNode(state, null, null); //add a new state node with the input file
            return;
        }
        currentNode = firstState;
        while(currentNode.next != null){ //check if the next state node is not the last node
            currentNode = currentNode.next; //move to the next node
        }
        currentNode.setNext(new StateNode(state, null, null)); //make the next node the new state node from input file
    }

    /*
    * Adds a county to a state's list of counties.
    * 
    * Access the state's list of counties' using the down pointer from the State class.
    * Do nothing if the county is already present in the structure.
    * 
    * @param inputFile a line from the input file
    */
    public void addToCountyLevel ( String inputLine ) {

        // WRITE YOUR CODE HERE
        StateNode currentNode = firstState;
        String[] split = inputLine.split(",");
        if(currentNode == null){
            CountyNode newCounty = new CountyNode(split[1],null,null);
            firstState = new StateNode(split[2], null, newCounty);
            return;
        }
        while (currentNode != null){ //while not at the end
            if (currentNode.getName().equals(split[2])){ //states are the same
                CountyNode currentCounty = currentNode.getDown(); //create a county node for the current node
                //if it already exists
                if(currentCounty == null){
                    currentNode.setDown(new CountyNode(split[1], null, null));
                    return;
                }
                while (currentCounty.getNext() != null){ //while not at the end
                    if (currentCounty.equals(new CountyNode(split[1], null, null))){ //if county is already there
                        return;
                    }
                    currentCounty = currentCounty.next;
                }
                
               // while (currentCounty.next != null){ //if not at the end
                 //   currentCounty = currentCounty.next;
               // }
               if (!currentCounty.equals(new CountyNode(split[1], null, null)))
               {
                currentCounty.setNext(new CountyNode(split[1], null, null));
                } //sets the next state to that county
                currentCounty = currentNode.getDown();
                return;
            }
            currentNode = currentNode.next;
        }
        

    }

    /*
    * Adds a community to a county's list of communities.
    * 
    * Access the county through its state
    *      - search for the state first, 
    *      - then search for the county.
    * Use the state name and the county name from the inputLine to search.
    * 
    * Access the state's list of counties using the down pointer from the StateNode class.
    * Access the county's list of communities using the down pointer from the CountyNode class.
    * Do nothing if the community is already present in the structure.
    * 
    * @param inputFile a line from the input file
    */
    public void addToCommunityLevel ( String inputLine ) {

        // WRITE YOUR CODE HERE
        StateNode currentNode = firstState; //set the current state node to the first state
        while(currentNode != null){ //while not empty
            String[] split = inputLine.split(",");
            if(currentNode.getName().equals(split[2])){ //if the current state node is the state in the file
                CountyNode currentCounty = currentNode.getDown();
                while(currentCounty != null){ //while the county is not empty
                    if(currentCounty.getName().equals(split[1])){ //if the current county is the county in the file
                        CommunityNode currentCommunity = currentCounty.getDown(); //create community node
                        while(currentCommunity != null){ //while not empty
                            if(currentCommunity.getName().equals(split[0])){//if current community is in the file
                                return;
                            }
                            currentCommunity = currentCommunity.next;
                        }
                        //create data object to store the input file information of the communities
                        double percentAfricanAmerican = Double.parseDouble(split[3]);
                        double percentNative = Double.parseDouble(split[4]);
                        double percentAsian = Double.parseDouble(split[5]);
                        double percentWhite = Double.parseDouble(split[8]);
                        double percentHispanic = Double.parseDouble(split[9]);
                        String disadvantaged = split[19];
                        double pmLevel = Double.parseDouble(split[49]);
                        double flooding = Double.parseDouble(split[37]);
                        double povertyLine = Double.parseDouble(split[121]);
                        Data communityData = new Data(percentAfricanAmerican, percentNative, percentAsian, percentWhite, percentHispanic, disadvantaged, pmLevel, flooding, povertyLine);
                        //create new community node to hold the data object
                        CommunityNode newCommunityNode = new CommunityNode(split[0], null, communityData);
                        if(currentCounty.down == null){ //if empty
                            currentCounty.down = newCommunityNode; //add to the community node
                            return;
                        }
                        currentCommunity = currentCounty.down;
                        while(currentCommunity.next != null){
                            currentCommunity = currentCommunity.next;
                        }
                        currentCommunity.setNext(newCommunityNode);
                    }
                    currentCounty = currentCounty.next;
                }
                return;
            }
            currentNode = currentNode.next;
        }

    }

    /**
     * Given a certain percentage and racial group inputted by user, returns
     * the number of communities that have that said percentage or more of racial group  
     * and are identified as disadvantaged
     * 
     * Percentages should be passed in as integers for this method.
     * 
     * @param userPrcntage the percentage which will be compared with the racial groups
     * @param race the race which will be returned
     * @return the amount of communities that contain the same or higher percentage of the given race
     */
    public int disadvantagedCommunities ( double userPrcntage, String race ) {

        // WRITE YOUR CODE HERE
        int count = 0; //count the total amount of communities in that race that are identified as disadvantaged
        //traverse until community level
        StateNode currentNode = firstState;
        while(currentNode != null){
            CountyNode currentCounty = currentNode.down;
            while(currentCounty != null){
                CommunityNode currentCommunity = currentCounty.down;
                while(currentCommunity != null){
                    if(race.equalsIgnoreCase("African American")){
                        if(currentCommunity.info.getPrcntAfricanAmerican() *100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("True")){
                            count++;
                        }
                    }else if (race.equalsIgnoreCase("Native American")){
                        if(currentCommunity.info.getPrcntNative() *100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("True")){
                            count++;
                        }
                    }else if(race.equalsIgnoreCase("Asian American")){
                        if(currentCommunity.info.getPrcntAsian() *100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("True")){
                            count++;
                        }
                    }else if (race.equalsIgnoreCase("Hispanic American")){
                        if(currentCommunity.info.getPrcntHispanic()*100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("True")){
                            count++;
                        }
                    }else if (race.equalsIgnoreCase("White American")){
                        if(currentCommunity.info.getPrcntWhite()*100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("True")){
                            count++;
                        }
                    }
                    currentCommunity = currentCommunity.next;
                }
                currentCounty = currentCounty.next;
            }
            currentNode = currentNode.next;
        }
        return count; // update this line
    }

    /**
     * Given a certain percentage and racial group inputted by user, returns
     * the number of communities that have that said percentage or more of racial group  
     * and are identified as non disadvantaged
     * 
     * Percentages should be passed in as integers for this method.
     * 
     * @param userPrcntage the percentage which will be compared with the racial groups
     * @param race the race which will be returned
     * @return the amount of communities that contain the same or higher percentage of the given race
     */
    public int nonDisadvantagedCommunities ( double userPrcntage, String race ) {

	//WRITE YOUR CODE HERE
        int count = 0;
        StateNode currentNode = firstState;
        while(currentNode != null){
            CountyNode currentCounty = currentNode.down;
            while(currentCounty != null){
                CommunityNode currentCommunity = currentCounty.down;
                while(currentCommunity != null){
                    if(race.equalsIgnoreCase("African American")){
                        if(currentCommunity.info.getPrcntAfricanAmerican() *100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("False")){
                            count++;
                        }
                    }else if (race.equalsIgnoreCase("Native American")){
                        if(currentCommunity.info.getPrcntNative() *100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("False")){
                            count++;
                        }
                    }else if(race.equalsIgnoreCase("Asian American")){
                        if(currentCommunity.info.getPrcntAsian() *100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("False")){
                            count++;
                        }
                    }else if (race.equalsIgnoreCase("Hispanic American")){
                        if(currentCommunity.info.getPrcntHispanic()*100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("False")){
                            count++;
                        }
                    }else if (race.equalsIgnoreCase("White American")){
                        if(currentCommunity.info.getPrcntWhite()*100 >= userPrcntage && currentCommunity.info.getAdvantageStatus().equalsIgnoreCase("False")){
                            count++;
                        }
                    }
                    currentCommunity = currentCommunity.next;
                }
                currentCounty = currentCounty.next;
            }
            currentNode = currentNode.next;
        }
        return count; // update this line
    }
    
    /** 
     * Returns a list of states that have a PM (particulate matter) level
     * equal to or higher than value inputted by user.
     * 
     * @param PMlevel the level of particulate matter
     * @return the States which have or exceed that level
     */ 
    public ArrayList<StateNode> statesPMLevels ( double PMlevel ) {

        // WRITE YOUR METHOD HERE
        ArrayList<StateNode> higherStates = new ArrayList<>(); //create ArrayList to hold the states with a higher PM level
        StateNode currentNode = firstState;
        while(currentNode != null){
            CountyNode currentCounty = currentNode.down;
            while(currentCounty != null){
                CommunityNode currentCommunity = currentCounty.down;
                while(currentCommunity != null){
                    if(currentCommunity.info.getPMlevel() >= PMlevel){ //if greater
                        if(higherStates.contains(currentNode)){
                            break;
                        }
                        higherStates.add(currentNode); //add
                        break;
                    }
                    currentCommunity = currentCommunity.next;
                }
                currentCounty = currentCounty.next;
            }
            currentNode = currentNode.next;
        }
        return higherStates; // update this line
    }

    /**
     * Given a percentage inputted by user, returns the number of communities 
     * that have a chance equal to or higher than said percentage of
     * experiencing a flood in the next 30 years.
     * 
     * @param userPercntage the percentage of interest/comparison
     * @return the amount of communities at risk of flooding
     */
    public int chanceOfFlood ( double userPercntage ) {

	// WRITE YOUR METHOD HERE
        int numOfCommunities = 0;
        StateNode currentNode = firstState;
        while(currentNode != null){
            CountyNode currentCounty = currentNode.down;
            while(currentCounty != null){
                CommunityNode currentCommunity = currentCounty.down;
                while(currentCommunity != null){
                    if(currentCommunity.info.getChanceOfFlood() >= userPercntage){ //if chance is higher than user percentage
                        numOfCommunities++; //add to the number of communities
                    }
                    currentCommunity = currentCommunity.next;
                }
                currentCounty = currentCounty.next;
            }
            currentNode = currentNode.next;
        }
        return numOfCommunities; // update this line
    }

    /** 
     * Given a state inputted by user, returns the communities with 
     * the 10 lowest incomes within said state.
     * 
     *  @param stateName the State to be analyzed
     *  @return the top 10 lowest income communities in the State, with no particular order
    */
    public ArrayList<CommunityNode> lowestIncomeCommunities ( String stateName ) {

	//WRITE YOUR METHOD HERE
        //traverse until you reach the communities and add all of them into an arraylist
        ArrayList<CommunityNode> lowestIncomes = new ArrayList<>();
        StateNode currentNode = firstState;
        while(currentNode != null){
            if(stateName.equalsIgnoreCase(currentNode.getName())){
                CountyNode currentCounty = currentNode.down;
                while(currentCounty != null){
                    CommunityNode currentCommunity = currentCounty.down;
                    while(currentCommunity != null){
                        if(lowestIncomes.size() < 10){ //if the list is less than 10 communities
                            lowestIncomes.add(currentCommunity);
                        }else{
                            double min = lowestIncomes.get(0).info.getPercentPovertyLine();
                            int lowestIndex = 0;
                            for(int i = 0; i < 10; i++){
                                if(lowestIncomes.get(i).info.getPercentPovertyLine() < min){ //if smaller
                                    min = lowestIncomes.get(i).info.getPercentPovertyLine();
                                    lowestIndex = i;
                                }
                            }
                            if (currentCommunity.info.getPercentPovertyLine() > min){ //if greater
                                lowestIncomes.set(lowestIndex, currentCommunity);
                            }
                        }
                        currentCommunity = currentCommunity.next;
                    }
                currentCounty = currentCounty.next;
                }
            }
            currentNode = currentNode.next;
        }

        return lowestIncomes; // update this line
    }
}
    
