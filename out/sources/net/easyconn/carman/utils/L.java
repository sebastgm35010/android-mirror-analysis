package net.easyconn.carman.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.liulishuo.filedownloader.database.SqliteDatabaseImpl;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes8.dex */
public class L {
    private static final int MAX_FILE_LENGTH = 20971520;
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.US);
    private static boolean enableOutCallBackViaFile = true;
    private static int logLevel = 6;
    private static LogEntry mCarLogEntry = null;
    private static LogEntry mLogEntry = null;
    private static LogOutPutCallback mLogOutPutCallback = null;
    private static int mLogOutPutLevel = 6;
    private static LogEntry mPanicLogEntry;
    private static LogEntry mProcessLogEntry;
    private static boolean sEnableLogcat;

    private static class LogEntry {
        private final boolean isCarLog;
        private final boolean isProcessLog;
        private final Context mAppContext;
        private final boolean mIsPanicLog;
        private File mLogFile;
        private OutputStreamWriter mOutputStreamWriter;
        private long mWritedBytes;
        private boolean sLogFileNotFound;

        public LogEntry(Context context, boolean z6) {
            this(context, z6, false);
        }

        static /* synthetic */ long access$214(LogEntry logEntry, long j7) {
            long j8 = logEntry.mWritedBytes + j7;
            logEntry.mWritedBytes = j8;
            return j8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public OutputStreamWriter getLogFile() {
            String strReplace;
            File file = this.mLogFile;
            if (file != null && !file.exists()) {
                destroy();
            }
            OutputStreamWriter outputStreamWriter = this.mOutputStreamWriter;
            if (outputStreamWriter != null) {
                return outputStreamWriter;
            }
            if (this.sLogFileNotFound) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                strReplace = Application.getProcessName();
            } else {
                int iMyPid = Process.myPid();
                String str = "";
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) this.mAppContext.getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        str = runningAppProcessInfo.processName;
                    }
                }
                strReplace = str;
            }
            if (strReplace != null && strReplace.length() > 0) {
                strReplace = strReplace.replace(this.mAppContext.getPackageName(), "").replace(":", "");
            }
            if ("ble".equalsIgnoreCase(strReplace) || "channel".equalsIgnoreCase(strReplace) || SqliteDatabaseImpl.TABLE_NAME.equalsIgnoreCase(strReplace) || "server".equalsIgnoreCase(strReplace) || strReplace.startsWith("vms") || strReplace.startsWith("native")) {
                this.sLogFileNotFound = true;
                return null;
            }
            String str2 = new SimpleDateFormat("yyyy_MM_dd", Locale.ENGLISH).format(new Date());
            String str3 = L.getLogDir().getAbsolutePath() + "/";
            if (strReplace.length() > 0) {
                str3 = str3 + strReplace + "/";
            }
            if (this.mIsPanicLog) {
                str3 = str3 + "panic/";
            } else if (this.isProcessLog) {
                str3 = str3 + "app/";
            } else if (this.isCarLog) {
                str3 = str3 + "car/";
            }
            if (this.isCarLog) {
                this.mLogFile = new File(str3, "car_" + str2 + ".log");
            } else {
                this.mLogFile = new File(str3, "log_" + str2 + ".log");
            }
            if (!this.mLogFile.getParentFile().exists() && !this.mLogFile.getParentFile().mkdirs()) {
                if (L.mLogOutPutCallback == null) {
                    Log.e("LOG", "mkdirs fail! " + this.mLogFile.getParentFile());
                } else if (6 >= L.mLogOutPutLevel) {
                    L.mLogOutPutCallback.println(6, "LOG", "mkdirs fail! " + this.mLogFile.getParentFile());
                }
            }
            try {
                this.mOutputStreamWriter = new OutputStreamWriter(new FileOutputStream(this.mLogFile, true));
                this.mWritedBytes = this.mLogFile.length();
                return this.mOutputStreamWriter;
            } catch (FileNotFoundException e7) {
                e7.printStackTrace();
                this.sLogFileNotFound = true;
                return null;
            }
        }

        public void destroy() {
            OutputStreamWriter outputStreamWriter = this.mOutputStreamWriter;
            if (outputStreamWriter != null) {
                try {
                    outputStreamWriter.close();
                    this.mOutputStreamWriter = null;
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
        }

        public LogEntry(Context context, boolean z6, boolean z7) {
            this.sLogFileNotFound = false;
            this.mAppContext = context;
            this.mIsPanicLog = z6;
            this.isProcessLog = z7;
            this.isCarLog = false;
        }

        public LogEntry(Context context, boolean z6, boolean z7, boolean z8) {
            this.sLogFileNotFound = false;
            this.mAppContext = context;
            this.mIsPanicLog = z6;
            this.isProcessLog = z7;
            this.isCarLog = z8;
        }
    }

    private static synchronized void append2File(String str, String str2, Thread thread, Throwable th, String str3, boolean z6) {
        append2File(mLogEntry, str, str2, thread, th, str3, z6);
    }

    private static synchronized void append2PanicFile(String str, String str2, Thread thread, Throwable th, String str3, boolean z6) {
        append2File(mLogEntry, str, str2, thread, th, str3, z6);
        append2File(mPanicLogEntry, str, str2, thread, th, str3, z6);
        append2File(mProcessLogEntry, str, str2, thread, th, str3, z6);
    }

    public static void c(String str, String str2) {
        c(str, null, str2, true);
    }

    public static void car(String str, String str2) {
        append2File(mCarLogEntry, str, getStringLevel(3), null, null, str2, true);
    }

    public static void cd(String str, String str2) {
        c(str, null, str2, 3 >= logLevel);
    }

    public static void d(String str, String str2) {
        log(3, str, str2);
    }

    public static void d_tolong(String str, String str2) {
        tolong(3, str, str2);
    }

    public static void deleteOldFiles() {
        File[] fileArrListFiles;
        File logDir = getLogDir();
        deleteOldLogFiles(logDir, "log_", 3);
        if (!logDir.isDirectory() || (fileArrListFiles = logDir.listFiles(new d0())) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file != null && !file.getName().contains("app")) {
                deleteOldLogFiles(file, "log_", 3);
                deleteOldLogFiles(file, "car_", 7);
            }
        }
    }

    private static void deleteOldLogFiles(@NonNull File file, @NonNull final String str, int i7) {
        String[] list = file.list(new FilenameFilter() { // from class: net.easyconn.carman.utils.c0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return L.lambda$deleteOldLogFiles$0(str, file2, str2);
            }
        });
        if (list == null || list.length <= 0) {
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.ENGLISH);
        Date date = new Date();
        for (String str2 : list) {
            try {
                if (getDifferenceDays(simpleDateFormat.parse(str2.substring(str.length(), str.length() + 10)), date) > i7) {
                    new File(file, str2).delete();
                }
            } catch (ParseException unused) {
            }
        }
    }

    public static void deleteOldSimpleFiles() {
        File[] fileArrListFiles;
        File logDir = getLogDir();
        deleteOldLogFiles(logDir, "log_", 7);
        if (!logDir.isDirectory() || (fileArrListFiles = logDir.listFiles(new d0())) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            deleteOldLogFiles(file, "log_", 7);
        }
    }

    public static void deletePanicLog() {
        File file = new File(getLogDir(), "panic");
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file, "panic.log");
        if (file2.exists()) {
            file2.delete();
        }
        LogEntry logEntry = mPanicLogEntry;
        if (logEntry != null) {
            logEntry.destroy();
        }
    }

    public static void destroy() {
        LogEntry logEntry = mLogEntry;
        if (logEntry != null) {
            logEntry.destroy();
        }
        LogEntry logEntry2 = mPanicLogEntry;
        if (logEntry2 != null) {
            logEntry2.destroy();
        }
        LogEntry logEntry3 = mCarLogEntry;
        if (logEntry3 != null) {
            logEntry3.destroy();
        }
    }

    public static void e(String str, String str2) {
        e(str, Thread.currentThread(), null, str2, false);
    }

    public static void e_tolong(String str, String str2) {
        tolong(6, str, str2);
    }

    public static void enableLogcat(boolean z6) {
        sEnableLogcat = z6;
    }

    private static long getDifferenceDays(@NonNull Date date, @NonNull Date date2) {
        return TimeUnit.DAYS.convert(date2.getTime() - date.getTime(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static File getLogDir() {
        return FileStorageManager.getLogDir();
    }

    public static int getLogLevel() {
        return logLevel;
    }

    public static String getSimpleLogFile(Date date) {
        if (date == null || !new File(getLogDir(), "app").exists()) {
            return null;
        }
        String str = new SimpleDateFormat("yyyy_MM_dd", Locale.ENGLISH).format(date);
        return ((getLogDir().getAbsolutePath() + "/") + "app/") + "log_" + str + ".log";
    }

    private static String getStringLevel(int i7) {
        if (i7 == Integer.MAX_VALUE) {
            return "P";
        }
        switch (i7) {
            case 2:
                return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
            case 3:
                return "D";
            case 4:
                return "I";
            case 5:
                return ExifInterface.LONGITUDE_WEST;
            case 6:
                return ExifInterface.LONGITUDE_EAST;
            case 7:
                return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
            default:
                return Integer.toString(i7);
        }
    }

    public static void i(String str, String str2) {
        log(4, str, str2);
    }

    public static void init(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        if (mLogEntry == null) {
            mLogEntry = new LogEntry(applicationContext, false);
        }
        if (mPanicLogEntry == null) {
            mPanicLogEntry = new LogEntry(applicationContext, true);
        }
        if (mProcessLogEntry == null) {
            mProcessLogEntry = new LogEntry(applicationContext, false, true);
        }
        if (mCarLogEntry == null) {
            mCarLogEntry = new LogEntry(applicationContext, false, false, true);
        }
    }

    public static boolean isDebug() {
        return logLevel == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deleteOldLogFiles$0(String str, File file, String str2) {
        String lowerCase = str2.toLowerCase();
        return lowerCase.startsWith(str) && lowerCase.matches(".*\\.log(\\.\\d+)?$");
    }

    public static void log(int i7, String str, String str2) {
        if ((!sEnableLogcat && i7 < logLevel) || str2 == null || str2.isEmpty()) {
            return;
        }
        LogOutPutCallback logOutPutCallback = mLogOutPutCallback;
        if (logOutPutCallback != null && i7 >= mLogOutPutLevel) {
            logOutPutCallback.println(i7, str, str2);
        }
        if (mLogOutPutCallback == null || enableOutCallBackViaFile) {
            Log.println(i7, str, str2);
            if (i7 >= logLevel) {
                append2File(str, getStringLevel(i7), Thread.currentThread(), null, str2, false);
            }
        }
    }

    public static void p(String str, String str2) {
        w(str, str2);
    }

    public static void panic(String str, Throwable th, String str2) {
        if (th == null && (str2 == null || str2.length() == 0)) {
            return;
        }
        LogOutPutCallback logOutPutCallback = mLogOutPutCallback;
        if (logOutPutCallback != null && 6 >= mLogOutPutLevel) {
            logOutPutCallback.println(6, str, str2 + '\n' + Log.getStackTraceString(th));
        }
        if (mLogOutPutCallback == null || enableOutCallBackViaFile) {
            if (str2 != null && str2.length() > 0) {
                Log.e(str, str2);
            }
            if (th != null) {
                th.printStackTrace();
            }
            append2PanicFile(str, getStringLevel(Integer.MAX_VALUE), Thread.currentThread(), th, str2, th != null);
        }
    }

    public static void ps(String str, String str2) {
        w(str, str2);
        StackTraceElement[] stackTrace = new Error().getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (int i7 = 1; i7 < stackTrace.length; i7++) {
            sb.append(stackTrace[i7].toString());
            sb.append("\n");
        }
        c(str, null, str2, false);
        w(str, sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0059 -> B:11:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.String readPanicLog() {
        /*
            java.io.File r0 = new java.io.File
            java.io.File r1 = getLogDir()
            java.lang.String r2 = "panic"
            r0.<init>(r1, r2)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L14
            r0.mkdir()
        L14:
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "panic.log"
            r1.<init>(r0, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r2 = 1048576(0x100000, float:1.469368E-39)
            r0.<init>(r2)
            boolean r2 = r1.exists()
            if (r2 == 0) goto L94
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.io.IOException -> L85 java.io.FileNotFoundException -> L87
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.io.IOException -> L85 java.io.FileNotFoundException -> L87
            r3.<init>(r1)     // Catch: java.io.IOException -> L85 java.io.FileNotFoundException -> L87
            r2.<init>(r3)     // Catch: java.io.IOException -> L85 java.io.FileNotFoundException -> L87
            long r3 = r1.length()     // Catch: java.lang.Throwable -> L4c
            int r5 = r0.capacity()     // Catch: java.lang.Throwable -> L4c
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L4c
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 0
            if (r3 <= 0) goto L4e
            long r6 = r1.length()     // Catch: java.lang.Throwable -> L4c
            int r1 = r0.capacity()     // Catch: java.lang.Throwable -> L4c
        L49:
            long r8 = (long) r1     // Catch: java.lang.Throwable -> L4c
            long r6 = r6 - r8
            goto L4f
        L4c:
            r1 = move-exception
            goto L89
        L4e:
            r6 = r4
        L4f:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L81
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 <= 0) goto L60
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L4c
            int r1 = r1 + 1
            goto L49
        L60:
            int r3 = r0.length()     // Catch: java.lang.Throwable -> L4c
            int r8 = r1.length()     // Catch: java.lang.Throwable -> L4c
            int r3 = r3 + r8
            int r8 = r0.capacity()     // Catch: java.lang.Throwable -> L4c
            if (r3 <= r8) goto L70
            goto L81
        L70:
            r0.append(r1)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = "\n"
            r0.append(r1)     // Catch: java.lang.Throwable -> L4c
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L4c
            r3 = 5227520(0x4fc400, float:7.325316E-39)
            if (r1 <= r3) goto L4f
        L81:
            r2.close()     // Catch: java.io.IOException -> L85 java.io.FileNotFoundException -> L87
            goto L94
        L85:
            r1 = move-exception
            goto L8d
        L87:
            r1 = move-exception
            goto L91
        L89:
            r2.close()     // Catch: java.io.IOException -> L85 java.io.FileNotFoundException -> L87
            throw r1     // Catch: java.io.IOException -> L85 java.io.FileNotFoundException -> L87
        L8d:
            r1.printStackTrace()
            goto L94
        L91:
            r1.printStackTrace()
        L94:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.easyconn.carman.utils.L.readPanicLog():java.lang.String");
    }

    public static void setEnableOutCallBackViaFile(boolean z6) {
        enableOutCallBackViaFile = z6;
    }

    public static void setLogLevel(int i7) {
        logLevel = i7;
    }

    public static void setLogOutPutCallback(int i7, LogOutPutCallback logOutPutCallback) {
        mLogOutPutLevel = i7;
        mLogOutPutCallback = logOutPutCallback;
        d("L", "setLogOutPutCallback: level=" + i7 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + logOutPutCallback);
    }

    public static void tolong(int i7, String str, String str2) {
        int length = 2001 - str.length();
        while (str2.length() > length) {
            if (i7 == 6) {
                e(str, Thread.currentThread(), null, str2.substring(0, length), false);
            }
            if (i7 == 3) {
                log(3, str, str2.substring(0, length));
            }
            str2 = str2.substring(length);
        }
        if (i7 == 6) {
            e(str, Thread.currentThread(), null, str2, false);
        }
        if (i7 == 3) {
            log(3, str, str2);
        }
    }

    public static void v(String str, String str2) {
        log(2, str, str2);
    }

    public static void w(String str, String str2) {
        log(5, str, str2);
    }

    private static void c(String str, Throwable th, String str2, boolean z6) {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        String stringLevel = getStringLevel(Integer.MAX_VALUE);
        Thread threadCurrentThread = Thread.currentThread();
        LogOutPutCallback logOutPutCallback = mLogOutPutCallback;
        if (logOutPutCallback instanceof PanicLogOutputCallBack) {
            ((PanicLogOutputCallBack) logOutPutCallback).simpleLog(str, str2);
        }
        append2File(mProcessLogEntry, str, stringLevel, threadCurrentThread, th, str2, true);
        if (z6) {
            Log.e(str, str2);
            append2File(mLogEntry, str, stringLevel, threadCurrentThread, th, str2, th != null);
        }
    }

    public static void e(String str, String str2, boolean z6) {
        e(str, Thread.currentThread(), null, str2, z6);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019b A[EDGE_INSN: B:100:0x019b->B:75:0x019b BREAK  A[LOOP:1: B:89:0x017c->B:79:0x01a5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x0016 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0018 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:42:0x0095 A[Catch: all -> 0x0013, IOException -> 0x0059, TryCatch #0 {IOException -> 0x0059, blocks: (B:32:0x0049, B:34:0x004f, B:36:0x0055, B:40:0x008b, B:39:0x005c, B:42:0x0095, B:44:0x00e0, B:45:0x00e3, B:49:0x00ee, B:51:0x00f4, B:53:0x00fd, B:55:0x0103, B:70:0x016c, B:71:0x0170, B:80:0x01a8), top: B:88:0x0049, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0 A[Catch: all -> 0x0013, IOException -> 0x0059, TryCatch #0 {IOException -> 0x0059, blocks: (B:32:0x0049, B:34:0x004f, B:36:0x0055, B:40:0x008b, B:39:0x005c, B:42:0x0095, B:44:0x00e0, B:45:0x00e3, B:49:0x00ee, B:51:0x00f4, B:53:0x00fd, B:55:0x0103, B:70:0x016c, B:71:0x0170, B:80:0x01a8), top: B:88:0x0049, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103 A[Catch: all -> 0x0013, IOException -> 0x0059, TRY_LEAVE, TryCatch #0 {IOException -> 0x0059, blocks: (B:32:0x0049, B:34:0x004f, B:36:0x0055, B:40:0x008b, B:39:0x005c, B:42:0x0095, B:44:0x00e0, B:45:0x00e3, B:49:0x00ee, B:51:0x00f4, B:53:0x00fd, B:55:0x0103, B:70:0x016c, B:71:0x0170, B:80:0x01a8), top: B:88:0x0049, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x012a A[Catch: all -> 0x012e, TryCatch #3 {all -> 0x012e, blocks: (B:56:0x010e, B:58:0x012a, B:61:0x0130, B:62:0x0143, B:66:0x014f, B:67:0x0157, B:68:0x0168), top: B:92:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0149  */
    /* JADX WARN: Code duplicated, block: B:71:0x0170 A[Catch: all -> 0x0013, IOException -> 0x0059, TRY_LEAVE, TryCatch #0 {IOException -> 0x0059, blocks: (B:32:0x0049, B:34:0x004f, B:36:0x0055, B:40:0x008b, B:39:0x005c, B:42:0x0095, B:44:0x00e0, B:45:0x00e3, B:49:0x00ee, B:51:0x00f4, B:53:0x00fd, B:55:0x0103, B:70:0x016c, B:71:0x0170, B:80:0x01a8), top: B:88:0x0049, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01a5 A[LOOP:1: B:89:0x017c->B:79:0x01a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0168 A[EDGE_INSN: B:95:0x0168->B:68:0x0168 BREAK  A[LOOP:0: B:62:0x0143->B:97:0x0143], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x014f A[SYNTHETIC] */
    private static synchronized boolean append2File(LogEntry logEntry, String str, String str2, Thread thread, Throwable th, String str3, boolean z6) {
        int i7;
        String absolutePath;
        int i8;
        File file;
        File file2;
        BufferedReader bufferedReader;
        long length;
        String line;
        String str4 = str3;
        synchronized (L.class) {
            if (str4 != null) {
                try {
                    if (str3.length() == 0) {
                        if (th == null) {
                            return false;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else if (th == null) {
                return false;
            }
            if (logEntry == null) {
                return false;
            }
            OutputStreamWriter logFile = logEntry.getLogFile();
            if (logFile == null) {
                return false;
            }
            Thread threadCurrentThread = thread == null ? Thread.currentThread() : thread;
            long id = threadCurrentThread.getId();
            if (id == 1 || id == 2) {
                id = Process.myPid();
            }
            if (str4 == null) {
                if (th != null) {
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    String str5 = String.format(Locale.ENGLISH, "[%s]:%6d %s/%s(%s)  %s\n", TIME_FORMAT.format(new Date()), Long.valueOf(id), str2, str, threadCurrentThread.getName(), stringWriter.toString());
                    logFile.write(str5);
                    LogEntry.access$214(logEntry, str5.length());
                }
                if (z6) {
                    logFile.flush();
                }
                if (logEntry.isProcessLog) {
                    i7 = 10485760;
                } else {
                    i7 = MAX_FILE_LENGTH;
                }
                if (logEntry.mLogFile != null) {
                    if (logEntry.mIsPanicLog) {
                        logEntry.destroy();
                        file2 = new File(logEntry.mLogFile.getAbsolutePath() + ".tmp");
                        if (file2.exists()) {
                            file2.delete();
                        }
                        logEntry.mLogFile.renameTo(file2);
                        bufferedReader = new BufferedReader(new FileReader(file2));
                        length = i7 / 2;
                        while (true) {
                            line = bufferedReader.readLine();
                            if (line != null) {
                                break;
                                break;
                            }
                            if (length > 0) {
                                logEntry.getLogFile().write(line);
                                logEntry.getLogFile().write("\n");
                            } else {
                                length -= (long) (line.length() + 1);
                            }
                        }
                        file2.delete();
                    } else {
                        logEntry.destroy();
                        absolutePath = logEntry.mLogFile.getAbsolutePath();
                        i8 = 1;
                        while (true) {
                            file = new File(absolutePath + FileUtils.FILE_EXTENSION_SEPARATOR + i8);
                            if (!file.exists()) {
                                break;
                                break;
                            }
                            i8++;
                        }
                        logEntry.mLogFile.renameTo(file);
                    }
                    return true;
                }
            } else {
                try {
                    if (str3.length() > 0) {
                        if (logEntry.isCarLog) {
                            logFile.write(str4);
                        } else {
                            str4 = String.format(Locale.ENGLISH, "[%s]:%6d %s/%s(%s)  %s\n", TIME_FORMAT.format(new Date()), Long.valueOf(id), str2, str, threadCurrentThread.getName(), str4);
                            logFile.write(str4);
                        }
                        LogEntry.access$214(logEntry, str4.length());
                    }
                    if (th != null) {
                        StringWriter stringWriter2 = new StringWriter();
                        th.printStackTrace(new PrintWriter(stringWriter2));
                        String str6 = String.format(Locale.ENGLISH, "[%s]:%6d %s/%s(%s)  %s\n", TIME_FORMAT.format(new Date()), Long.valueOf(id), str2, str, threadCurrentThread.getName(), stringWriter2.toString());
                        logFile.write(str6);
                        LogEntry.access$214(logEntry, str6.length());
                    }
                    if (z6) {
                        logFile.flush();
                    }
                    if (logEntry.isProcessLog) {
                        i7 = 10485760;
                    } else {
                        i7 = MAX_FILE_LENGTH;
                    }
                    if (logEntry.mLogFile != null && logEntry.mWritedBytes > i7) {
                        if (logEntry.mIsPanicLog) {
                            logEntry.destroy();
                            try {
                                file2 = new File(logEntry.mLogFile.getAbsolutePath() + ".tmp");
                                if (file2.exists()) {
                                    file2.delete();
                                }
                                logEntry.mLogFile.renameTo(file2);
                                bufferedReader = new BufferedReader(new FileReader(file2));
                                length = i7 / 2;
                                while (true) {
                                    line = bufferedReader.readLine();
                                    if (line != null) {
                                        break;
                                    }
                                    if (length > 0) {
                                        logEntry.getLogFile().write(line);
                                        logEntry.getLogFile().write("\n");
                                    } else {
                                        length -= (long) (line.length() + 1);
                                    }
                                }
                                file2.delete();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        } else {
                            logEntry.destroy();
                            absolutePath = logEntry.mLogFile.getAbsolutePath();
                            i8 = 1;
                            while (true) {
                                try {
                                    file = new File(absolutePath + FileUtils.FILE_EXTENSION_SEPARATOR + i8);
                                    if (!file.exists()) {
                                        break;
                                    }
                                    i8++;
                                } catch (Throwable th4) {
                                    th4.printStackTrace();
                                }
                            }
                            logEntry.mLogFile.renameTo(file);
                        }
                        return true;
                    }
                } catch (IOException e7) {
                    e7.printStackTrace();
                    logEntry.destroy();
                }
            }
            return false;
        }
    }

    public static void e(String str, Throwable th) {
        e(str, Thread.currentThread(), th, null, false);
    }

    public static void e(String str, Throwable th, String str2) {
        e(str, Thread.currentThread(), th, str2, false);
    }

    public static void e(String str, Thread thread, Throwable th) {
        e(str, thread, th, null, false);
    }

    private static void e(String str, Thread thread, Throwable th, String str2, boolean z6) {
        if (th == null && (str2 == null || str2.length() == 0)) {
            return;
        }
        LogOutPutCallback logOutPutCallback = mLogOutPutCallback;
        if (logOutPutCallback != null && 6 >= mLogOutPutLevel) {
            logOutPutCallback.println(6, str, str2 + '\n' + Log.getStackTraceString(th));
        }
        if (mLogOutPutCallback == null || enableOutCallBackViaFile) {
            if (str2 != null && str2.length() > 0) {
                Log.e(str, str2);
            }
            if (th != null) {
                th.printStackTrace();
            }
            append2File(str, getStringLevel(6), thread, th, str2, th != null || z6);
            c(str, th, str2, false);
        }
    }
}
