package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class ci extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cm f39795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterator f39796b;

    public ci(cm cmVar) {
        this.f39795a = cmVar;
        this.f39796b = cmVar.countMap.entrySet().iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.i
    protected final /* bridge */ /* synthetic */ Object a() {
        while (this.f39796b.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f39796b.next();
            int i7 = ((AtomicInteger) entry.getValue()).get();
            if (i7 != 0) {
                return new ku(entry.getKey(), i7);
            }
        }
        b();
        return null;
    }
}
