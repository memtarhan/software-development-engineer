public class HelloGoodbye {
    public static void main(String[] args) {
        String first = args[0];
        String last = args[1];

        String helloMessage = "Hello " + first + " and " + last + ".";

        String temp = last;
        last = first;
        first = temp;

        String goodbyeMessage = "Goodbye " + first + " and " + last + ".";

        System.out.println(helloMessage);
        System.out.println(goodbyeMessage);
    }
}
