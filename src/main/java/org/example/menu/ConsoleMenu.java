package org.example.menu;

import org.example.model.*;
import org.example.shelter.Shelter;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final Shelter<Animal> shelter;
    private final Scanner scanner =  new Scanner(System.in);
    public ConsoleMenu(Shelter<Animal> shelter) {
        this.shelter = shelter;
    }

    private final List<MenuOption> options = List.of(
            new MenuOption(1, "Add animal"),
            new MenuOption(2, "List all animals"),
            new MenuOption(3, "Find animals"),
            new MenuOption(4, "List available animals"),
            new MenuOption(5, "Mark animal as adopted"),
            new MenuOption(6, "List all animals by age"),
            new MenuOption(0, "Exit")
    );

    public void start(){
        while (true){
                printMenu();
                int userInput = scanner.nextInt();
                switch(userInput){
                    case 1:
                        addAnimal();
                        break;
                    case 2:
                        listAllAnimals();
                        break;
                    case 3:
                        findAnimalsBySpecies();
                        break;
                    case 4:
                        listAvailableAnimals();
                        break;
                    case 5:
                        markAnimalsAsAdopted();
                        break;
                    case 6:
                        listByAge();
                        break;
                    case 0:
                        System.out.println("Goodbye !");
                        return;
                    default:
                        System.out.println("Incorrect input, please try again!");
                }

            }
        }

    private void printMenu(){
        for(MenuOption option : options){
            System.out.println(option.number() + ". "+ option.label());
        }
    }

    private void addAnimal(){
        System.out.println("Enter name: ");
        scanner.nextLine();
        String name = scanner.nextLine();
        System.out.println("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter animal species (Dog, Cat, Bird): ");
        String chosenAnimal = scanner.nextLine();
        switch (chosenAnimal){
            case "Dog":
                addDog(age, name);
                System.out.println("Added a dog: age: " + age + " name: " + name);
                break;
            case "Cat":
                addCat(age, name);
                System.out.println("Added a cat: age: " + age + " name: " + name);
                break;
            case "Bird":
                addBird(age, name);
                System.out.println("Added a bird: age: " + age + " name: " + name);
                break;
            default:
                System.out.println("Didnt understand your input!");
                break;
        }
    }

    public void listAllAnimals(){
        System.out.println("Listing all animals");
        shelter.getAllAnimals().forEach(System.out::println);
    }

    public void findAnimalsBySpecies(){
        System.out.println("Enter species: ");
        scanner.nextLine();
        String species = scanner.nextLine();
        System.out.println("Finding species: " + species);
        shelter.findBySpecies(species).forEach(System.out::println);
    }

    public void listAvailableAnimals(){
        System.out.println("Listing all available animals");
        shelter.findAvailableAnimals().forEach(System.out::println);
    }
    public void markAnimalsAsAdopted(){
        System.out.println("Enter animal ID");
        scanner.nextLine();
        String id = scanner.nextLine();
        shelter.markAsAdopted(id);
        for (Animal animal : shelter.getAllAnimals()){
            if(animal.getId().toString().equals(id)){
                System.out.println("Marked your animal as adopted !");
                return;
            }
        }
        System.out.println("Wrong ID, didn't find your animal !");
    }

    public void listByAge(){
        System.out.println("Listing all animals by age");
        shelter.listByAge().forEach(System.out::println);
    }



    private void addDog(int age, String name){
        Dog dog = new Dog(new AnimalId(), name, age);
        shelter.addAnimal(dog);
    }
    private void addCat(int age, String name){
        Cat cat = new Cat(new AnimalId(), name, age);
        shelter.addAnimal(cat);
    }
    private void addBird(int age, String name){
        Bird bird = new Bird(new AnimalId(), name, age);
        shelter.addAnimal(bird);
    }
    
}
