package com.google.android.libraries.geo.mapcore.renderer;

import com.google.android.libraries.navigation.internal.afc.jn;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ej implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f4974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f4975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final jn f4976c;

    public ej(boolean z6, int i7, jn jnVar) {
        this.f4974a = z6;
        this.f4975b = i7;
        this.f4976c = jnVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4976c.d().a();
    }
}
