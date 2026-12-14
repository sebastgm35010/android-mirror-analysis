package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class mg extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f40177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ mh f40178b;

    public mg(mh mhVar) {
        this.f40178b = mhVar;
        this.f40177a = mhVar.f40179a.iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.i
    protected final Object a() {
        while (this.f40177a.hasNext()) {
            Iterator it = this.f40177a;
            Set set = this.f40178b.f40180b;
            Object next = it.next();
            if (!set.contains(next)) {
                return next;
            }
        }
        b();
        return null;
    }
}
