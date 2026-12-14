package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: loaded from: classes7.dex */
public class a extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f45875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f45876b;

    public a(String str, String str2) {
        super(str, str2);
        this.f45876b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    protected void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f45876b) {
            this.f45875a = null;
            this.f45875a = new d(false, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return false;
        }
        synchronized (this.f45876b) {
            try {
                if (this.f45875a == null) {
                    this.f45875a = new d(false, this.mEventList);
                }
                zA = this.f45875a.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zA;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z6) {
        AnalyticsConfig.CLEAR_EKV_BL = z6;
    }
}
