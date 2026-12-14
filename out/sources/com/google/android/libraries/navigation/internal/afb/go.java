package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class go implements Serializable, gk {
    private static final long serialVersionUID = 1;

    protected go() {
    }

    private Object readResolve() {
        return gp.f19559b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final int a(long j7, long j8) {
        return -Long.compare(j7, j8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final /* synthetic */ int b(Long l6, Long l7) {
        return gj.a(this, l6, l7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final gk c() {
        return gp.f19558a;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return b((Long) obj, (Long) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final /* synthetic */ gk d(gk gkVar) {
        return new gi(this, gkVar);
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator reversed() {
        return gp.f19558a;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return gj.d(this, comparator);
    }
}
