package com.google.android.libraries.navigation.internal.nf;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ku.af;
import com.google.android.libraries.navigation.internal.ku.ag;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.zi.l;
import org.chromium.net.impl.JavaCronetProvider;

/* JADX INFO: loaded from: classes4.dex */
final class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f29254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ix.a f29256d;

    public d(Context context, Context context2, an anVar, an anVar2) {
        this.f29253a = context;
        this.f29254b = context2;
        this.f29256d = (com.google.android.libraries.navigation.internal.ix.a) anVar.f();
        this.f29255c = ((Boolean) anVar2.e(Boolean.FALSE)).booleanValue();
    }

    private final e6.e.a b() {
        JavaCronetProvider javaCronetProvider = new JavaCronetProvider(this.f29254b);
        boolean z6 = false;
        if (javaCronetProvider.e().equals("Fallback-Cronet-Provider") && javaCronetProvider.g()) {
            z6 = true;
        }
        ar.l(z6, "Fallback CronetEngine provider not found");
        return (e6.e.a) javaCronetProvider.c();
    }

    private final void c(int i7) {
        com.google.android.libraries.navigation.internal.ix.a aVar = this.f29256d;
        if (aVar != null) {
            aVar.a(i7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.zi.l
    public final e6.e.a a() {
        if (this.f29255c) {
            return b();
        }
        for (e6.d dVar : e6.d.d(this.f29254b)) {
            if (dVar.g()) {
                try {
                    return (e6.e.a) dVar.c();
                } catch (LinkageError | RuntimeException e7) {
                    Throwable cause = e7.getCause();
                    ((com.google.android.libraries.navigation.internal.ye.h) j.f40274b.F((char) 766)).p("Exception trying to create ExperimentalCronetEngine.Builder");
                    if (e7 instanceof UnsatisfiedLinkError) {
                        c(1);
                    } else if (e7 instanceof VerifyError) {
                        c(3);
                    } else if (e7 instanceof LinkageError) {
                        c(4);
                    } else if (cause instanceof af) {
                        c(7);
                    } else {
                        if (cause instanceof ag) {
                            com.google.android.libraries.navigation.internal.ku.h hVar = com.google.android.libraries.navigation.internal.ku.h.f27870a;
                            throw null;
                        }
                        c(2);
                    }
                }
            }
        }
        return b();
    }
}
