package com.google.android.libraries.navigation.internal.ln;

import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.navigation.internal.kw.ao;
import com.google.android.libraries.navigation.internal.kw.aq;
import com.google.android.libraries.navigation.internal.kw.bd;

/* JADX INFO: loaded from: classes4.dex */
final class w implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public aq f28446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f28447b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ x f28448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f28449d;

    public w(x xVar, aq aqVar, v vVar) {
        this.f28448c = xVar;
        this.f28446a = aqVar;
        this.f28449d = vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.bd
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws RemoteException {
        ao aoVar;
        boolean z6;
        ah ahVar = (ah) obj;
        synchronized (this) {
            aoVar = this.f28446a.f27994b;
            z6 = this.f28447b;
            this.f28446a.a();
        }
        if (aoVar != null) {
            this.f28449d.a(ahVar, aoVar, z6, (com.google.android.libraries.navigation.internal.lw.r) obj2);
        } else {
            ((com.google.android.libraries.navigation.internal.lw.r) obj2).b(Boolean.FALSE);
        }
    }

    public final synchronized aq b() {
        return this.f28446a;
    }

    public final synchronized void c(aq aqVar) {
        aq aqVar2 = this.f28446a;
        if (aqVar2 != aqVar) {
            aqVar2.a();
            this.f28446a = aqVar;
        }
    }
}
