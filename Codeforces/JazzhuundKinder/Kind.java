package Codeforces.JazzhuundKinder;

public class Kind {

    private int id;
    private int candies;


    public Kind(int Id, int Candies){
        id=Id;
        candies=Candies;
    }

    public int getCandies() {
        return candies;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCandies(int candies) {
        this.candies = candies;
    }

}
