import java.util.Scanner;
public class Runner {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Pet pet1 = new Pet();
        System.out.println(pet1);
        Pet pet2 = new Pet("Buster", "Dog", 11);
        System.out.println(pet2);
        System.out.println("Enter animal type:");
        String type = scnr.nextLine();
        System.out.println("Enter animal name:");
        String name = scnr.nextLine();
        System.out.println("Enter animal age:");
        int age = scnr.nextInt();
        Pet pet3 = new Pet();
        pet3.setType(type);
        pet3.setName(name);
        pet3.setAge(age);
        System.out.println();
        System.out.println(pet3);
    }
}