package s03.activity;

public class DataType_Activity {
    public static void main(String[] args) {

        // DATA TYPE + VARIABLES 
        boolean isJavaFun = true;
        byte StudentAge  = 19;
        short yearLevel = 2;
        int enrollmentCount = 11_034;
        long worldPopulation= 11_743_8492947584385L;
        float bodyTemperature = 13.4782F;
        double ExactPi = 1.0276392730;
        char Section = 'B';
        String  Student_Name = "Cyrelle Dela Pena";

        // DECLARE
        System.out.println("====================================");
        System.out.println("       JAVA DATA TYPES ACTIVITY");
        System.out.println("====================================");
        System.out.println();

        System.out.println("Student Name (String) : " + Student_Name);
        System.out.println("Section (char)        : " + Section);
        System.out.println("Student Age (byte)    : " + StudentAge);
        System.out.println("Year Level (short)    : " + yearLevel);
        System.out.println("Enrollment Count (int): " + enrollmentCount);
        System.out.println("World Population(long): " + worldPopulation);
        System.out.println("Body Temperature(float): " + bodyTemperature + " °C");
        System.out.println("Exact Pi (double)     : " + ExactPi);
        System.out.println("Is Java Fun?(boolean) : " + isJavaFun);
    }

}
