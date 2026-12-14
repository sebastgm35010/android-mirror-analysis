package com.google.android.libraries.navigation.internal.sg;

import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.as;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class a implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f35394a;

    public a(b bVar) {
        this.f35394a = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        boolean zIsEmpty;
        s sVar = (s) obj;
        synchronized (this.f35394a.f35396b) {
            Set set = (Set) this.f35394a.f35395a.get(sVar.i());
            ar.q(set);
            zIsEmpty = set.isEmpty();
        }
        return zIsEmpty;
    }
}
