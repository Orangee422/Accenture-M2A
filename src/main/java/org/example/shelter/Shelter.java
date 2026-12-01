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
        List<T> listedAnimals = new ArrayList<>();
        listedAnimals.addAll(animals);
        return listedAnimals;
    }

    public List<T> listByAge(){
        List<T> listedAnimals = new ArrayList<>(animals);
        int n = animals.size();
        for(int i = 0; i < n; i++){
            int minIndex = i;
            for(int j = i+1;j<n;j++){
                if(animals.get(j).getAge()<animals.get(minIndex).getAge()){
                    minIndex = j;
                }
            }
            T temp = listedAnimals.get(minIndex);
            listedAnimals.set(minIndex, listedAnimals.get(i));
            listedAnimals.set(i, temp);
        }
        return listedAnimals;
    }

    public List<T> findBySpecies(String species){
        List<T> foundAnimals = new ArrayList<>();
        for(T animal: animals){
            if ((animal.getSpecies().equals(species))){
                foundAnimals.add(animal);
            }
        }
        return foundAnimals;
    }

    public List<T> findAvailableAnimals(){
        List<T> availableAnimals = new ArrayList<>();
        for (T animal : animals){
            if(animal.getAdoptionStatus() == AdoptionStatus.AVAILABLE){
                availableAnimals.add(animal);
            }
        }
        return availableAnimals;
    }

    public List<T> markAsAdopted(String id){
        List<T> markedAnimals = new ArrayList<>();
        for(T animal : animals){
            if(animal.getId().toString().equals(id)){
                animal.markAsAdopted();
                markedAnimals.add(animal);
            }
        }
        return markedAnimals;
    }
}
