package org.moboxlab.MoBoxFrpDaemon.Task;

public class TaskShutdown {
    public static void executeTask(){
        try {
            TaskClearFile.executeTask();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
