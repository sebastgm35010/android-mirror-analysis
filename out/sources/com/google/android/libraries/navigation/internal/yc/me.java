package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class me extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f40172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterator f40173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ mf f40174c;

    public me(mf mfVar) {
        this.f40174c = mfVar;
        this.f40172a = new mg((mh) mfVar.f40175a);
        this.f40173b = new mg((mh) mfVar.f40176b);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.i
    protected final Object a() {
        if (this.f40172a.hasNext()) {
            return this.f40172a.next();
        }
        while (this.f40173b.hasNext()) {
            Iterator it = this.f40173b;
            Set set = this.f40174c.f40175a;
            Object next = it.next();
            if (!set.contains(next)) {
                return next;
            }
        }
        b();
        return null;
    }
}
