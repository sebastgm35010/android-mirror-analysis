package com.google.android.libraries.navigation.internal.nh;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f29289b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f29290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f29291e;

    public i(br brVar, Executor executor, m... mVarArr) {
        super(brVar);
        this.f29291e = false;
        em emVarJ = er.j(2);
        for (int i7 = 0; i7 < 2; i7++) {
            emVarJ.h(new h(mVarArr[i7]));
        }
        this.f29289b = emVarJ.g();
        this.f29290d = executor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.nh.o, com.google.android.libraries.navigation.internal.nh.s
    protected final void u() {
        synchronized (this) {
            try {
                if (this.f29291e) {
                    return;
                }
                this.f29291e = true;
                er erVar = this.f29289b;
                for (int i7 = 0; i7 < ((lr) erVar).f40144c; i7++) {
                    h hVar = (h) erVar.get(i7);
                    t tVar = new t() { // from class: com.google.android.libraries.navigation.internal.nh.g
                        @Override // com.google.android.libraries.navigation.internal.nh.t
                        public final void a(m mVar) {
                            i iVar = this.f29286a;
                            if (iVar.i()) {
                                iVar.j();
                            }
                        }
                    };
                    Executor executor = this.f29290d;
                    synchronized (hVar) {
                        if (hVar.f29288b != null) {
                            throw new IllegalStateException("Cannot start already started combining observable.");
                        }
                        hVar.f29288b = tVar;
                    }
                    hVar.f29287a.f(tVar, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
