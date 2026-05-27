package com.logis.api.admin.exception;

import java.util.ArrayList;
import java.util.List;

public class LogContext {
    private static final ThreadLocal<String> uid = new ThreadLocal<>();
    private static final ThreadLocal<Long> startTime = new ThreadLocal<>();
    private static final ThreadLocal<List<ServiceLog>> services =
            ThreadLocal.withInitial(ArrayList::new);

    public static void init(String incomingUid) {
        uid.set(
                (incomingUid != null && !incomingUid.trim().isEmpty())
                        ? incomingUid.trim()
                        : UidGenerator.generate()
        );
        startTime.set(System.currentTimeMillis());
        services.set(new ArrayList<>());
    }

    public static long getStartTime() {
        if (startTime.get() == null) {
            init(null);
        }
        return startTime.get();
    }

    public static String getUid() {
        if (uid.get() == null) {
            init(null);
        }
        return uid.get();
    }
    public static List<ServiceLog> getServices() { return services.get(); }

    public static void addService(String name, String system, long time) {
        services.get().add(new ServiceLog(name, system, time));
    }
}
