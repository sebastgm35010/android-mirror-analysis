package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lx;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends com.google.android.libraries.navigation.internal.gb.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection f30954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f30955d;

    public aa(int i7, com.google.android.libraries.navigation.internal.gb.h hVar, com.google.android.libraries.navigation.internal.gb.f fVar) {
        super(i7, hVar, fVar);
        this.f30954c = lx.f40159a;
        this.f30955d = new HashMap();
    }

    @Override // com.google.android.libraries.navigation.internal.gb.k
    public final synchronized Object f(Object obj) {
        Object objF = super.f(obj);
        if (objF != null) {
            return objF;
        }
        return this.f30955d.get(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.k
    public final synchronized void k() {
        int i7 = er.f39868d;
        s((Collection) lr.f40142a);
        super.k();
    }

    @Override // com.google.android.libraries.navigation.internal.gb.k
    protected final synchronized void n(Object obj, Object obj2) {
        if (this.f30954c.contains(obj)) {
            this.f30955d.put(obj, obj2);
        }
    }

    public final synchronized void s(Collection collection) {
        this.f30954c = collection;
        this.f30955d.keySet().retainAll(this.f30954c);
    }
}
