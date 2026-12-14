package com.google.android.libraries.navigation.internal.ln;

import androidx.annotation.GuardedBy;
import com.google.android.libraries.navigation.internal.kw.aq;

/* JADX INFO: loaded from: classes4.dex */
final class ac extends com.google.android.libraries.navigation.internal.lm.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    private aq f28412a;

    public ac(aq aqVar) {
        this.f28412a = aqVar;
    }

    final synchronized void a() {
        this.f28412a.a();
    }

    final synchronized void b(aq aqVar) {
        aq aqVar2 = this.f28412a;
        if (aqVar2 != aqVar) {
            aqVar2.a();
            this.f28412a = aqVar;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lm.p
    public final void e(com.google.android.libraries.navigation.internal.lm.f fVar) {
        aq aqVar;
        synchronized (this) {
            aqVar = this.f28412a;
        }
        aqVar.b(new ab(fVar));
    }
}
