public class HelloApp {
    public static void main(String[] args) {
        if (args.length > 0) {
            // This is the magic "glue". It takes all the names in args
            // and joins them together with a comma and a space.
            String allNames = String.join(", ", args);
            
            System.out.println("Hello, " + allNames + "!");
        } else {
            // The default fallback we built in UC3
            System.out.println("Hello, World!");
        }
    }
}