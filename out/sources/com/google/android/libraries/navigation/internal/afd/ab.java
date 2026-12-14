package com.google.android.libraries.navigation.internal.afd;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements Serializable, x {
    private static final long serialVersionUID = 1;

    protected ab() {
    }

    private Object readResolve() {
        return ac.f20110b;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int compare(Short sh, Short sh2) {
        return w.b(this, sh, sh2);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final int b(short s6, short s7) {
        return -Short.compare(s6, s7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final x c() {
        return ac.f20109a;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return compare((Short) obj, (Short) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.x
    public final /* synthetic */ x d(x xVar) {
        return new v(this, xVar);
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator reversed() {
        return ac.f20109a;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return w.d(this, comparator);
    }
}
