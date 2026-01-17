package org.moboxlab.MoBoxFrpDaemon.Task;

import org.moboxlab.MoBoxFrpDaemon.BasicInfo;

public class TaskCheckStatus {
    public static void executeTask(){
        try {
            switch (BasicInfo.systemType) {
                case "Windows":
                    if (!checkWindows()) System.exit(0);
                    break;
                case "Linux":
                    if (!checkLinux()) System.exit(0);
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean checkWindows() {
        try {
            String command = "tasklist /FI \"PID eq "+ BasicInfo.pid +"\"";
            String result = TaskExecuteCommand.executeTask(command);
            if (!result.contains(BasicInfo.pid)) return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    public static boolean checkLinux() {
        try {
            String command = "kill -0 "+ BasicInfo.pid;
            Process process = Runtime.getRuntime().exec(command);
            int exitCode = process.waitFor();
            if (exitCode != 0) return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }
}
