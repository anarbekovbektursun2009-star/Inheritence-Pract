package Task1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animals animals = new Animals();

        Sheep sheep = new Sheep();
        sheep.setName("Jeb");
        sheep.setGender("Male");
        sheep.setAge(5);
        sheep.colour = "White";


        Tiger tiger = new Tiger();
        tiger.setName("Tiger");
        tiger.setGender("Male");
        tiger.setAge(11);
        tiger.number = 42;
        sheep.getInfo();
        System.out.println("Colour: " + sheep.colour);
        System.out.println();
        tiger.getInfo();
        System.out.println("Number: " + tiger.number);

    }
}