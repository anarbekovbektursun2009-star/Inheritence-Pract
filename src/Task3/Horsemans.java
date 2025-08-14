package Task3;

public class Horsemans extends Sparta{
    int speed;
    int stamina;
    public Horsemans(String name,int count,int speed,int stamina){
        super(name, count);
        this.speed=speed;
        this.stamina=stamina;
    }

    @Override
    public String toString() {
        return "Название отряда всадников "+name +"\n"+
                "Количество: " +count+"\n"+
                "Скорость: "+speed +"км/час, "+"Выносливость: " + stamina ;
    }
}
