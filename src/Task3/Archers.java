package Task3;

public class Archers extends Sparta{
    int arrowRange;
    int accuracy;

    public Archers(String name,int count,int arrowRange,int accuracy){
        super(name, count);
        this.arrowRange=arrowRange;
        this.accuracy=accuracy;
    }

    @Override
    public String toString() {
        return "Название отряда лучноков " +name+"\n"
                +"Количество: "+count+"\n"
                +"Дальность: "+ arrowRange +"метров"+ ", Точность: " + accuracy+"%";
    }
}
