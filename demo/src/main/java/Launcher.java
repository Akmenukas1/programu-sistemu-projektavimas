import javafx.application.Application;

import java.time.LocalDate;

public class Launcher {
    public static void main(String[] args) {
        System.out.println(LocalDate.now());
        Application.launch(MainApp.class, args);
    }
}
