package org.moboxlab.MoBoxFrpDaemon.Task;

import java.io.File;

public class TaskClearFile {
    @SuppressWarnings({"ResultOfMethodCallIgnored", "CallToPrintStackTrace"})
    public static void executeTask(){
        try {
            File file = new File("./MoBoxFrp/frp");
            if (!file.exists()) return;
            File[] list = file.listFiles();
            if (list != null) {
                for (File rubbish : list) {
                    if (!rubbish.getName().endsWith(".toml")) {
                        TaskKillProcess.executeTask(rubbish.getName());
                    }
                    rubbish.delete();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
