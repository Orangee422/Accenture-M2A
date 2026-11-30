package org.example.shelter;

import org.example.model.AdoptionStatus;
import org.example.model.Animal;
import org.example.model.AnimalId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Shelter <T extends Animal>{
    private final List<T> animals = new ArrayList<>();

    public void addAnimal(T animal){
        animals.add(animal);
    }

    public List<T> getAllAnimals(){
        for (T animal : animals){
            System.out.println(animal);
        }
        return Collections.unmodifiableList(animals);
    }

    public List<T> listByAge(){
        int n = animals.size();
        for(int i = 0; i < n; i++){
            int minIndex = i;
            for(int j = i+1;j<n;j++){
                if(animals.get(j).getAge()<animals.get(minIndex).getAge()){
                    minIndex = j;
                }
            }
            T temp = animals.get(minIndex);
            animals.set(minIndex, animals.get(i));
            animals.set(i, temp);
        }
        for(T animal : animals){
            System.out.println(animal);
        }
        return Collections.unmodifiableList(animals);
    }

    public boolean findBySpecies(String species){
        for(T animal: animals){
            if (animal.getSpecies().equals(species)){
                System.out.println(animal);
                return true;
            }
        }
        return false;
    }

    public List<T> findAvailableAnimals(){
        for (T animal : animals){
            if(animal.getAdoptionStatus() == AdoptionStatus.AVAILABLE){
                System.out.println(animal);
            }
        }
        return Collections.unmodifiableList(animals);
    }

    public String markAsAdopted(String id){
        for(T animal : animals){
            if(animal.getId().toString().equals(id)){
                animal.markAsAdopted();
                return(("Adopted " + animal.getName() + " " + animal.getAge()));
            }
        }
        return("Can't find your animal!");
    }
}
