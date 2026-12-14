package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.yc.lx;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bo implements com.google.android.libraries.navigation.internal.lq.at {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ec f6350b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dv f6352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hw f6353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final gx f6354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6355g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f6349a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f6351c = new HashMap();

    public bo(dv dvVar, ec ecVar, hw hwVar, gx gxVar, String str) {
        this.f6352d = dvVar;
        this.f6350b = ecVar;
        this.f6353e = hwVar;
        this.f6355g = str;
        this.f6354f = gxVar;
        b();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.at
    public final void aG(com.google.android.libraries.navigation.internal.lr.n nVar) throws RemoteException {
        for (bn bnVar : this.f6349a.values()) {
            boolean z6 = bnVar.f6341d;
            boolean zH = bnVar.h();
            bnVar.f6341d = zH;
            if (z6 != zH) {
                bnVar.g();
            }
        }
    }

    public final void b() {
        if (com.google.android.libraries.navigation.internal.aeo.s.f18278a.a().b()) {
            gx gxVar = this.f6354f;
            String str = this.f6355g;
            if (!(gxVar.f6838f.containsKey(str) ? com.google.android.libraries.navigation.internal.yc.fu.n((Collection) gxVar.f6838f.get(str)) : lx.f40159a).isEmpty() || this.f6354f.a(this.f6355g).isEmpty()) {
                return;
            }
            this.f6354f.a(this.f6355g).contains(com.google.android.libraries.navigation.internal.abd.bp.UNKNOWN_MAP_FACTS_TYPE);
        }
    }
}
