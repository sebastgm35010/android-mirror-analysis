package com.google.android.libraries.navigation.internal.hp;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import androidx.tracing.Trace;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26051a;

    public q(Context context) {
        this.f26051a = context;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0090 A[Catch: all -> 0x001a, TryCatch #3 {all -> 0x001a, blocks: (B:3:0x0006, B:6:0x000c, B:8:0x0012, B:11:0x001d, B:19:0x004f, B:22:0x0055, B:26:0x0072, B:39:0x008b, B:36:0x0083, B:37:0x0086, B:38:0x0087, B:42:0x0090, B:44:0x009e, B:45:0x00a6, B:47:0x00ac, B:49:0x00b6, B:51:0x00bb, B:23:0x0059, B:25:0x006f, B:35:0x0082, B:34:0x007f), top: B:66:0x0006, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x009e A[Catch: all -> 0x001a, TryCatch #3 {all -> 0x001a, blocks: (B:3:0x0006, B:6:0x000c, B:8:0x0012, B:11:0x001d, B:19:0x004f, B:22:0x0055, B:26:0x0072, B:39:0x008b, B:36:0x0083, B:37:0x0086, B:38:0x0087, B:42:0x0090, B:44:0x009e, B:45:0x00a6, B:47:0x00ac, B:49:0x00b6, B:51:0x00bb, B:23:0x0059, B:25:0x006f, B:35:0x0082, B:34:0x007f), top: B:66:0x0006, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac A[Catch: all -> 0x001a, TryCatch #3 {all -> 0x001a, blocks: (B:3:0x0006, B:6:0x000c, B:8:0x0012, B:11:0x001d, B:19:0x004f, B:22:0x0055, B:26:0x0072, B:39:0x008b, B:36:0x0083, B:37:0x0086, B:38:0x0087, B:42:0x0090, B:44:0x009e, B:45:0x00a6, B:47:0x00ac, B:49:0x00b6, B:51:0x00bb, B:23:0x0059, B:25:0x006f, B:35:0x0082, B:34:0x007f), top: B:66:0x0006, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba A[EDGE_INSN: B:50:0x00ba->B:51:0x00bb BREAK  A[LOOP:0: B:45:0x00a6->B:76:?]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:0: B:45:0x00a6->B:76:?, LOOP_END, SYNTHETIC] */
    public static String a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid;
        Iterator<ActivityManager.RunningAppProcessInfo> it;
        ActivityManager.RunningAppProcessInfo next;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ProcessInfoFetcher.getCurrentProcessName");
        try {
            String processName = com.google.android.libraries.navigation.internal.wv.a.f39119a;
            if (processName == null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    processName = Application.getProcessName();
                    com.google.android.libraries.navigation.internal.wv.a.f39119a = processName;
                } else if ("robolectric".equals(Build.FINGERPRINT)) {
                    runningAppProcesses = ((ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses();
                    if (runningAppProcesses != null) {
                        processName = null;
                        break;
                    }
                    iMyPid = Process.myPid();
                    it = runningAppProcesses.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            processName = null;
                            break;
                        }
                        next = it.next();
                        if (next.pid == iMyPid) {
                            processName = next.processName;
                            break;
                        }
                    }
                    com.google.android.libraries.navigation.internal.wv.a.f39119a = processName;
                } else {
                    try {
                        Method declaredMethod = Class.forName("android.app.ActivityThread", false, com.google.android.libraries.navigation.internal.wv.a.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
                        declaredMethod.setAccessible(true);
                        Object objInvoke = declaredMethod.invoke(null, new Object[0]);
                        processName = objInvoke instanceof String ? (String) objInvoke : null;
                    } catch (Throwable unused) {
                    }
                    com.google.android.libraries.navigation.internal.wv.a.f39119a = processName;
                    if (processName == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/cmdline"), 50);
                            try {
                                String strTrim = bufferedReader.readLine().trim();
                                bufferedReader.close();
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                processName = strTrim;
                            } catch (Throwable th) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Exception unused2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            processName = null;
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                        com.google.android.libraries.navigation.internal.wv.a.f39119a = processName;
                        if (processName == null) {
                            runningAppProcesses = ((ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses();
                            if (runningAppProcesses != null) {
                                processName = null;
                                break;
                            }
                            iMyPid = Process.myPid();
                            it = runningAppProcesses.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    processName = null;
                                    break;
                                }
                                next = it.next();
                                if (next.pid == iMyPid) {
                                    processName = next.processName;
                                    break;
                                }
                            }
                            com.google.android.libraries.navigation.internal.wv.a.f39119a = processName;
                        }
                    }
                }
            }
            if (processName == null) {
                processName = "<?>";
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return processName;
        } catch (Throwable th4) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    public static boolean c(Context context, ActivityManager activityManager) throws p {
        if (activityManager == null) {
            throw new p("ActivityManager is not available.");
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            String strA = a(context);
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(strA)) {
                    int i7 = runningAppProcessInfo.importance;
                    return i7 == 100 || i7 == 200;
                }
            }
        }
        throw new p("Process not found in running list");
    }

    public final boolean b() throws p {
        return c(this.f26051a, (ActivityManager) this.f26051a.getSystemService(EasyDriveProp.ACTIVITY));
    }

    public final boolean d() {
        Context context = this.f26051a;
        return a(context).equals(context.getPackageName());
    }
}
