package net.easyconn.carman.common.stats;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;
import l2.h;

/* JADX INFO: loaded from: classes7.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private static final int ERROR_LEVEL = 0;
    private static CrashHandler INSTANCE = new CrashHandler();
    public static final String TAG = "CrashHandler";
    private Context mContext;
    private Thread.UncaughtExceptionHandler mDefaultHandler;

    private CrashHandler() {
    }

    public static CrashHandler getInstance() {
        return INSTANCE;
    }

    public void init(Context context) {
        this.mContext = context.getApplicationContext();
        this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public synchronized void uncaughtException(Thread thread, Throwable th) {
        try {
            try {
                File file = new File(h.a(this.mContext, CrashHianalyticsData.EVENT_ID_CRASH), "crash.log");
                if (!file.exists() || file.length() <= 10485760) {
                    h.b(new File(h.a(this.mContext, CrashHianalyticsData.EVENT_ID_CRASH), "crash.log"), Thread.currentThread(), th);
                } else {
                    file.delete();
                }
            } catch (Exception unused) {
            }
            th.toString();
            this.mDefaultHandler.uncaughtException(thread, th);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
