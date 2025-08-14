package Task3;

public class Sparta {
    String name;
    int count;


    public Sparta(){
    }
    public Sparta(String name, int count) {
        this.name = name;
        this.count = count;
    }
    public int Count(){
        return count;
    }


    @Override
    public String toString() {
        return name  + ". Количество " + count ;
    }
}
