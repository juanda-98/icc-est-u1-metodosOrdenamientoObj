package controllers;

import models.Person;

public class PersonController {
    
    //metodo que ordena un arrego de personas
    //por su edad (age), con metodo de insercion
    public void sortPersonByAge(Person[] personas){
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i - 1;
            while (j >=0 && personas[j].getAge() > aux.getAge()) {
                personas[j + 1] = personas[j];
                j--;
            }
            personas[j + 1] = aux;
        }
    }
    public void sortPersonByName(Person[] personas){
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i - 1;
            while (j >=0 && personas[j].getName().compareTo(aux.getName()) > 0) { //asics
                // si me devuelve un numero mayor a 0, significa que el nombre de personas[j] es mayor al nombre de aux
                personas[j + 1] = personas[j];
                j--;
            }
            personas[j + 1] = aux;
        }
    }
    //Metodo ordena las personas segun el
    // PREMEDIO de sus notas con seleccion
    public void sortPersonByAvrNotas(Person[] personas){
        for (int i = 0; i < personas.length - 1; i++) {
            int index = i;
            for (int j = i + 1; j < personas.length; j++) {
                int avrJ = personas[j].getPromedio()[0];
                if (avrJ < personas[index].getPromedio()[0])
                    index = j;
                
            }
            if (i != index) {
                // Intercambiar personas[i] con personas[index]
                Person aux = personas[i];
                personas[i] = personas[index];
                personas[index] = aux;
            }
        }
    }

}

