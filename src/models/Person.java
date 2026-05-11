package models;
public class Person {
    private String name;
    private int age;
    private int[] notas;

    public int[] getNotas() {
        return notas;
    }
    public void setNotas(int[] notas) {
        this.notas = notas;
    }
    public Person(String name, int age, int[] notas) {
        this.name = name;
        this.age = age;
        this.notas = notas;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int[] getPromedio() {
        int sum = 0;
        for (int nota : notas) {
            sum += nota;
        }
        return new int[]{sum / (int) notas.length};
    }

    @Override
    public String toString() {
        return "Person [name= " + name + ", age= " + age + ", promedio= " + getPromedio()[0] + "]";
    }
    
    //Ordenar el arreglo de personas por un valor de su nombre
    //el valor del nombre sera la cantidad de letras
    //donde las vocales valen 5
    //consonantes valen el valor de la edad
    //Ej: Juan 20               Ana 80
    //20 + 5 + 5 + 20 = 50      5 + 80 + 5 = 90

    public int getPersonNameValue() {
        int value = 0;
        for (int i = 0; i < name.length(); i++) {
            char letra = name.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u')
                value += 5;
            else
                value += age;
        }
        return value;
    }
}
