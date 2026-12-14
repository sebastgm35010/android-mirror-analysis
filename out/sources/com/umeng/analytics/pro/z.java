package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes7.dex */
class z implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f46571a = AnalyticsConfig.kContinueSessionMillis;

    z() {
    }

    @Override // com.umeng.analytics.pro.y
    public void a(long j7) {
        this.f46571a = j7;
    }

    @Override // com.umeng.analytics.pro.y
    public long a() {
        return this.f46571a;
    }

    @Override // com.umeng.analytics.pro.y
    public String a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(jCurrentTimeMillis + appkey + "02:00:00:00:00:00");
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.y
    public boolean a(long j7, long j8) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (j7 == 0 || jCurrentTimeMillis - j7 >= this.f46571a) && j8 > 0 && jCurrentTimeMillis - j8 > this.f46571a;
    }

    @Override // com.umeng.analytics.pro.y
    public void a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString("session_id", str);
            editorEdit.putLong(w.f46552b, 0L);
            editorEdit.putLong(w.f46555e, jCurrentTimeMillis);
            editorEdit.putLong(w.f46556f, 0L);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
