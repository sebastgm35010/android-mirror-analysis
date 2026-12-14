package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.bc;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements com.google.android.libraries.navigation.internal.nh.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q f35527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f35528b;

    public n(q qVar, String str) {
        this.f35527a = qVar;
        this.f35528b = str;
    }

    public final bh a(com.google.android.libraries.navigation.internal.nh.a aVar) {
        ap.NAVIGATION_INTERNAL.f();
        String str = (String) aVar.a();
        String str2 = this.f35528b;
        if (str2.equals(str) || str2.equals(GrsBaseInfo.CountryCodeSource.UNKNOWN)) {
            this.f35528b = str;
            return bc.f42320a;
        }
        this.f35527a.c(true);
        return bc.f42320a;
    }
}
