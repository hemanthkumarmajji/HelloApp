public class HelloApp {
    public static void main(String[] args) {
        // If there are no arguments, print the default
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Create a construction zone for our names
            StringBuilder names = new StringBuilder();
            
            // The Enhanced For Loop: "For every 'name' inside our 'args' list..."
            for (String name : args) {
                // If we already have a name in our builder, add a comma and space first
                if (names.length() > 0) {
                    names.append(", ");
                }
                // Stick the new name onto the end
                names.append(name);
            }
            
            // Print the final built message
            System.out.println("Hello, " + names.toString() + "!");
        }
    }
}