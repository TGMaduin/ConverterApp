package se.lexicon;

public class ConverterApp {

    private final double CURRENCY_SEK_TO_USD_FACTOR = 10.87;
    private final double CURRENCY_SEK_TO_EUR_FACTOR = 11.32;
    private final double SPEED_KMH_TO_MPS_FACTOR = 3.6;
    private final double TEMP_C_TO_F_OFFSET = 32;
    private final double TEMP_C_TO_F_FACTOR = 9.0 / 5.0;

    /*========================================================
    |                    CONVERSION METHODS                  |
    ========================================================*/

    public double currencySEKtoUSD(double sek){
        return sek / CURRENCY_SEK_TO_USD_FACTOR;
    }

    public double currencySEKtoEUR(double sek){
        return sek / CURRENCY_SEK_TO_EUR_FACTOR;
    }

    public double speedKMHtoMPS(double kmh){
        return kmh / SPEED_KMH_TO_MPS_FACTOR;
    }

    public double speedMPStoKMH(double mps){
        return mps * SPEED_KMH_TO_MPS_FACTOR;
    }

    public double temperatureFtoC(double f){
        return (f - TEMP_C_TO_F_OFFSET) / TEMP_C_TO_F_FACTOR;
    }

    public double temperatureCtoF(double c){
        return (c * TEMP_C_TO_F_FACTOR) + TEMP_C_TO_F_OFFSET;
    }

    /*========================================================
    |                      MENU METHODS                      |
    ========================================================*/

    public boolean mainMenu(){
        IO.println("""
                ==================================
                      LEXICON CONVERTER APP
                ==================================
                1. Temperature Converter
                2. Currency Converter
                3. Speed Converter
                4. Exit
                ==================================
                """);
        int choice = userMenuSelection();
        switch(choice){
            case 1:
                temperatureMenu();
                break;
            case 2:
                currencyMenu();
                break;
            case 3:
                speedMenu();
                break;
            case 4:
                return false;
        }
        IO.print("Continue? (yes/no): ");
        String cont = IO.readln();
        if (cont.equals("no")){
            return false;
        }
        return true;
    }

    public void currencyMenu(){
        IO.println("""
                   ---- Currency Converter ----
                Convert:
                  1. SEK to USD
                  2. SEK to EUR
                """);
        int choice = userMenuSelection();
        IO.print("Enter amount in SEK: ");
        double amount = Double.parseDouble(IO.readln());
        double result;
        switch(choice){
            case 1:
                result = currencySEKtoUSD(amount);
                IO.println(String.format("Result: %.2f SEK = %.2f USD", amount, result));
                break;
            case 2:
                result = currencySEKtoEUR(amount);
                IO.println(String.format("Result: %.2f SEK = %.2f EUR", amount, result));
                break;
        }

    }

    public void speedMenu(){
        IO.println("""
                   ---- Speed Converter ----
                Convert:
                  1. km/h to m/s
                  2. m/s to km/h
                """);
        int choice = userMenuSelection();
        double amount, result;
        switch(choice){
            case 1:
                IO.print("Enter speed in km/h: ");
                amount = Double.parseDouble(IO.readln());
                result = speedKMHtoMPS(amount);
                IO.println(String.format("Result: %.2f km/h = %.2f m/s", amount, result));
                break;
            case 2:
                IO.print("Enter speed in m/s: ");
                amount = Double.parseDouble(IO.readln());
                result = speedMPStoKMH(amount);
                IO.println(String.format("Result: %.2f m/s = %.2f km/h", amount, result));
                break;
        }
    }

    public void temperatureMenu(){
        IO.println("""
                   ---- Temperature Converter ----
                Convert:
                  1. C to F
                  2. F to C
                """);
        int choice = userMenuSelection();
        double amount, result;
        switch(choice){
            case 1:
                IO.print("Enter temperature in C: ");
                amount = Double.parseDouble(IO.readln());
                result = temperatureCtoF(amount);
                IO.println(String.format("Result: %.2f°C = %.2f°F", amount, result));
                break;
            case 2:
                IO.print("Enter temperature in F: ");
                amount = Double.parseDouble(IO.readln());
                result = temperatureFtoC(amount);
                IO.println(String.format("Result: %.2f°F = %.2f°C", amount, result));
                break;
        }
    }

    public int userMenuSelection(){
        IO.print("Your choice: ");
        return Integer.parseInt(IO.readln());
    }
}
