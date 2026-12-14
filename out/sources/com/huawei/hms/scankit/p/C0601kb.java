package com.huawei.hms.scankit.p;

import android.util.SparseArray;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0601kb extends SparseArray<AtomicInteger> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0593ib.b.C0154b f44483a;

    C0601kb(C0593ib.b.C0154b c0154b) {
        this.f44483a = c0154b;
        put(0, new AtomicInteger());
    }
}
