package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: loaded from: classes7.dex */
public class b extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f45877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f45878b;

    public b(String str, String str2) {
        super(str, str2);
        this.f45878b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f45878b) {
            this.f45877a = null;
            this.f45877a = new d(true, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return true;
        }
        synchronized (this.f45878b) {
            try {
                if (this.f45877a == null) {
                    this.f45877a = new d(true, this.mEventList);
                }
                zA = this.f45877a.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zA;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z6) {
        AnalyticsConfig.CLEAR_EKV_WL = z6;
    }
}
