public class HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder names = new StringBuilder();
            
            // Step 1: Add every name WITH a comma and space after it
            for (String name : args) {
                names.append(name).append(", ");
            }
            
            // Step 2: Chop off the very last comma and space we don't need
            String finalNames = names.substring(0, names.length() - 2);
            
            System.out.println("Hello, " + finalNames + "!");
        }
    }
}