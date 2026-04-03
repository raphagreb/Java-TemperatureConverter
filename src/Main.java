void main() {
    String answer;
    Scanner scanner = new Scanner(System.in);
    do  {
        System.out.print("Do you want to convert to (Celsius) or (Fahrenheit): ");
        answer = scanner.nextLine();
    }while (!answer.equalsIgnoreCase("celsius") && !answer.equalsIgnoreCase("fahrenheit"));

    if (answer.equalsIgnoreCase("fahrenheit")){
        System.out.print("Enter a Celsius Temperature: ");

        double celsiusTemperature = scanner.nextDouble();
        // F = (C * 9/5) + 32
        double convertedTemperature = (celsiusTemperature * 9/5) + 32;
        System.out.println("Your Converted Temperature is: " + convertedTemperature + " °F");
    }
    else if (answer.equalsIgnoreCase("celsius")){
        System.out.print("Enter a Fahrenheit Temperature: ");

        double fahrenheitTemperature = scanner.nextDouble();
        // C = (F - 32) * 5/9
        double convertedTemperature = (fahrenheitTemperature - 32) * 5/9;
        System.out.println("Your Converted Temperature is: " + convertedTemperature + " °C");
    }
}