package com.google.android.libraries.navigation.internal.tw;

import com.google.android.libraries.navigation.internal.ti.k;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static boolean a(com.google.android.libraries.navigation.internal.ej.e eVar, com.google.android.libraries.navigation.internal.tl.d dVar, boolean z6) {
        boolean zB = dVar.b();
        k kVar = eVar.f23976c;
        if (zB) {
            return kVar.f36630a == com.google.android.libraries.navigation.internal.ti.g.OVERVIEW;
        }
        return kVar.f36630a == com.google.android.libraries.navigation.internal.ti.g.FOLLOWING && kVar.d() == null;
    }
}
