package com.google.android.libraries.geo.mapcore.renderer;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ed implements Serializable {
    public abstract int a();

    public abstract int b();

    public final boolean c() {
        return b() > 0 && a() > 0;
    }
}
