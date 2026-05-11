import controllers.PersonController;
import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] persona= {
            new Person("Juan", 25, new int[]{10, 15, 20}),
            new Person("Ana", 19, new int[]{15, 15, 20}),
            new Person("Carlos", 30, new int[]{10, 10, 10}),
            new Person("Maria", 22, new int[]{20, 15, 20}),
            new Person("Diego", 15, new int[]{20, 20, 20})
        };
        System.out.println("Personas sin ordenar:");
        for (Person person : persona) {
            System.out.println(person.toString());
        }
        PersonController  personController = new PersonController();
        personController.sortPersonByAge(persona);
        System.out.println("\nPersonas ordenadas por edad:");
        for (Person person : persona) {
            System.out.println(person.toString());
        } 
    }
}
