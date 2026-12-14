package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class aa {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile aa f45894c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y f45895a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45896b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<a> f45897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f45898e;

    public interface a {
        void a(String str, long j7, long j8, long j9);

        void a(String str, String str2, long j7, long j8, long j9);
    }

    private aa() {
    }

    public static aa a() {
        if (f45894c == null) {
            synchronized (aa.class) {
                try {
                    if (f45894c == null) {
                        f45894c = new aa();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f45894c;
    }

    private String f(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString(w.f46554d, d(context));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        long jH = h(context);
        long jI = i(context);
        String str = this.f45896b;
        long jA = w.a(context);
        long j7 = jA * 5000;
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + jA);
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** foreground count druation云控参数关闭。");
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
        } else {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。");
        }
        a(jI, jH, j7, str, false);
        this.f45896b = this.f45895a.a(context);
        a(jI, jH, j7, str, true);
        this.f45895a.a(context, this.f45896b);
        return this.f45896b;
    }

    private boolean g(Context context) {
        return !TextUtils.isEmpty(this.f45896b) && k.a(context).a(this.f45896b) > 0;
    }

    private long h(Context context) {
        return a(context, w.f46556f);
    }

    private long i(Context context) {
        return a(context, w.f46551a);
    }

    private boolean j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j7 = sharedPreferences.getLong(w.f46555e, 0L);
            long j8 = sharedPreferences.getLong(w.f46556f, 0L);
            if (FieldManager.allow(com.umeng.commonsdk.utils.d.E) && j7 > 0 && j8 == 0) {
                long jA = w.a(appContext);
                if (jA > 0) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j8 = j7 + (jA * 5000);
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j8 - j7));
            return this.f45895a.a(j7, j8);
        } catch (Exception unused) {
            return false;
        }
    }

    public long b() {
        return this.f45895a.a();
    }

    public String c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f45896b = f(appContext);
        } catch (Exception unused) {
        }
        return this.f45896b;
    }

    public String d(Context context) {
        if (TextUtils.isEmpty(this.f45896b)) {
            try {
                this.f45896b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f45896b;
    }

    public boolean e(Context context) {
        if (TextUtils.isEmpty(this.f45896b)) {
            this.f45896b = d(context);
        }
        return TextUtils.isEmpty(this.f45896b) || j(context) || g(context);
    }

    public synchronized String b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f45896b = d(appContext);
        if (e(appContext)) {
            try {
                this.f45896b = f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f45896b;
    }

    public void a(long j7) {
        this.f45895a.a(j7);
    }

    public String a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String string = "";
        try {
            synchronized (aa.class) {
                string = PreferenceWrapper.getDefault(appContext).getString(w.f46554d, "");
            }
        } catch (Exception unused) {
        }
        return string;
    }

    public void b(a aVar) {
        List<a> list;
        if (aVar == null || (list = this.f45897d) == null || list.size() == 0) {
            return;
        }
        this.f45897d.remove(aVar);
    }

    public String a(Context context, long j7) {
        if (TextUtils.isEmpty(this.f45898e)) {
            String str = "SUB" + j7;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(String.format("%0" + (32 - str.length()) + "d", 0));
            this.f45898e = sb.toString();
        }
        return this.f45898e;
    }

    private long a(Context context, String str) {
        long j7;
        try {
            j7 = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j7 = 0;
        }
        return j7 <= 0 ? System.currentTimeMillis() : j7;
    }

    private void a(long j7, long j8, long j9, String str, boolean z6) {
        List<a> list = this.f45897d;
        if (list != null) {
            for (a aVar : list) {
                if (z6) {
                    try {
                        aVar.a(str, this.f45896b, j7, j8, j9);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.a(this.f45896b, j7, j8, j9);
                }
            }
        }
    }

    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f45897d == null) {
            this.f45897d = new ArrayList();
        }
        if (this.f45897d.contains(aVar)) {
            return;
        }
        this.f45897d.add(aVar);
    }
}
