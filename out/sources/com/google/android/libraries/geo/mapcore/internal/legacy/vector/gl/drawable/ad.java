package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.navigation.internal.ps.ba;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pb.d f4060a;

    public ad(ba baVar, int i7, com.google.android.libraries.navigation.internal.pb.d dVar) {
        super(baVar, i7);
        this.f4060a = dVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.af
    public final boolean equals(Object obj) {
        ad adVar;
        return (obj instanceof ad) && (adVar = (ad) obj) != null && com.google.android.libraries.navigation.internal.ya.am.a(this.f4064b, adVar.f4064b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f4060a, adVar.f4060a);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.af
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4064b, this.f4060a, Integer.valueOf(this.f4065c)});
    }
}
