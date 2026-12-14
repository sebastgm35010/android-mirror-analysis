package e6;

import android.net.TrafficStats;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Method f47428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f47429b;

    static {
        try {
            f47428a = TrafficStats.class.getMethod("setThreadStatsUid", Integer.TYPE);
            f47429b = TrafficStats.class.getMethod("clearThreadStatsUid", new Class[0]);
        } catch (NoSuchMethodException | SecurityException e7) {
            throw new RuntimeException("Unable to get TrafficStats methods", e7);
        }
    }

    public static void a() {
        try {
            f47429b.invoke(null, new Object[0]);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e8);
        }
    }

    public static void b(int i7) {
        try {
            f47428a.invoke(null, Integer.valueOf(i7));
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e8);
        }
    }
}
