package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class fr extends ar implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fr f39906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fr f39907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient er f39908c;

    static {
        int i7 = er.f39868d;
        f39906a = new fr(lr.f40142a);
        f39907b = new fr(er.q(ln.f40139a));
    }

    public fr(er erVar) {
        this.f39908c = erVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ar, com.google.android.libraries.navigation.internal.yc.lq
    @Deprecated
    public final void a(ln lnVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ar
    @Deprecated
    public final void c(ln lnVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lq
    public final /* bridge */ /* synthetic */ Set e() {
        return this.f39908c.isEmpty() ? lx.f40159a : new ly(this.f39908c, lm.f40138a);
    }

    Object writeReplace() {
        return new fq(this.f39908c);
    }
}
