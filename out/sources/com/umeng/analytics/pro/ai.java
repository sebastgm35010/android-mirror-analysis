package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* JADX INFO: loaded from: classes7.dex */
public class ai implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45915a;

    public ai(int i7) {
        this.f45915a = i7;
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean a() {
        long j7 = 0;
        try {
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                j7 = sharedPreferencesA.getLong(au.f45971a, 0L);
                if (j7 >= this.f45915a) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "launch times skipped. times: " + j7 + " ; config: " + this.f45915a);
        return false;
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.ac
    public long c() {
        return 0L;
    }
}
