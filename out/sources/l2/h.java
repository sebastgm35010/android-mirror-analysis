package l2;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f53276a = new Object();

    public static String a(Context context, String str) {
        File cacheDir;
        File externalCacheDir;
        String path = (!"mounted".equals(Environment.getExternalStorageState()) || (externalCacheDir = context.getExternalCacheDir()) == null) ? null : externalCacheDir.getPath();
        if (path == null && (cacheDir = context.getCacheDir()) != null && cacheDir.exists()) {
            path = cacheDir.getPath();
        }
        return path + File.separator + str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: all -> 0x0052, IOException -> 0x0054, TryCatch #0 {all -> 0x0052, blocks: (B:15:0x0038, B:16:0x003e, B:17:0x0043, B:24:0x005a, B:38:0x008e, B:23:0x0056, B:29:0x0078, B:34:0x0084, B:37:0x0089, B:32:0x007d), top: B:46:0x0038, outer: #7, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized void b(File file, Thread thread, Throwable th) {
        String str;
        PrintWriter printWriter;
        FileWriter fileWriter;
        String name;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault());
        file.getParentFile().mkdirs();
        if (file.exists()) {
            str = simpleDateFormat.format(Calendar.getInstance().getTime());
            synchronized (f53276a) {
                FileWriter fileWriter2 = null;
                fileWriter = new FileWriter(file, true);
                printWriter = new PrintWriter(fileWriter);
                PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append(" E/crashHandler ");
                if (thread == null) {
                    name = "";
                } else {
                    name = thread.getName();
                }
                printWriterAppend.append((CharSequence) name).append('\n');
                th.printStackTrace(printWriter);
                printWriter.flush();
                fileWriter.flush();
                printWriter.close();
                fileWriter.close();
            }
        } else {
            try {
                file.createNewFile();
            } catch (IOException e7) {
                L.e("FileUtils", e7);
            }
            str = simpleDateFormat.format(Calendar.getInstance().getTime());
            synchronized (f53276a) {
                FileWriter fileWriter3 = null;
                try {
                    try {
                        fileWriter = new FileWriter(file, true);
                        try {
                            printWriter = new PrintWriter(fileWriter);
                            try {
                                PrintWriter printWriterAppend2 = printWriter.append((CharSequence) str).append(" E/crashHandler ");
                                if (thread == null) {
                                    name = "";
                                } else {
                                    name = thread.getName();
                                }
                                printWriterAppend2.append((CharSequence) name).append('\n');
                                th.printStackTrace(printWriter);
                                printWriter.flush();
                                fileWriter.flush();
                                printWriter.close();
                                fileWriter.close();
                            } catch (IOException unused) {
                                fileWriter3 = fileWriter;
                                if (fileWriter3 != null) {
                                    try {
                                        fileWriter3.close();
                                    } catch (IOException e8) {
                                        L.e("FileUtils", e8);
                                    }
                                    if (printWriter != null) {
                                        try {
                                            printWriter.close();
                                        } catch (Exception e9) {
                                            L.e("FileUtils", e9);
                                        }
                                    }
                                } else if (printWriter != null) {
                                    printWriter.close();
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            printWriter = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (IOException unused3) {
                    printWriter = null;
                }
            }
        }
        throw th;
    }
}
