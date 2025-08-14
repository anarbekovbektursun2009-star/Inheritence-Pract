package Task3;

public class Knights extends Sparta{
    String weapon;
    int armor;

    public Knights(String name, int count,String weapon,int armor){
        super(name, count);
        this.weapon=weapon;
        this.armor=armor;
    }


    @Override
    public String toString() {
        return "Название отряда рыцарей "+name+"\n"+
                "Количество: "+count+"\n"+
                "Оружие: "+weapon+"\n"+
                "Прочность брони: "+armor+"%";
    }
}
