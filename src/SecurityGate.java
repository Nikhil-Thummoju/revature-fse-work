public class SecurityGate {
    public static void main(String[] args) {
        String passengerName = "Amelia Barner";
        int passengerAge = 25;
        double passengerBaggageWeight = 18.5;
        boolean passengerHasBoardingPass = true;
        char gender  = 'F';

        System.out.print("Processing passenger : " + passengerName);
        System.out.print(" Checking baggage weight: " + passengerBaggageWeight+ "kg");
        System.out.print("Passenger:" +  passengerName + "is allowed to board the plane: " +passengerHasBoardingPass);
    }
}
