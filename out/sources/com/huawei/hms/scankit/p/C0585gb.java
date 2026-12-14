package com.huawei.hms.scankit.p;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0585gb extends SimpleDateFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0593ib f44380a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0585gb(C0593ib c0593ib, String str) {
        super(str);
        this.f44380a = c0593ib;
        setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
    }
}
