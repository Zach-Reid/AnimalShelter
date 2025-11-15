public class Animal {
    String type; // Type of animal ("dog" or "cat")
    int timestamp; // The time when the animal arrived in the shelter

    // Constructor
    public Animal(String type, int timestamp) {
        this.type = type;
        this.timestamp = timestamp;
    }

    // Getters
    public String getType() {
        return type;
    }

    public int getTimestamp() {
        return timestamp;
    }
}
