package org.moboxlab.MoBoxFrpDaemon.Task;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TaskExecuteCommand {
    public static String executeTask(String command){
        try {
            Process process = Runtime.getRuntime().exec(command);
            BufferedReader output = new BufferedReader(new InputStreamReader(process.getInputStream()));
            BufferedReader error = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            StringBuilder builder = new StringBuilder();
            String line;
            while ((line = output.readLine()) != null) builder.append(line);
            while ((line = error.readLine()) != null) builder.append(line);
            process.waitFor();
            process.destroy();
            output.close();
            return builder.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}
