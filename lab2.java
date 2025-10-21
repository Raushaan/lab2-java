package edu.neu.mgen.lab2;

// LAB2

/* program that uses inheritance for animal class and bird , land , fishes as sub-class
 * this program uses polymorphism, encapsulation and abstraction
 */

// pareent-class animal
class Animal {
    String speciesName;
    double typicalSize;   
    double typicalWeight; 
    String dietType;      

    public Animal(String speciesName, double typicalSize, double typicalWeight, String dietType) {
        this.speciesName = speciesName;
        this.typicalSize = typicalSize;
        this.typicalWeight = typicalWeight;
        this.dietType = dietType;
    }

    public void showDetails() {
        System.out.println("Species: " + speciesName);
        System.out.println("Typical Size: " + typicalSize + " meters");
        System.out.println("Typical Weight: " + typicalWeight + " kg");
        System.out.println("Diet Type: " + dietType);
    }
}

// sub-class Birds
class Bird extends Animal {
    double wingspan;  
    boolean canFly;

    public Bird(String speciesName, double typicalSize, double typicalWeight, String dietType,
                double wingspan, boolean canFly) {
        super(speciesName, typicalSize, typicalWeight, dietType);
        this.wingspan = wingspan;
        this.canFly = canFly;
    }

    @Override
    public void showDetails() {
        System.out.println("\n----- Bird Details -----");
        super.showDetails();
        System.out.println("Wingspan: " + wingspan + " meters");
        System.out.println("Can Fly: " + (canFly ? "Yes" : "No"));
    }
}

// sub-class Land Animals
class LandAnimal extends Animal {
    int numberOfLegs;
    boolean hasTail;

    public LandAnimal(String speciesName, double typicalSize, double typicalWeight, String dietType,
                      int numberOfLegs, boolean hasTail) {
        super(speciesName, typicalSize, typicalWeight, dietType);
        this.numberOfLegs = numberOfLegs;
        this.hasTail = hasTail;
    }

    @Override
    public void showDetails() {
        System.out.println("\n---- Land Animal Details ----");
        super.showDetails();
        System.out.println("Number of Legs: " + numberOfLegs);
        System.out.println("Has Tail: " + (hasTail ? "Yes" : "No"));
    }
}

// sub-class Fish
class Fish extends Animal {
    int numberOfFins;
    boolean isSaltwater;

    public Fish(String speciesName, double typicalSize, double typicalWeight, String dietType,
                int numberOfFins, boolean isSaltwater) {
        super(speciesName, typicalSize, typicalWeight, dietType);
        this.numberOfFins = numberOfFins;
        this.isSaltwater = isSaltwater;
    }

    @Override
    public void showDetails() {
        System.out.println("\n----- Fish Details -----");
        super.showDetails();
        System.out.println("Number of Fins: " + numberOfFins);
        System.out.println("Lives in Saltwater: " + (isSaltwater ? "Yes" : "No"));
    }
}


public class lab2 {
    public static void main(String[] args) {
        // Create examples of each animal type
        Bird eagle = new Bird("Eagle", 0.7, 6.5, "Predator", 2.3, true);
        LandAnimal elephant = new LandAnimal("Elephant", 3.0, 5400, "Vegetarian", 4, true);
        Fish clownfish = new Fish("Clownfish", 0.1, 0.2, "Omnivore", 7, false);

        // Display details using polymorphism
        eagle.showDetails();
        elephant.showDetails();
        clownfish.showDetails();
    }
}
/*   OUTPUT
---- Bird Details ----
Species: Eagle
Typical Size: 0.7 meters
Typical Weight: 6.5 kg
Diet Type: Predator
Wingspan: 2.3 meters
Can Fly: Yes

--- Land Animal Details ---
Species: Elephant
Typical Size: 3.0 meters
Typical Weight: 5400.0 kg
Diet Type: Vegetarian
Number of Legs: 4
Has Tail: Yes

---- Fish Details ----
Species: Clownfish
Typical Size: 0.1 meters
Typical Weight: 0.2 kg
Diet Type: Omnivore
Number of Fins: 7
Lives in Saltwater: No
*/
