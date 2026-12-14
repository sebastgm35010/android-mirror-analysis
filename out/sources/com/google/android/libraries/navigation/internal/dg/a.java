package com.google.android.libraries.navigation.internal.dg;

import com.google.android.apps.gmm.location.navigation.bs;
import com.google.android.libraries.navigation.internal.yu.dg;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class a implements bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f22549a;

    public a(Set set) {
        this.f22549a = set;
    }

    @Override // com.google.android.apps.gmm.location.navigation.bs
    public final void a(dg dgVar) {
        Iterator it = this.f22549a.iterator();
        while (it.hasNext()) {
            ((bs) it.next()).a(dgVar);
        }
    }
}
