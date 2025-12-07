package invasion;

import java.util.Scanner;

public class App {
    public static Scanner scan = new Scanner(System.in);
    public static boolean isNum(String str){
        int countDecimal = 0;
        if(str.length() == 0){return false;}
        for(int i = 0; i < str.length(); i++){
            if(!Character.isDigit(str.charAt(i))){
                if(str.charAt(i) == '.'){countDecimal++;}
                if(i > 0 && str.charAt(i) == '-'){return false;}
                else if(countDecimal > 1){return false;}
                else{return false;}
            }
        }
        //Source: https://www.geeksforgeeks.org/dsa/program-check-input-integer-string/
        //This is used to check if a user input is a number. Returns false if at least
        //One character is not a number.

        return true;
        //Returns true if all characters are numbers.
    }

    public static Square insertCoords(InvasionGame game, String text, int limitX, int limitY){
        System.out.println(text + " Enter 0 to go back.");
        int x = 0, y = 0;
        boolean cont = false;
        System.out.print("X: ");
        String input = scan.nextLine();
        input = input.replaceAll("\\s+", "");

        //For X and Y, the user is told to enter the coordinates of a square within the board.
        //If they enter 0 at any time, they can revert their mistakes and select a different square.
        while(!cont){
            if(!isNum(input) || Integer.parseInt(input) > limitX || Integer.parseInt(input) < 0){
                System.out.print("This input is invalid. Try again.\nX: ");
                input = scan.nextLine();
                input = input.replaceAll("\\s+", "");
            }else{
                x = Integer.parseInt(input);
                if(x == 0){return null;}else{cont = true;}
            }
        }
        cont = false;
        System.out.print("Y: ");
        input = scan.nextLine();
        while(!cont){
            if(!isNum(input) || Integer.parseInt(input) > limitY || Integer.parseInt(input) < 0){
                System.out.print("This input is invalid. Try again.\nY: ");
                input = scan.nextLine();
                input = input.replaceAll("\\s+", "");
            }else{
                y = Integer.parseInt(input);
                if(y == 0){return null;}else{cont = true;}
            }
        }
        return game.getSquare(x - 1, y - 1);
    }

    public static void clearScreen(){
        //Clears the screen
        System.out.print("\033[H\033[2J");
    }
    
    public static void main(String[] args) {
        clearScreen();
        int numPlayers = 0;
        String input;
        boolean cont = false;

        //Asks the user how many players they want to play with
        System.out.println("How many players are playing?\n2 Players\n4 Players");
        while(!cont){
            input = scan.nextLine();
            input = input.replaceAll("\\s+", "");
            if(!isNum(input)){System.out.println("This input is not a real number. Type 2 or 4.");
            }else{
                if(input.equals("2") || input.equals("4")){
                    numPlayers = Integer.parseInt(input); cont = true;
                }else{System.out.println("This is number is invalid to start the game. Type 2 or 4.");}
            }
        }
        cont = false;
        int leng = 0;
        int height = 0;

        //Then the length and width of the board
        System.out.println("Select the board size: ");
        while(!cont){
            System.out.print("Length: ");
            input = scan.nextLine();
            input = input.replaceAll("\\s+", "");
            if(!isNum(input)){System.out.println("This input is not a real number.");
            }else{leng = Integer.parseInt(input); cont = true;}
        }
        cont = false;
        while(!cont){
            System.out.print("Height: ");
            input = scan.nextLine();
            input = input.replaceAll("\\s+", "");
            if(!isNum(input)){System.out.println("This input is not a real number.");
            }else{height = Integer.parseInt(input); cont = true;}
        }

        //The new board is made
        InvasionGame game = new InvasionGame(leng, height, numPlayers, false);
        int i = -1;
        int rounds = 1;
        int choice;
        clearScreen();
        while(game.checkPlayers()){
            Square scoutSqr = null;
            String[] options;
            Square[] optionSqrs;

            //Each player rotates between turns and is asked to select a square
            while(game.checkPlayers()){
                Square selSqr = null; 
                i++;
                if(i >= numPlayers){i = 0; rounds++;}
                if(rounds % 4 == 0){game.updateBoard(true);}
                while(selSqr == null){
                    if(!game.checkPlayerExists(i)){continue;}
                    while(selSqr == null){
                        //Game info is displayed
                        clearScreen();
                        System.out.println("-------------------Round " + rounds + ", " + game.getPlayer(i).getName() + "'s turn-------------------");
                        game.printBoard();
                        selSqr = insertCoords(game, "Please select a square.", game.getLength(), game.getHeight());
                        if(selSqr == null){continue;}
                        if(selSqr.num2 != i){
                            System.out.println("You don't own this square. Select a different one."); 
                            selSqr = null;
                        }
                    }
                    clearScreen();
                    System.out.println("-------------------Round " + rounds + ", " + game.getPlayer(i).getName() + "'s turn-------------------");
                    game.printBoard();
                    game.displaySelected(selSqr);
                    options = new String[4];
                    optionSqrs = new Square[4];
                    int j = 0;
                    if(selSqr.left != null){
                        options[j] = "Left"; optionSqrs[j] = selSqr.left; j++;
                    }
                    if(selSqr.up != null){
                        options[j] = "Up"; optionSqrs[j] = selSqr.up; j++;
                    }
                    if(selSqr.right != null){
                        options[j] = "Right"; optionSqrs[j] = selSqr.right; j++;
                    }
                    if(selSqr.down != null){
                        options[j] = "Down"; optionSqrs[j] = selSqr.down; j++;
                    }
                    cont = false;
                    while(!cont){
                        clearScreen();
                        System.out.println("-------------------Round " + rounds + ", " + game.getPlayer(i).getName() + "'s turn-------------------");
                        game.printBoard();
                        System.out.println("Square selected:");
                        game.displaySelected(selSqr);
                        System.out.println();
                        if(scoutSqr != null){

                            //If a player chooses the "scout" option, the square they scouted also gets displayed.
                            System.out.println("Square scouted:");
                            game.displaySelected(scoutSqr);
                            scoutSqr = null;
                            System.out.println();
                        }
                        //Each player chooses the action they want to proceed with
                        System.out.println("Select an option:\n1. Relocate troops\n2. Attack\n3. Scout square\n4. Deselect Square");
                        input = scan.nextLine();
                        while(!isNum(input) || Integer.parseInt(input) > 3 || Integer.parseInt(input) < 1){
                            System.out.println("This input is not a valid choice. Choose again.");
                            input = scan.nextLine();
                        }
                        choice = Integer.parseInt(input);
                        switch(choice){
                            case 1: 
                                //This lets them move units between squares in their own territory.
                                System.out.println("Strength: " + selSqr.num + " units");
                                Square newSqr = null;
                                double amount;
                                while(newSqr == null){
                                    newSqr = insertCoords(game, "What square?", game.getLength(), game.getHeight());
                                    if(newSqr == null){
                                        break;
                                    }
                                    if(newSqr.num2 != i){
                                        newSqr = null;
                                        System.out.println("You don't own this square. Capture it first to put units here.");
                                    }
                                }
                                if(newSqr == null){break;}
                                System.out.print("Strength to transfer: "); input = scan.nextLine();
                                while(!isNum(input)){
                                    System.out.println("This is an invalid input. Enter a valid number.");
                                    System.out.print("Strength to transfer: "); input = scan.nextLine();
                                }
                                amount = Double.parseDouble(input);
                                cont = game.moveForces(selSqr, newSqr.x, newSqr.y, amount, i);
                                break;
                            case 2:
                                //This lets them attack other squares.
                                boolean canBreak = false;
                                while(!canBreak){
                                    System.out.println("Which square to attack? 0 to go back.");
                                    for(int k = 0; k < j; k++){
                                        System.out.println((k + 1) + ". " + options[k]);
                                    }
                                    input = scan.nextLine();
                                    while(!isNum(input) && Integer.parseInt(input) < 0 && Integer.parseInt(input) > j){
                                        System.out.println("This is not a valid input."); 
                                        input = scan.nextLine();
                                    }
                                    
                                    if(!input.equals("0")){
                                        Square adjSqr = optionSqrs[Integer.parseInt(input) - 1];
                                        switch(game.attack(selSqr, adjSqr.x, adjSqr.y, i)){
                                            case -1: cont = false; break;
                                            default : cont = true; canBreak = true; break;
                                        }
                                    }else{cont = false; canBreak = true; break;}
                                }
                                break;
                            case 3:
                                //This lets them scout any square on the board.
                                scoutSqr = insertCoords(game, "Type in coordinates to scout.", game.getLength(), game.getHeight());
                                cont = scoutSqr != null;
                                break;
                            case 4: cont = true; selSqr = null; break;
                                //This lets them deselect the square
                        }
                    }
                }
            }
            //If there is only one player remaining, the final scores are shown.
            Player winner = game.getWinner();
            clearScreen();
            game.printBoard();
            System.out.println("The winner is: " + winner.getName() +"!\nFinal score: " + winner.getScore() + " squares claimed");
        }
    }
}
