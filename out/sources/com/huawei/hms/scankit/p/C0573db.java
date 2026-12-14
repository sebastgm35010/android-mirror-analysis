package com.huawei.hms.scankit.p;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0573db extends SimpleDateFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0581fb f44351a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0573db(C0581fb c0581fb, String str) {
        super(str);
        this.f44351a = c0581fb;
        setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
    }
}
