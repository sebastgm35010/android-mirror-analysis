package com.google.android.libraries.navigation.internal.yg;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yl.d f40328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40329b;

    public ak(com.google.android.libraries.navigation.internal.yl.d dVar, String str) {
        com.google.android.libraries.navigation.internal.ym.b.c(dVar, "parser");
        this.f40328a = dVar;
        com.google.android.libraries.navigation.internal.ym.b.c(str, CrashHianalyticsData.MESSAGE);
        this.f40329b = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ak) {
            ak akVar = (ak) obj;
            if (this.f40328a.equals(akVar.f40328a) && this.f40329b.equals(akVar.f40329b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f40329b;
        return str.hashCode() ^ this.f40328a.hashCode();
    }
}
