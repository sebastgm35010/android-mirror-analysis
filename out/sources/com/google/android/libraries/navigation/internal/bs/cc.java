package com.google.android.libraries.navigation.internal.bs;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cc implements Serializable {
    public static cc d(com.google.android.libraries.geo.mapcore.api.model.r rVar, int i7) {
        return new p(rVar, i7, Math.max(10, 200));
    }

    public abstract int a();

    public abstract int b();

    public abstract com.google.android.libraries.geo.mapcore.api.model.r c();
}
