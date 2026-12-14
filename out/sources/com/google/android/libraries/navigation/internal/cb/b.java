package com.google.android.libraries.navigation.internal.cb;

import android.content.Context;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.by.d;
import com.google.android.libraries.navigation.internal.ic.m;
import com.google.android.libraries.navigation.internal.ic.p;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ez f21540a;

    public b(Context context, Executor executor) {
        a aVar = new a(context, executor);
        ev evVar = new ev();
        for (c cVar : c.values()) {
            evVar.e(cVar, new p((dg) d.f21440a.H(7), aVar.f21538a, m.PERSISTENT_FILE, cVar.f21547f));
        }
        this.f21540a = evVar.d();
    }

    public final d a(c cVar) {
        p pVar = (p) this.f21540a.get(cVar);
        ar.q(pVar);
        Object obj = pVar.a().f26174a;
        if (obj == null) {
            return null;
        }
        return (d) obj;
    }
}
