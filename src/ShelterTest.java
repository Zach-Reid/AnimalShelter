public class ShelterTest {
    public static void main(String[] args) {
        // Create an instance of the animal shelter
        AnimalShelter shelter = new AnimalShelter();

        // Enqueue animals (dog, cat, dog)
        shelter.enqueue("dog");
        shelter.enqueue("cat");
        shelter.enqueue("dog");

        // Print state of shelter after enqueueing animals
        System.out.println("Initial Shelter State:");
        shelter.printState();

        // Dequeue any animal (oldest)
        Animal adoptedAny = shelter.dequeueAny();
        System.out.println("\nAdopted Animal (Any): " + adoptedAny.getType() + " at timestamp " + adoptedAny.getTimestamp());

        // Print the state again
        System.out.println("\nShelter State after adopting any animal:");
        shelter.printState();

        // Dequeue a dog
        Animal adoptedDog = shelter.dequeueDog();
        System.out.println("\nAdopted Dog: " + adoptedDog.getType() + " at timestamp " + adoptedDog.getTimestamp());

        // Print the state again
        System.out.println("\nShelter State after adopting a dog:");
        shelter.printState();

        // Dequeue a cat
        Animal adoptedCat = shelter.dequeueCat();
        System.out.println("\nAdopted Cat: " + adoptedCat.getType() + " at timestamp " + adoptedCat.getTimestamp());

        // Print final state
        System.out.println("\nFinal Shelter State:");
        shelter.printState();
    }
}
