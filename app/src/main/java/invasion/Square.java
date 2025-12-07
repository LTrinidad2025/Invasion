package invasion;

public class Square {
    //Squares act like nodes in a sense, but instead of connecting to two other nodes,
    //These connect to other squares on all of its sides (four each)
    //I want my squares to contain general information, i.e. can be used for any project,
    //thus the variable naming as shown below.

    public String color = "W"; //Obviously a color if it has/needs one. White by default.
    public String text; //Any text information about the square
    public double num; //For Invasion, this'll be the "Army Power Point" to determine battles.
    public int num2; //For Invasion, this will mark who owns what square via indexes.
    public int x; //Dictates its position on the board
    public int y;
    public boolean bool;

    //Here are the "linking" squares.
    public Square up; 
    public Square down;
    public Square left;
    public Square right;
    
    public Square(String color, int x, int y, String text){
        this.color = color; this.x = x; this.y = y;
        this.text = text; this.num = 0;
        this.up = this.down = this.left = this.right = null;
        this.bool = false;
        this.num2 = 7;
    }

    //Each square may be linked to neighboring squares, similar to how nodes link together in linked-lists.
    public void linkUp(Square up){this.up = up;}
    public void linkDown(Square down){this.down = down;}
    public void linkLeft(Square left){this.left = left;}
    public void linkRight(Square right){this.right = right;}
}
