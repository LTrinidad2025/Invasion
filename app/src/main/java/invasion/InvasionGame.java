package invasion;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public final class InvasionGame {
    private FloodFill board;
    private Player[] players;
    private Scanner scan;
    private boolean power = false;
    //If true, development/testing mode is enabled.

    //X and Y coordinates for squares they'll select

    public InvasionGame(int length, int height, int numPlayers, boolean devPower){
        //As the game begins, the length and height are user inputs to determine the size of the board.
        power = devPower;
        scan = new Scanner(System.in);
        board = new FloodFill(height, length);
        players = new Player[numPlayers];

        //By default, there will always be two players: Red and Blue
        Square startUp = getSquare(0, 0); startUp.text = "r_base"; startUp.num2 = 0; startUp.num = 4.0;
        startUp = getSquare(length - 1, height - 1); startUp.text = "b_base"; startUp.num2 = 1; startUp.num = 4.0;
        
        //4 players are optional, and get their own corners
        if(numPlayers == 4){
            startUp = getSquare(0, 0); startUp.text = "g_base"; startUp.num2 = 2; startUp.num = 4.0;
            startUp = getSquare(0, 0); startUp.text = "y_base"; startUp.num2 = 3; startUp.num = 4.0;
        }

        //Any necessary lists to track player info is here.
        if(!devPower){System.out.println("Please enter the names of each player.");}
        for(int i = 0; i < numPlayers; i++){
            String str;
            String col;
            String tag;
            System.out.print("Player " + (i + 1) + ": ");
            if(!devPower){
                str = scan.nextLine(); //Asks the user for a name
            }else{
                String nameString = "qwer";
                str = String.valueOf(nameString.charAt(i));
                //In development/test mode, each player will be named "q", "w", 
                //"e" and "r".
            }
            switch (i){
                //Color assignments
                default: col = "r"; tag = "Red"; break; 
                case 1: col = "b"; tag = "Blue"; break;
                case 2: col = "g"; tag = "Green"; break;
                case 3: col = "y"; tag = "Yellow"; break;
            }

            //Create a player based on the info
            players[i] = new Player(str, col, tag);
            
        }
        updateBoard(false);
        specialization();
    }

    public final void specialization(){
        int midPtX = board.xLength/2;
        int midPtY = board.yLength/2;
        if(board.xLength * board.yLength < 25){return;}
        if(board.xLength < 4 && board.yLength < 10){return;}
        if(board.xLength < 10 && board.yLength < 4){return;}
        //Whether the board will have barracks or not will be determined by the board's
        //Size and dimensions

        if(board.xLength % 2 == 1){midPtX += 1;}
        if(board.yLength % 2 == 1){midPtY += 1;}
        //Midpoints if each side is an odd number.

        int numSpecialsSqr = (int)(0.2 * ((int) Math.sqrt(board.xLength * board.yLength)));
        //The number of barracks is the sqrt of the board area times 4 (for four quadrants)

        Square targetSqr;

        //The barracks are evenly distributed across the 4 quadrants, with an "O" labeling them.
        for(int i = 0; i < numSpecialsSqr; i ++){
            do{
                int quadX = (int)(Math.random() * (board.xLength/2));
                int quadY = (int)(Math.random() * (board.yLength/2));
                targetSqr = board.getSquare(quadX, quadY);
            }while(!targetSqr.text.equals("None"));
            targetSqr.text = "Barracks";
            targetSqr.color = "O";

            do{
                int quadX = (int)(Math.random() * (board.xLength/2)) + midPtX;
                int quadY = (int)(Math.random() * (board.yLength/2));
                targetSqr = board.getSquare(quadX, quadY);
            }while(!targetSqr.text.equals("None"));
            targetSqr.text = "Barracks";
            targetSqr.color = "O";

            do{
                int quadX = (int)(Math.random() * (board.xLength/2));
                int quadY = (int)(Math.random() * (board.yLength/2)) + midPtY;
                targetSqr = board.getSquare(quadX, quadY);
            }while(!targetSqr.text.equals("None"));
            targetSqr.text = "Barracks";
            targetSqr.color = "O";

            do{
                int quadX = (int)(Math.random() * (board.xLength/2)) + midPtX;
                int quadY = (int)(Math.random() * (board.yLength/2)) + midPtY;
                targetSqr = board.getSquare(quadX, quadY);
            }while(!targetSqr.text.equals("None"));
            targetSqr.text = "Barracks";
            targetSqr.color = "O";
        }
    }

    public void updateBoard(boolean rotation){
        //Essentially, this function recolors the squares by num2. For example, if a square's num2 is 0, 
        //it'll be colored red.

        for(int x = 0; x < board.xLength; x++){
            for(int y = 0; y < board.yLength; y++){
                Square sqr = board.getSquare(x, y);
                sqr.bool = false;
                int id = sqr.num2;
                if(id > -1 && id < players.length){
                    if(!sqr.text.equals("None")){sqr.color = players[id].getTxt().toUpperCase();}
                    else{sqr.color = players[id].getTxt().toLowerCase();}
                }else{
                    if(!sqr.text.equals("None")){sqr.color = "O";}
                    else{sqr.color = "-";}
                }
                //Special squares will have the capital initial of their color or "O", while "None" squares
                //have lower case initials or "-" on the board.

                //Every fourth round, all barracks and bases increase their current power by two points.
                if(rotation){
                    if((sqr.text.equals("Barracks") || sqr.text.contains("base")) && sqr.num2 != -1){
                        sqr.num += 2;
                    }
                }
            }
        }
    }

    public void displaySelected(Square sqr){
        //Each square will display...

        if(sqr == null){
            System.out.println("Select a square.");
        }else{
            System.out.print("X: " + (sqr.x+1) + "\tY: " + (sqr.y+1));
            //...their coordinates...

            String col = sqr.color.toLowerCase();
            String display;
            switch(col){
                case "r" : display = "Red"; break;
                case "b" : display = "Blue"; break;
                case "g" : display = "Green"; break;
                case "y" : display = "Yellow"; break;
                default : display = "None"; break;
            }
            System.out.println("\tAffiliation: " + display);
            //..their color...

            switch(sqr.text){
                case "r_base" : display = "Red Base"; break;
                case "b_base" : display = "Blue Base"; break;
                case "g_base" : display = "Green Base"; break;
                case "y_base" : display = "Yellow Base"; break;
                default : display = sqr.text; break;
            }
            System.out.println("Type: " + display + "\tPower: " + sqr.num);
            //...their type and the current power on the square.
        }
    }

    public boolean moveForces(Square sqr, int newX, int newY, double amount, int playerNum){
        Square newSqr = board.getSquare(newX, newY); 

        if(amount <= 0){
            //Players don't have a number of units chosen, but this won't count as a move.

            System.out.println("You don't have any units here.");
            return false;
        }else if(amount > sqr.num){
            //If players enter more units than the current square has, they will be denied the action, but can
            //still make a move.

            System.out.println("You don't have a sufficient number of units.");
            return false;
        }else if(!sqr.color.equalsIgnoreCase(newSqr.color)){
            //Players who try to move units to squares they don't own will get rejected yet can still make moves.

            System.out.println("You can't put forces on a square you don't own.\nClaim it first.");
            return false;
        }else{
            //Based on the amount variable, the original square will lose that many while the new one gains that
            //amount. This counts as a player move.

            sqr.num -= amount;
            newSqr.num += amount;
            System.out.println("Units moved from (" + sqr.x + ", " + sqr.y + ") to (" + newX + ", " + newY + ")");
            return true;
        }
    }

    public int attack(Square attackSqr, int defX, int defY, int playerNum){
        Square defSqr = board.getSquare(defX, defY);

        if(attackSqr.color.equalsIgnoreCase(defSqr.color)){
            System.out.println("Friendly fire is not allowed.");
            return -1;
            //They obviously cannot attack their own square, so a -1 is returned
        }else{
            double chance = attackSqr.num / (attackSqr.num + defSqr.num);
            double roll = Math.random();
            double loss;
            //A few calculations relating to how to win a battle for the square
            
            if(roll > chance){
                loss = defSqr.num * 0.3;
                attackSqr.num -= loss;
                if(attackSqr.num < 0.0){
                    attackSqr.num = 0.0;
                }
                defSqr.num -= loss;

                //When the defenders win, each side loses 30% of the defender's 
                //Forces on that square

                board.setSquare(defSqr, defX, defY);
                board.setSquare(attackSqr, attackSqr.x, attackSqr.y);
                //I was skeptical that the canvas will track that the squares will
                //recieve the new info, so I forced it

                System.out.println(players[playerNum].getName() + " failed to capture the square at (" + defX + ", " + defY + ")!");
                return 0;
                //A win for the defenders returns 0.
            }else{
                if(board.getSquare(defX, defY).num > 0.0){
                    defSqr.num *= 0.8;
                    attackSqr.num *= 0.4;
                    //Defenders lose 80% of their forces, while attackers lose 40%
                    
                    retreat(defSqr, defSqr.num2); 
                    //Defenders may retreat to a square of their choosing, if possible
                }

                if(defSqr.text.equalsIgnoreCase("None")){defSqr.color = attackSqr.color.toLowerCase();}
                else{defSqr.color = attackSqr.color.toUpperCase();}

                if(defSqr.text.contains("base")){
                    eliminatePlayer(defSqr.num2);
                }
                
                defSqr.num2 = attackSqr.num2;
                //Then the square that was lost will be given to the winner.

                defSqr.num = attackSqr.num;
                attackSqr.num = 0;
                //Attackers move to the square they just won.

                board.setSquare(defSqr, defX, defY);
                board.setSquare(attackSqr, attackSqr.x, attackSqr.y);
                //Force updating the canvas

                if(canCapture(defSqr.left, attackSqr.num2)){invadeSpace(defSqr.left.x, defSqr.left.y, attackSqr.num2);}
                if(canCapture(defSqr.up, attackSqr.num2)){invadeSpace(defSqr.up.x, defSqr.up.y, attackSqr.num2);}
                if(canCapture(defSqr.right, attackSqr.num2)){invadeSpace(defSqr.right.x, defSqr.right.y, attackSqr.num2);}
                if(canCapture(defSqr.down, attackSqr.num2)){invadeSpace(defSqr.down.x, defSqr.down.y, attackSqr.num2);}
                
                players[playerNum].addScore(1);
                
                return 1;
                //A win for the attackers returns 1
            }
        }
    }

    public void retreat(Square sqr, int retId){
        ArrayList<String> options = new ArrayList<String>();
        if(sqr.left != null && sqr.left.num2 == retId){options.add("Left");}
        if(sqr.right != null && sqr.right.num2 == retId){options.add("Right");}
        if(sqr.up != null && sqr.up.num2 == retId){options.add("Up");}
        if(sqr.down != null && sqr.down.num2 == retId){options.add("Down");}
        //If there is an adjacent square that the retreating forces see (i.e. one of their
        //own color), That is counted as an option.

        if(!options.isEmpty()){
            //If there is at least one option
            System.out.println(players[sqr.num2] + "'s square at (" + sqr.x + ", " + sqr.y +") lost the defense!");
            System.out.println("For " +players[sqr.num2]+": select where you would like to retreat your forces:");
            for(int i = 0; i < options.size(); i++){System.out.println((i + 1) + ". " + options.get(i));}
            //The player can choose where they want to relocate their forces
            String str;
            if(!power){
                str = scan.nextLine();
                while(!isNum(str) || Integer.parseInt(str) > options.size() || Integer.parseInt(str) < 1){
                    System.out.println("Please enter a valid option.");
                    str = scan.nextLine();
                    //Only number inputs are allowed.
                }
            }else{str = "1";}
            //In development/testing mode, str is automatically set to "1".

            switch(options.get(Integer.parseInt(str) - 1)){
                case "Left": sqr.left.num = sqr.num; break;
                case "Right": sqr.up.num = sqr.num; break;
                case "Up": sqr.up.num = sqr.num; break;
                case "Down": sqr.down.num = sqr.num; break;
            }
            //Whatever number they choose, their forces are relocated to that square
            //i.e. if they type in "1", they will get index 0 as the option.
        }
        sqr.num = 0;
        //In all cases, the forces on the lost square "dies."
    }

    public boolean canCapture(Square sqr, int newId){
        if(sqr == null){return false;}
        int n = board.xLength;
        int m = board.yLength;
        int x, y;
        int oldId = sqr.num2;
        if(oldId == newId){return false;} //In case if the color to be captured is the same color as the associated player's

        //The following function follows a similar principle to the floodfill algorithm.
        Queue<Integer> queueX = new LinkedList<Integer>();
        Queue<Integer> queueY = new LinkedList<Integer>();
        queueX.add(sqr.x); queueY.add(sqr.y);
        while(!(queueX.isEmpty() && queueY.isEmpty())){
            x = queueX.poll(); y = queueY.poll(); 
            if(x < 0 || x >= n || y < 0 || y >= m){updateBoard(false); return false;}
            Square newSqr = getSquare(x, y);
            if(newSqr.bool || newSqr.num2 == newId){continue;}
            if(newSqr.num2 != oldId){updateBoard(false); return false;}
            newSqr.bool = true;
            queueX.add(x + 1); queueY.add(y);
            queueX.add(x - 1); queueY.add(y);
            queueX.add(x); queueY.add(y + 1);
            queueX.add(x); queueY.add(y - 1);
        }
        //This time, the algorithm checks if the squares in an area are surrounded by one color.

        updateBoard(false);
        return true;
    }
    
    public void invadeSpace(int x, int y, int newId){
        int n = board.xLength;
        int m = board.yLength;
        int triggerEliminate = -1;
        int oldId = board.getSquare(x, y).num2;
        if(oldId == newId){return;}

        //This is a modified version of the floodfill algorithm.
        Queue<Integer> queueX = new LinkedList<Integer>();
        Queue<Integer> queueY = new LinkedList<Integer>();
        queueX.add(x); queueY.add(y);
        while(!(queueX.isEmpty() && queueY.isEmpty())){
            x = queueX.poll(); y = queueY.poll();
            if(x < 0 || x >= n || y < 0 || y >= m || !(board.getSquare(x, y).num2 == oldId)){continue;
            }else{

                //Instead of just changing the color, a lot of adjustments are made to the recolored square.
                String txt = board.getSquare(x, y).text;
                if(txt.contains("base")){
                    triggerEliminate = firstOccurance(String.valueOf(txt.charAt(0)));
                }

                board.getSquare(x, y).num2 = newId;
                players[newId].addScore(1);

                queueX.add(x + 1); queueY.add(y);
                queueX.add(x - 1); queueY.add(y);
                queueX.add(x); queueY.add(y + 1);
                queueX.add(x); queueY.add(y - 1);
            }
        }
        if(triggerEliminate > -1){
            eliminatePlayer(triggerEliminate);
        }
    }

    public void eliminatePlayer(int i){
        //If a player's base is captured, they lose all their territory and power.
        players[i] = null;
        for(int x = 0; x < board.xLength; x++){
            for(int y = 0; y < board.yLength; y++){
                Square sqr = board.getSquare(x, y);
                if(sqr.num2 == i){sqr.num2 = -1; sqr.num = 0.0;}
                //Each square is converted back to being unclaimed, while its strength is reduced to 0.
            }
        }
        updateBoard(false);
    }

    int firstOccurance(String str){
        //returns the first index of the array depending on str.
        for(int i = 0; i < players.length; i++){
            if(str.equalsIgnoreCase(players[i].getTxt())){
                return i;
            }
        }
        return -1;
    }

    public boolean isNum(String str){
        if(str.length() == 0){return false;}
        for(int i = 0; i < str.length(); i++){
            if(!Character.isDigit(str.charAt(i))){return false;}
        }
        //Source: https://www.geeksforgeeks.org/dsa/program-check-input-integer-string/
        //This is used to check if a user input is a number. Returns false if at least
        //One character is not a number.

        return true;
        //Returns true if all characters are numbers.
    }

    public void printBoard(){
        //Prints the board while setting all booleans to false.
        board.printBoard();
    }

    public boolean checkPlayers(){
        //Checks the number of players remaining.
        int counter = 0;
        for(Player p : players){
            if(!(p == null)){
                counter++;
            }
        }
        return counter > 1;
    }

    public boolean checkPlayerExists(int i){
        //Checks if a player exists
        return !(players[i] == null);
    }

    public int getLength(){
        return board.xLength;
    }

    public int getHeight(){
        return board.yLength;
    }

    public Player getPlayer(int i){
        return players[i];
    }

    public Player getWinner(){
        //Gets the only player not set to "null"
        for(Player p : players){
            if(p != null){
                return p;
            }
        }
        return null;
    }
    
    public Square getSquare(int x, int y){
        //gets a square
        return board.getSquare(x, y);
    }

//----------------------------------------------------------------------------------------------
    //Anything below this line are functions used only for development purposes.
    //Most of them are straightforward

    public void devColor(int xI, int yI, int xF, int yF, String newCol){
        //This method is a dev function and will not be user-accessable
        //Essentially this force colors a rectangle from (xI, yI) to (xF, yF), preferably that
        //xI < xF and yI < yF.
        for(int x = xI; x <= xF; x++){
            for(int y = yI; y <= yF; y++){
                Square sqr = board.getSquare(x, y);
                char c = sqr.color.charAt(0);
                if(Character.isUpperCase(c) || c == 'O'){
                    sqr.color = newCol.toUpperCase();
                }else{
                    sqr.color = newCol.toLowerCase();
                }
                board.setSquare(sqr, x, y);
            }
        }
        updateBoard(false);
    }
    
    public void devPower(int x, int y, int num){
        //A dev function, forces a square to gain power.
        board.getSquare(x, y).num = num;
    }

    public void devColSqr(int x, int y, String col){
        //Forcecolors a square
        board.getSquare(x, y).color = col;
    }

    //Draws a vertical line
    public void devMakeVertLine(int x, int y, int length, int newId){
        if(length == -1){board.makeVertLine(x, y, newId);}
        else{board.makeLimVertLine(x, y, length, 1, newId);}
        updateBoard(false);
    }

    //Draws a horizontal line
    public void devMakeHozLine(int x, int y, int length, int newId){
        if(length == -1){board.makeHozLine(x, y, newId);}
        else{board.makeLimHozLine(x, y, length, 1, newId);}
        updateBoard(false);
    }

    public void devChangeId(int x, int y, int newId){
        board.getSquare(x, y).num2 = newId;
        updateBoard(false);
    }
}