package invasion;

import java.util.*;

public class FloodFill {
    /*PLEASE TAKE A NOTE OF THIS: this is how I've set up the board
    canvas[y_coord][x_coord] --> (x, y)
    Traditional use of grid use of grid functions may look like: canvas[x][y] --> (y, x). This is wrong.
    For this project, lines of code may look like this: canvas[y][x] to fix that.

    However, all user-input related functions will not go through this.
    function(x, y) --> square at (x, y)
    */ 

    //Like Square.java, I want FloodFill.java to be used anywhere, thus the naming convention of
    //the variables and methods shown.
    public Square[][] canvas;
    public int xLength, yLength;
    public FloodFill(int row, int col){
        //A generic empty canvas
        this.xLength = col; this.yLength = row;
        canvas = new Square[col][row];

        //An empty canvas will generate empty colorless squares, each assigned 
        for(int i = 0; i < yLength; i ++){
            for (int j = 0; j < xLength; j++){
                canvas[j][i] = new Square("-", j, i, "None");
            }
        }

        //This forloop will now linked all squares together.
        for(int i = 0; i < yLength; i++){
            for(int j = 0; j < xLength; j++){
                //Edge squares will connect to at least one "null" square, and corner squares will connect to at least 2.
                //With this logic, this is a "dobuly-linked" grid.
                if(j < xLength - 1){canvas[j][i].linkRight(canvas[j + 1][i]);}
                if(i < yLength - 1){canvas[j][i].linkDown(canvas[j][i + 1]);}
                if(j > 0){canvas[j][i].linkLeft(canvas[j - 1][i]);}
                if(i > 0){canvas[j][i].linkUp(canvas[j][i - 1]);}
                //If this doesn't make sense, think of it like this: [0][0] will always have a right and down square
                //linked since it's an upper-left corner square.
            }
        }

        //TL;DR --> if square (x, y), left is (x - 1, y), right is (x + 1, y)
        //down is (x, y + 1), up is (x, y - 1).
    }

    //I used a BFS algo for FLoodFill so I don't have random squares that aren't the new color it should be.
    public void bfsFloodFill(int xCoord, int yCoord, String newCol){
        int n = canvas.length;
        int m = canvas[0].length;
        String oldCol = canvas[xCoord][yCoord].color;
        if(oldCol.equals(newCol)){return;}
        Queue<Integer> queueX = new LinkedList<Integer>();
        Queue<Integer> queueY = new LinkedList<Integer>();
        queueX.add(xCoord); queueY.add(yCoord);
        while(!(queueX.isEmpty() && queueY.isEmpty())){
            xCoord = queueX.poll(); yCoord = queueY.poll();
            if(xCoord < 0 || xCoord >= n || yCoord < 0 || yCoord >= m || !canvas[xCoord][yCoord].color.equals(oldCol)){continue;
            }else{
                canvas[xCoord][yCoord].color = newCol;
                queueX.add(xCoord + 1); queueY.add(yCoord);
                queueX.add(xCoord - 1); queueY.add(yCoord);
                queueX.add(xCoord); queueY.add(yCoord + 1);
                queueX.add(xCoord); queueY.add(yCoord - 1);
            }
        }
    }

    //This obviously prints the board
    public void printBoard(){
        System.out.println("\n  y"); 
        System.out.print("x 0");
        for(int i = 0; i < xLength; i++){
            System.out.print(" " + (i+1));
        }
        System.out.println();
        for(int i = 0; i < yLength; i++){
            System.out.print("  " + (i+1) + " ");
            for(int j = 0; j < xLength; j++){
                System.out.print(canvas[j][i].color + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    //This creates a vertial line at the x-coordinate draing down.
    public void makeVertLine(int row, int col, int newId){
        Square sqr = canvas[row][col];
        sqr.num2 = newId;
        canvas[row][col] = sqr;
        if(sqr.down != null){
            //This is a recursive part of the code in which the line will keep going until it 
            //Hits the other side of the board.
            makeVertLine(row, col + 1, newId);
        }
    }

    //This will make a vertial line of a certain length draing down.
    public void makeLimVertLine(int row, int col, int length, int currLength, int newId){
        Square sqr = canvas[row][col];
        sqr.num2 = newId;
        canvas[row][col] = sqr;
        System.out.println(row + " " + col);
        System.out.println(currLength + " " + length + " "+ (currLength < length));
        if(sqr.down != null && currLength < length){
            //This is a recursive part of the code in which the line will keep going until it 
            //Hits the other side of the board.
            makeLimVertLine(row, col + 1, length, currLength + 1, newId);
        }
    }

    //This creates a horizontal line at the y-coordinate.
    public void makeHozLine(int row, int col, int newId){
        Square sqr = canvas[row][col];
        sqr.num2 = newId;
        canvas[row][col] = sqr;
        if(sqr.down != null){
            //This is a recursive part of the code in which the line will keep going until it 
            //Hits the other side of the board.
            makeHozLine(row + 1, col, newId);
        }
    }

    //This creates a horizontal line of a certain length draing down.
    public void makeLimHozLine(int row, int col, int length, int currLength, int newId){
        Square sqr = canvas[row][col];
        sqr.num2 = newId;
        canvas[row][col] = sqr;
        if(sqr.down != null && currLength < length){
            //This is a recursive part of the code in which the line will keep going until it 
            //Hits the other side of the board.
            makeLimHozLine(row + 1, col, length, currLength + 1, newId);
        }
    }

    public void replaceCol(String oldCol, String newCol){
        for(int i = 0; i < yLength; i++){
            for(int j = 0; j < xLength; j++){
                if(canvas[j][i].color.equalsIgnoreCase(oldCol)){canvas[j][i].color = newCol;}
            }
        }
    }

    public Square getSquare(int x, int y){ //Returns a specific square
        return canvas[x][y];
    }

    public void printSqr(int x, int y){
        //Prints only the suqare's coordinates
        Square sqr = canvas[x][y];
        System.out.println("x: " + sqr.x + "  y: " + sqr.y);
    }
    public void colorOne(int x, int y, String newCol){
        //Colors another part of the board.
        canvas[x][y].color = newCol;
    }
    public void setSquare(Square sqr, int x, int y){
        //Sets the square on the canvas
        canvas[x][y] = sqr;
    }
    public void setTxt(String text, int x, int y){
        //Chances a square's text
        canvas[x][y].text = text;
    }

    public void adminSquare(int x, int y, double num, String col){
        //This method is a dev function and will not be user-accessable
        canvas[x][y].color = col;
        canvas[x][y].num = num;
    }
}
