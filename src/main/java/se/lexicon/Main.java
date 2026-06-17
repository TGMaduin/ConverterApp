package se.lexicon;

public class Main {
    static void main() {
        ConverterApp app = new ConverterApp();
        while(app.mainMenu()) {
        }
        app.printSessionHistory();
    }
}
