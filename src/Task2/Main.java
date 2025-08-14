package Task2;

public class Main {
    public static void main(String[] args) {
        AutoSalon autoSalon=new AutoSalon();

        BMW bmw=new BMW("qaqa","Bishkek","Kyrgsztan",14,"BMW X5",1100000,"Black",2006);
        Merc merc=new Merc("qaqa","Bishkek","Kyrgsztan",6,"MB C-Cass",2700000,"White",2021);
        Nissan nissan=new Nissan("qaqa","Bishkek","Kyrgsztan",5,"Nissan Altima",880000,"White",2014);


        autoSalon.getInfos("qaqa","Bishkek","Kyrgsztan",60);
        bmw.getInfo();
        merc.getInfo();
        nissan.getInfo();


    }
}
