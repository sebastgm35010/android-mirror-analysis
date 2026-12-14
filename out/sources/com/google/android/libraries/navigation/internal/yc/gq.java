package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class gq extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f39948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ya.as f39949b;

    public gq(Iterator it, com.google.android.libraries.navigation.internal.ya.as asVar) {
        this.f39948a = it;
        this.f39949b = asVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.i
    protected final Object a() {
        while (this.f39948a.hasNext()) {
            Iterator it = this.f39948a;
            com.google.android.libraries.navigation.internal.ya.as asVar = this.f39949b;
            Object next = it.next();
            if (asVar.a(next)) {
                return next;
            }
        }
        b();
        return null;
    }
}
