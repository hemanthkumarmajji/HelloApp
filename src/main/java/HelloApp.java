public class HelloApp {
    public static void main(String[] args) {
        // Use a ternary operator to set the name
        String name = (args.length > 0) ? args[0] : "World";
        
        // Print the personalized greeting
        System.out.println("Hello, " + name + "!");
    }
}