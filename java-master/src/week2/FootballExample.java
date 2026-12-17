package week2;

class Football{
    Football(){
        System.out.println("constructor is called");
    }
    int players;
    void kick(){
        System.out.print("playing");
    }
}

public class FootballExample {
    public static void main(String[] args){
        Football obj=new Football();
        obj.kick();
    }
}
