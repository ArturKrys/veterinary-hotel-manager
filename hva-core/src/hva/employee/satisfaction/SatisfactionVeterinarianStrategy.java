package hva.employee.satisfaction;

import hva.employee.satisfaction.SatisfactionCalculation;
import hva.employee.Employee;
import hva.employee.Veterinarian;

public class SatisfactionVeterinarianStrategy implements SatisfactionCalculation {
    @Override
    public int calculateSatisfaction(Employee employee) {
        Veterinarian veterinarian = (Veterinarian) employee;
        return (int) Math.round(20 - calculateWork(veterinarian));
    }

    public double calculateWork(Veterinarian veterinarian) {
        return veterinarian.getSpecializedSpecies().values().stream()
                           .mapToDouble(species -> species.obtainNumberAnimals() / species.obtainNumberVeterinarians())
                           .sum();
    }
}
