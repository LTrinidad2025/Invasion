package invasion;

public class Player {
    private String name;
    private int score;
    private int num;
    private String txt; //Text will represent their color
    //Player 1 is "r"ed, player 2 is "b"lue, player 3 is "g"reen, and player 4 is "y"ellow
    private String txt2;
    public Player(String name, String col){
        //Constructor method for the player
        this.name = name;
        this.num = 0;
        this.score = 0;
        this.txt = col;
        this.txt2 = null;
    }

    public Player(String name, String col, String txt2){
        //Constructor method for the player
        this.name = name;
        this.num = 0;
        this.score = 1;
        this.txt = col;
        this.txt2 = txt2;
    }

    //accessor methods for the Player class
    public String getName(){return this.name;}
    public String getTxt(){return this.txt;}
    public int getScore(){return this.score;}
    public int getNum(){return this.num;}
    public String getTxt2(){return this.txt2;}

    //mutator methods for the Player class
    public void addNum(int num){this.num += num;}
    public void addScore(int num){this.score += num;}
}
