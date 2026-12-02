package s03.discussion;

public class Datatype {

    public static void main(String[] args) {
        boolean isActive = false;
        char middleInitial = 'D';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000;
        long num4 = 10_000_0000000L;
        float price = 10.8263F;
        double price2 = 78.3824682468274;
        String firstName = "Cyrelle";
        String lastName = "DelaPena";


        // expected output; DelaPena Cyrelle D
        System.out.println(lastName + ", " + firstName + " " + middleInitial + ". ");


        // concatenation (+) -> is the process of joining two or more strings together

    }
}
