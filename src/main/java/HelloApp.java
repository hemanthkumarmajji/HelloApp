public class HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // The ultimate shortcut: Join everything in 'args' with a comma and space!
            String allNames = String.join(", ", args);
            
            System.out.println("Hello, " + allNames + "!");
        }
    }
}