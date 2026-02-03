import java.util.Scanner;

public class SecurityGate {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);

        System.out.println("Enter the passenger Name: ");
        String passengerName = scan.next();

        System.out.println("Enter the passenger Age: ");
        int passengerAge = scan.nextInt();

        System.out.println("Enter the passenger BaggageWeight : ");
        double passengerBaggageWeight = scan.nextDouble();

        System.out.println("Enter the passenger have baggage or not: ");
        boolean passengerHasBoardingPass = scan.nextBoolean();

        System.out.println("Enter  Gender M or F : ");
        char gender  = scan.next().charAt(0);

        System.out.print("Processing passenger : " + passengerName);
        System.out.print(" Checking baggage weight: " + passengerBaggageWeight+ "kg");
        System.out.print("Passenger:" +  passengerName + "is allowed to board the plane: " +passengerHasBoardingPass);
    }
}
