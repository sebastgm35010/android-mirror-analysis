package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends o {
    public abstract int a();

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final int b(com.google.android.libraries.navigation.internal.adh.x xVar) {
        return xVar.d() / a();
    }
}
