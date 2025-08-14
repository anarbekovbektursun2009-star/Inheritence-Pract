package Task3;

public class Philosophers extends Sparta{
    String school;
    int wisdoom;

    public Philosophers(String name,int count,String school,int wisdoom){
        super(name,count);
        this.school=school;
        this.wisdoom=wisdoom;
    }

    @Override
    public String toString() {
        return "Название отряда целителей " +name+"\n"+
                "Количество целителей: " +count+"\n"+
                "Образование школы "+school + "\n" +
                "Качество: " + wisdoom +"%";
    }
}
