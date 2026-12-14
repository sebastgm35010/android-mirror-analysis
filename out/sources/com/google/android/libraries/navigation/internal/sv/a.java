package com.google.android.libraries.navigation.internal.sv;

import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.bq.d;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bu.l;
import com.google.android.libraries.navigation.internal.rc.n;
import com.google.android.libraries.navigation.internal.rc.w;
import com.google.android.libraries.navigation.internal.ru.c;
import com.google.android.libraries.navigation.internal.sn.m;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.ru.b, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f36184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f36185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f36186c;

    public a(n nVar, d dVar, Executor executor) {
        this.f36184a = nVar;
        this.f36185b = dVar;
        this.f36186c = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(c cVar) {
        this.f36184a.a(this, this.f36186c);
    }

    @Override // com.google.android.libraries.navigation.internal.rc.w
    public final void av(m mVar, int i7, boolean z6) {
        Iterator it = mVar.f35882a.iterator();
        while (it.hasNext()) {
            je jeVar = ((bd) it.next()).C;
            if (jeVar != null) {
                d dVar = this.f36185b;
                ej ejVar = jeVar.f14250i;
                if (ejVar == null) {
                    ejVar = ej.f13728a;
                }
                dVar.h(new HashSet(l.g(ejVar)));
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        this.f36184a.b(this);
    }
}
