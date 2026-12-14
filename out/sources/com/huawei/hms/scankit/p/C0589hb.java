package com.huawei.hms.scankit.p;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0589hb extends SimpleDateFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0593ib f44394a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0589hb(C0593ib c0593ib, String str) {
        super(str);
        this.f44394a = c0593ib;
        setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
    }
}
