package com.google.android.libraries.navigation.internal.hp;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.libraries.navigation.internal.kh.c implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f26036b;

    public e(String str, d dVar) {
        this.f26035a = str;
        this.f26036b = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e, com.google.android.libraries.navigation.internal.it.a
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final com.google.android.libraries.navigation.internal.kh.f c() {
        com.google.android.libraries.navigation.internal.kh.f fVar = new com.google.android.libraries.navigation.internal.kh.f("DebugToast");
        fVar.n(CrashHianalyticsData.MESSAGE, this.f26035a);
        fVar.n("audience", this.f26036b.toString());
        return fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e
    public final boolean j() {
        return false;
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g(CrashHianalyticsData.MESSAGE, this.f26035a);
        akVarB.g("audience", this.f26036b);
        return akVarB.toString();
    }
}
