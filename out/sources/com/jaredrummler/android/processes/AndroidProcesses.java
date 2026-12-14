package com.jaredrummler.android.processes;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import android.util.Log;
import com.jaredrummler.android.processes.models.AndroidAppProcess;
import com.jaredrummler.android.processes.models.AndroidProcess;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AndroidProcesses {
    private static final int AID_READPROC = 3009;
    public static final String TAG = "AndroidProcesses";
    private static boolean loggingEnabled;

    public static final class ProcessComparator implements Comparator<AndroidProcess> {
        @Override // java.util.Comparator
        public int compare(AndroidProcess androidProcess, AndroidProcess androidProcess2) {
            return androidProcess.name.compareToIgnoreCase(androidProcess2.name);
        }
    }

    AndroidProcesses() {
        throw new AssertionError("no instances");
    }

    public static List<ActivityManager.RunningAppProcessInfo> getRunningAppProcessInfo(Context context) {
        List<AndroidAppProcess> runningAppProcesses = getRunningAppProcesses();
        ArrayList arrayList = new ArrayList();
        for (AndroidAppProcess androidAppProcess : runningAppProcesses) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo(androidAppProcess.name, androidAppProcess.pid, null);
            runningAppProcessInfo.uid = androidAppProcess.uid;
            arrayList.add(runningAppProcessInfo);
        }
        return arrayList;
    }

    public static List<AndroidAppProcess> getRunningAppProcesses() {
        ArrayList arrayList = new ArrayList();
        for (File file : new File("/proc").listFiles()) {
            if (file.isDirectory()) {
                try {
                    int i7 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(new AndroidAppProcess(i7));
                    } catch (IOException e7) {
                        log(e7, "Error reading from /proc/%d.", Integer.valueOf(i7));
                    }
                } catch (AndroidAppProcess.NotAndroidAppProcessException | NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static List<AndroidAppProcess> getRunningForegroundApps(Context context) {
        int i7;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File("/proc").listFiles();
        PackageManager packageManager = context.getPackageManager();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                try {
                    int i8 = Integer.parseInt(file.getName());
                    try {
                        AndroidAppProcess androidAppProcess = new AndroidAppProcess(i8);
                        if (androidAppProcess.foreground && (((i7 = androidAppProcess.uid) < 1000 || i7 > 9999) && !androidAppProcess.name.contains(":") && packageManager.getLaunchIntentForPackage(androidAppProcess.getPackageName()) != null)) {
                            arrayList.add(androidAppProcess);
                        }
                    } catch (IOException e7) {
                        log(e7, "Error reading from /proc/%d.", Integer.valueOf(i8));
                    }
                } catch (AndroidAppProcess.NotAndroidAppProcessException | NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static List<AndroidProcess> getRunningProcesses() {
        ArrayList arrayList = new ArrayList();
        for (File file : new File("/proc").listFiles()) {
            if (file.isDirectory()) {
                try {
                    int i7 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(new AndroidProcess(i7));
                    } catch (IOException e7) {
                        log(e7, "Error reading from /proc/%d.", Integer.valueOf(i7));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static boolean isLoggingEnabled() {
        return loggingEnabled;
    }

    public static boolean isMyProcessInTheForeground() {
        try {
            return new AndroidAppProcess(Process.myPid()).foreground;
        } catch (Exception e7) {
            log(e7, "Error finding our own process", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static boolean isProcessInfoHidden() throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/mounts"));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                bufferedReader2.close();
                                break;
                            }
                            String[] strArrSplit = line.split("\\s+");
                            if (strArrSplit.length == 6 && strArrSplit[1].equals("/proc")) {
                                boolean z6 = strArrSplit[3].contains("hidepid=1") || strArrSplit[3].contains("hidepid=2");
                                try {
                                    bufferedReader2.close();
                                } catch (IOException unused) {
                                }
                                return z6;
                            }
                        } catch (IOException unused2) {
                            bufferedReader = bufferedReader2;
                            Log.d(TAG, "Error reading /proc/mounts. Checking if UID 'readproc' exists.");
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (Process.getUidForName("readproc") == AID_READPROC) {
                                return true;
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused4) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused5) {
        }
        if (Process.getUidForName("readproc") == AID_READPROC) {
            return true;
        }
        return false;
    }

    public static void log(String str, Object... objArr) {
        if (loggingEnabled) {
            if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            Log.d(TAG, str);
        }
    }

    public static void setLoggingEnabled(boolean z6) {
        loggingEnabled = z6;
    }

    public static void log(Throwable th, String str, Object... objArr) {
        if (loggingEnabled) {
            if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            Log.d(TAG, str, th);
        }
    }
}
