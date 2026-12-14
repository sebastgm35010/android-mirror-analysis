package com.google.android.libraries.geo.mapcore.api.model;

import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ba f3673a;

    public ax(ba baVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(baVar);
        this.f3673a = baVar;
    }

    public final aw a(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return new aw(this.f3673a.i(anVar), anVar);
    }

    public final aw b(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return c(anVar, "");
    }

    public final aw c(com.google.android.libraries.navigation.internal.acg.an anVar, String str) {
        String str2;
        String strI = this.f3673a.i(anVar);
        if (str.isEmpty()) {
            str2 = strI;
        } else {
            str2 = strI + FileUtils.FILE_EXTENSION_SEPARATOR + str;
        }
        return new aw(str2, strI, anVar, false);
    }
}
