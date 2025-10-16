package hwdp;
import java.util.ArrayList;

import static hwdp.ExpensiveComputeToy.performExpensiveLogSetup;

public class LibraryLogger {
    // TODO?
    private static LibraryLogger instance = null;
    
    private ArrayList<String> logLines;


    private LibraryLogger() {
        logLines = new ArrayList<>();
        performExpensiveLogSetup();
    }

    public void writeLine(String line) {
        // TODO?
        System.out.println("LibraryLogger: " + line);
        logLines.add(line); // store literal line in the log
    }

    public String[] getWrittenLines() {
        // TODO?
        return logLines.toArray(new String[0]); // convert  ArrayList to an array
    }

    public void clearWriteLog() {
        // TODO?
        logLines.clear(); 
    }
    
    public static LibraryLogger getInstance() {
        // TODO?
        if (instance == null) {
            instance = new LibraryLogger(); // create instance if not already created
        }
        return instance;
    }
    
}
