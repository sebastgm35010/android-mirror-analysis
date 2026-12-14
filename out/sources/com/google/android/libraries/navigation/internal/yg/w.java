package com.google.android.libraries.navigation.internal.yg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class w implements s {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.yg.s
    public final /* synthetic */ void a(com.google.android.libraries.navigation.internal.ye.ac acVar, Iterator it, Object obj) {
        if (!acVar.f40245b) {
            throw new IllegalStateException("non repeating key");
        }
        if (!acVar.f40246c || ah.a() <= 20) {
            acVar.a(it, obj);
        } else {
            while (it.hasNext()) {
                obj.a(acVar.f40244a, it.next());
            }
        }
    }
}
