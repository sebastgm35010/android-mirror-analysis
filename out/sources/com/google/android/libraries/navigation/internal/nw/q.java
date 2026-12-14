package com.google.android.libraries.navigation.internal.nw;

import android.graphics.Bitmap;
import com.google.android.libraries.navigation.internal.nu.au;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final au f29685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f29686b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f29687c = new EnumMap(com.google.android.libraries.navigation.internal.ace.b.class);

    public q(au auVar) {
        this.f29685a = auVar;
    }

    public final synchronized l a(com.google.android.libraries.navigation.internal.ace.b bVar) {
        p pVar = (p) this.f29687c.get(bVar);
        if (pVar != null) {
            pVar.d();
            return pVar;
        }
        n nVar = new n(this, bVar);
        this.f29687c.put(bVar, nVar);
        return nVar;
    }

    public final l b(long j7) {
        return new m(this.f29685a.g(j7));
    }

    public final synchronized l c(Bitmap bitmap) {
        if (bitmap.isMutable()) {
            return new o(this, bitmap);
        }
        p pVar = (p) this.f29686b.get(bitmap);
        if (pVar != null) {
            pVar.d();
            return pVar;
        }
        o oVar = new o(this, bitmap);
        this.f29686b.put(bitmap, oVar);
        return oVar;
    }
}
