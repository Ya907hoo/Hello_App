public class uc5 {
    public static void main(String[] args) {

        StringBuilder namesBuilder = new StringBuilder();
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }
        boolean first = true;
        for (String name : args) {
            if (!first) {
                namesBuilder.append(", ");
            }
            namesBuilder.append(name);
            first = false;
        }
        String message = "Hello, " + namesBuilder.toString() + "!";
        System.out.println(message);
    }
}