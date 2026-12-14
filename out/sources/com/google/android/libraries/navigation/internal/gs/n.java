package com.google.android.libraries.navigation.internal.gs;

import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25209a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f25210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f25212d;

    public n(com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f25212d = bVar;
    }

    public final void a(bl blVar) {
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f25212d;
        if (bVar != null) {
            this.f25211c = bVar.c();
        }
        synchronized (this) {
            try {
                for (final k kVar : this.f25209a) {
                    int i7 = k.B;
                    if (!kVar.f25184z.isDone()) {
                        com.google.android.libraries.navigation.internal.io.n.a(blVar.e(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gs.j
                            @Override // java.lang.Runnable
                            public final void run() {
                                kVar.a();
                            }
                        }, k.f25159a, TimeUnit.MILLISECONDS), blVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f25212d;
        if (bVar != null) {
            this.f25210b = bVar.c();
        }
    }
}
