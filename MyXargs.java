// echo file1.txt file2.txt | java MyXargs -I {} echo cp {} /backup/
// cp file1.txt file2.txt /backup/
// echo file1.txt file2.txt | xargs -I {} echo cp {} /backup/       
// cp file1.txt file2.txt /backup/

// echo file1.txt file2.txt | java MyXargs -t echo cp               
// + echo cp file1.txt file2.txt
// cp file1.txt file2.txt
// echo file1.txt file2.txt | xargs -t echo cp
// echo cp file1.txt file2.txt
// cp file1.txt file2.txt

// echo file1.txt file2.txt file3.txt | java MyXargs -n 2 echo "hi"        
// hi file1.txt file2.txt
// hi file3.txt
// echo file1.txt file2.txt file3.txt | xargs -n 2 echo "hi"
// hi file1.txt file2.txt
// hi file3.txt

//cat file1.txt | java MyXargs -r echo "this should not run" : NO OUTPUT
//cat file1.txt | xargs -r echo "this should not run" : NO OUTPUT

import java.io.*;
import java.util.*;

class XargsOptions {
    int maxArgs;
    String replace = null;
    boolean usesI = false;
    boolean trace = false;
    boolean noRunIfEmpty = false;
    int commandStart = -1;
}

public class MyXargs {
    private static final int MAX_ARGS = 100;

    public static void main(String[] args) throws IOException, InterruptedException {
        XargsOptions options = parseOptions(args, MAX_ARGS);
        if (options.commandStart == -1) {
            System.err.println("Usage: java MyXargs.java [-n num] [-I replace] [-t] [-r] command");
            return;
        }

        List<String> command = getCommand(args, options.commandStart);
        List<String> inputArgs = readInputArgs();
        executeCommands(command, inputArgs, options);
    }

    private static XargsOptions parseOptions(String[] args, int maxArgsDefault) {
        XargsOptions options = new XargsOptions();
        options.maxArgs = maxArgsDefault;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-n":
                    options.maxArgs = (i + 1 < args.length) ? Integer.parseInt(args[++i]) : maxArgsDefault;
                    break;
                case "-I":
                    options.replace = (i + 1 < args.length) ? args[++i] : null;
                    options.usesI = options.replace != null;
                    break;
                case "-t":
                    options.trace = true;
                    break;
                case "-r":
                    options.noRunIfEmpty = true;
                    break;
                default:
                    options.commandStart = i;
                    return options;  
            }
        }
        return options;
    }

    private static List<String> getCommand(String[] args, int commandStart) {
        List<String> command = new ArrayList<>();
        for (int i = commandStart; i < args.length; i++) {
            command.add(args[i]);
        }
        return command;
    }

    private static List<String> readInputArgs() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        List<String> inputArgs = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            inputArgs.addAll(Arrays.asList(cleanInput(line).split(" ")));
        }
        return inputArgs;
    }

    private static String cleanInput(String line) {
        return line.replaceAll("[;&|><*?()$]", "");  
    }

    private static void executeCommands(List<String> command, List<String> inputArgs, XargsOptions options) throws IOException, InterruptedException {
        if (inputArgs.isEmpty() && options.noRunIfEmpty) {
            return;
        }

        int totalArgs = inputArgs.size();
        int iterations = options.usesI ? (totalArgs + options.maxArgs - 1) / options.maxArgs : (totalArgs + options.maxArgs - 1) / options.maxArgs;

        for (int argi = 0; argi < iterations; argi++) {
            List<String> execList = buildExecutionList(command, inputArgs, options, argi);
 
            if (options.trace) {
                executeTrace(execList);
            }

            runCommandLine(execList);
        }
    }

    private static List<String> buildExecutionList(List<String> command, List<String> inputArgs, XargsOptions options, int argi) {
        List<String> execList = new ArrayList<>(command);
       
        if (options.usesI) {
            String combinedArgs = String.join(" ", inputArgs);
            for (int j = 0; j < execList.size(); j++) {
                if (execList.get(j).equals(options.replace)) {
                    execList.set(j, combinedArgs); 
                }
            }
        } else {
            for (int j = 0; j < options.maxArgs && (argi * options.maxArgs + j) < inputArgs.size(); j++) {
                execList.add(inputArgs.get(argi * options.maxArgs + j));
            }
        }
        return execList;
    }

    private static void executeTrace(List<String> execList) {
        System.out.print("+");
        for (String arg : execList) {
            System.out.print(" " + arg);
        }
        System.out.println();
    }

    private static void runCommandLine(List<String> execList) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(execList);
        pb.inheritIO();
        Process process = pb.start();
        process.waitFor();
    }
}
