package org.moboxlab.MoBoxFrpDaemon;

import org.moboxlab.MoBoxFrpDaemon.Task.TaskCheckStatus;
import org.moboxlab.MoBoxFrpDaemon.Task.TaskShutdown;

public class Main {
    @SuppressWarnings({"InfiniteLoopStatement", "BusyWait"})
    public static void main(String[] args) throws Exception {
        //检查启动参数
        for (String arg : args) readArgs(arg);
        //设置退出hook
        Runtime.getRuntime().addShutdownHook(new Thread(TaskShutdown::executeTask));
        //定时检查
        while (true) {
            Thread.sleep(5000L);
            TaskCheckStatus.executeTask();
        }
    }

    public static void readArgs(String arg) {
        switch (arg) {
            case "-systemType=Linux":
                BasicInfo.systemType = "Linux";
                break;
            case "-systemType=Windows":
                BasicInfo.systemType = "Windows";
                break;
            default:
                if (arg.startsWith("-pid=")) BasicInfo.pid = arg.split("=")[1];
                break;
        }
    }
}
