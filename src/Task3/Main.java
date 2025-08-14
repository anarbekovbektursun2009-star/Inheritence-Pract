package Task3;

public class Main {
    public static void main(String[] args) {
        Sparta[]army={
                new Archers("Лучники",40,120,85),
                new Knights("Рыцари",23,"Меч",100),
                new Horsemans("Всадники",10,60, 100),
                new Philosophers("Философы",8,"Школа",60)
        };
        System.out.println("Спартанская армия ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        all(army);
    }
    public static void all(Sparta[] army){
        for (Sparta w: army){
            System.out.println(w);
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        }
    }


}
