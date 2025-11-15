import java.util.LinkedList;
import java.util.Queue;

public class AnimalShelter {
    private final Queue<Animal> dogQueue; // Queue for dogs
    private final Queue<Animal> catQueue; // Queue for cats
    private final Queue<Animal> generalQueue; // General queue to maintain order of arrival
    private int timestamp; // Timestamp counter to ensure FIFO order

    // Constructor
    public AnimalShelter() {
        dogQueue = new LinkedList<>();
        catQueue = new LinkedList<>();
        generalQueue = new LinkedList<>();
        timestamp = 0;
    }

    // Enqueue an animal into the shelter
    public void enqueue(String type) {
        timestamp++;
        Animal animal = new Animal(type, timestamp);

        if (type.equals("dog")) {
            dogQueue.add(animal);
        } else if (type.equals("cat")) {
            catQueue.add(animal);
        }
        generalQueue.add(animal);
    }

    // Dequeue any animal (oldest one in the shelter)
    public Animal dequeueAny() {
        if (generalQueue.isEmpty()) {
            return null; // No animals in the shelter
        }

        Animal animal = generalQueue.poll(); // Get the first animal in the general queue
        if (animal.getType().equals("dog")) {
            dogQueue.poll(); // Remove from the dog queue
        } else {
            catQueue.poll(); // Remove from the cat queue
        }
        return animal;
    }

    // Dequeue the oldest dog
    public Animal dequeueDog() {
        if (dogQueue.isEmpty()) {
            return null; // No dogs available
        }

        Animal dog = dogQueue.poll();
        generalQueue.remove(dog); // Remove the dog from the general queue
        return dog;
    }

    // Dequeue the oldest cat
    public Animal dequeueCat() {
        if (catQueue.isEmpty()) {
            return null; // No cats available
        }

        Animal cat = catQueue.poll();
        generalQueue.remove(cat); // Remove the cat from the general queue
        return cat;
    }

    // Helper method to display the current state of the shelter
    public void printState() {
        System.out.println("Dogs in Shelter: ");
        dogQueue.forEach(dog -> System.out.println("Dog at timestamp: " + dog.getTimestamp()));

        System.out.println("Cats in Shelter: ");
        catQueue.forEach(cat -> System.out.println("Cat at timestamp: " + cat.getTimestamp()));
    }
}
