package se.lexicon;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ConverterApp {

    private final double CURRENCY_SEK_TO_USD_FACTOR = 10.87;
    private final double CURRENCY_SEK_TO_EUR_FACTOR = 11.32;
    private final double SPEED_KMH_TO_MPS_FACTOR = 3.6;
    private final double TEMP_C_TO_F_OFFSET = 32;
    private final double TEMP_C_TO_F_FACTOR = 9.0 / 5.0;

    private int numberOfConversions = 0;
    private ArrayList<String> sessionHistory = new ArrayList<>();

    /*  Values used to dynamically populate the text in
        menus and output depending on your choices           */
    private final String[][] menuOptions = {
            {"Temperature", "C", "F", "F", "C", "temperature"},
            {"Currency", "SEK", "USD", "SEK", "EUR", "amount"},
            {"Speed", "km/h", "m/s", "m/s", "km/h", "speed"}
    };
    private String errorMessageRange = "Enter a number in the range.";


    /*========================================================
    |                    CONVERSION METHODS                  |
    ========================================================*/

    public double convert(int category, int choice, double value){

        int id = (category - 1) * 2 + choice;
        double result = 0;

        switch (id) {
            case 1 -> result = temperatureCtoF(value);
            case 2 -> result = temperatureFtoC(value);
            case 3 -> result = currencySEKtoUSD(value);
            case 4 -> result = currencySEKtoEUR(value);
            case 5 -> result = speedKMHtoMPS(value);
            case 6 -> result = speedMPStoKMH(value);
        }

        return result;
    }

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

        IO.println(String.format("""
                ==================================
                      LEXICON CONVERTER APP
                ==================================
                1. %s Converter
                2. %s Converter
                3. %s Converter
                4. Exit
                ==================================
                """,
                menuOptions[0][0],
                menuOptions[1][0],
                menuOptions[2][0]));

        int choice = userMenuSelection(4);
        if (choice == 4){
            return false;
        }

        conversionMenu(choice);
        errorMessageRange = "Enter a number in the range.";

        return InputUtils.goAgain();
    }

    public void conversionMenu(int category){

        IO.println(String.format("""
                   ---- %s Converter ----
                Convert:
                  1. %s to %s
                  2. %s to %s
                """,
                menuOptions[category - 1][0],
                menuOptions[category - 1][1],
                menuOptions[category - 1][2],
                menuOptions[category - 1][3],
                menuOptions[category - 1][4]));

        int choice = userMenuSelection(2);

        String[] units = {  menuOptions[category - 1][(choice - 1) * 2 + 1],
                            menuOptions[category - 1][(choice - 1) * 2 + 2]};

        String prompt = (String.format("Enter %s in %s: ",
                menuOptions[category - 1][5],
                units[0]));
        double min = setMin(category, choice);
        double value = InputUtils.readValidatedDouble(prompt,
                "Enter a valid number.",
                errorMessageRange,
                min,
                Double.MAX_VALUE);
        double result = convert(category, choice, value);

        IO.println(String.format("Result: %.2f %s = %.2f %s",
                value,
                units[0],
                result,
                units[1]));

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        IO.println(String.format("Converted at: %s", now.format(formatter)));

        String history = String.format("%d.  %-15s= %-15s",
                                ++numberOfConversions,
                                String.format("%.2f %s", value, units[0]),
                                String.format("%.2f %s", result, units[1]));
        sessionHistory.add(history);
    }

    public void printSessionHistory(){
        IO.println("\n=== Conversion History ===");
        for (String s : sessionHistory){
            IO.println(s);
        }
        IO.println(String.format("""
                ==========================
                Total conversions: %d
                Goodbye!""",
                numberOfConversions));

    }

    public int userMenuSelection(int max){

        return InputUtils.readValidatedInt("Your choice: ",
                "Enter a valid number.",
                errorMessageRange,
                1,
                max);
    }

    public double setMin(int category, int choice){

        int id = (category - 1) * 2 + choice;
        double result;

        switch (id){
            case 1 -> result = -273.15;
            case 2 -> result = -459.67;
            default -> result = 0;
        }

        errorMessageRange = String.format("Invalid value. Temperature cannot be below absolute zero (%.2f °%s)",
                                    result,
                                    menuOptions[category - 1][(choice - 1) * 2 + 1]);

        return result;
    }
}
