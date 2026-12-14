package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.navigation.internal.afc.bt;
import com.google.android.libraries.navigation.internal.afc.bu;
import com.google.android.libraries.navigation.internal.afc.bv;
import com.google.android.libraries.navigation.internal.ps.by;

/* JADX INFO: loaded from: classes4.dex */
final class i extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4167b;

    public i(ev evVar, float f7) {
        super(evVar);
        this.f4167b = f7;
    }

    static i e(j jVar, by byVar) {
        float fMax = Math.max(jVar.f4171d, 1.0f);
        m mVar = jVar.f4169b;
        int iC = mVar.c() / 16;
        bt btVar = bv.f19671a;
        return new i(k.f(new bu(mVar), fMax, iC + iC, false), (2048.0f / mVar.c()) / (256 << Math.max(byVar.a(), 4)));
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float a(int i7) {
        return (1.0f - b(i7)) * 0.5f;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float b(int i7) {
        return (i7 / 1.3333334f) + 1.0f;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float c() {
        return this.f4167b;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.k
    public final float d(m mVar) {
        return 0.0f;
    }
}
