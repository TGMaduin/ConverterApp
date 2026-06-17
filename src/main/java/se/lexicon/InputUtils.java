package se.lexicon;

public final class InputUtils {

    private InputUtils(){}

    public static int readValidatedInt(String prompt, String notNumberMsg, String outOfRangeMsg, int min, int max){

        while(true){

            IO.println(prompt);
            String input = IO.readln();

            if (input == null || input.isBlank() || !input.matches("\\d+")){
                IO.println(notNumberMsg);
                continue;
            }

            int value = Integer.parseInt(input);

            if (value < min || value > max) {
                IO.println(outOfRangeMsg);
                continue;
            }
            return value;
        }
    }

    public static double readValidatedDouble(String prompt, String notNumberMsg, String outOfRangeMsg, double min, double max){

        while(true){

            IO.println(prompt);
            String input = IO.readln();

            if (input == null || input.isBlank() || !input.matches("-?(\\d+\\.\\d+|\\d+|\\.\\d+)")){
                IO.println(notNumberMsg);
                continue;
            }

            double value = Double.parseDouble(input);

            if (value < min || value > max) {
                IO.println(outOfRangeMsg);
                continue;
            }
            return value;
        }
    }

    public static boolean goAgain(){

        while (true){

            IO.print("Continue? (yes/no) ");
            String input = IO.readln();

            if (input == null){
                IO.println("Only options are 'yes' or 'no'");
                continue;
            }

            input = input.trim().toLowerCase();

            if (input.equals("yes")) return true;
            if (input.equals("no")) return false;

            IO.println("Only options are 'yes' or 'no'");
        }
    }
}