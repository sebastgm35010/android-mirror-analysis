package com.google.android.libraries.navigation.internal.kb;

import com.google.android.libraries.navigation.internal.kq.aj;
import com.google.android.libraries.navigation.internal.kq.ak;
import com.google.android.libraries.navigation.internal.kq.al;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aj f27315a;

    public l(aj ajVar) {
        this.f27315a = ajVar;
    }

    public final void a() {
        aj ajVar = this.f27315a;
        if (ajVar != null) {
            ak akVar = ajVar.f27701a;
            akVar.a(akVar.f27801f.a(ajVar.a()), 1L, al.f27707c);
        }
    }

    public final void b() {
        aj ajVar = this.f27315a;
        if (ajVar != null) {
            ajVar.b();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    public l() {
        this(null);
    }
}
