package com.google.android.libraries.navigation.internal.aaf;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap f6555a = new HashMap();

    public static synchronized du a(m mVar, be beVar, com.google.android.libraries.navigation.internal.aeg.d dVar, hw hwVar) {
        HashMap map = f6555a;
        du duVar = (du) map.get(dVar);
        if (duVar != null) {
            return duVar;
        }
        du duVar2 = new du(beVar, dVar, hwVar);
        mVar.f6999c.e(duVar2.f6531c, duVar2);
        ((com.google.android.libraries.navigation.internal.aae.q) mVar.f6997a.f6303b.a()).i(duVar2);
        map.put(dVar, duVar2);
        return duVar2;
    }
}
