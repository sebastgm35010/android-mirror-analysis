package com.google.android.libraries.navigation.internal.eg;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.abd.ex;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.mu.ae;
import com.google.android.libraries.navigation.internal.mu.x;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x f23894c = ae.d(14431790);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x f23895d = ae.d(16759593);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final x f23896e = ae.d(1797875);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f23897f;

    public i(a aVar, k kVar, com.google.android.libraries.navigation.internal.bq.d dVar) {
        super(aVar, kVar, dVar);
        this.f23897f = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.eg.h
    public final x a(ex exVar) {
        int iOrdinal = exVar.ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? f23896e : f23895d;
        }
        return f23894c;
    }

    @Override // com.google.android.libraries.navigation.internal.eg.h
    public final x b(ex exVar) {
        return exVar.ordinal() != 2 ? com.google.android.libraries.navigation.internal.y.a.r() : com.google.android.libraries.navigation.internal.y.a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.eg.h
    public final CharSequence h(Resources resources) {
        return resources.getText(com.google.android.libraries.navigation.internal.ef.h.ak);
    }

    @Override // com.google.android.libraries.navigation.internal.eg.h
    public final CharSequence i(Resources resources) {
        return resources.getText(com.google.android.libraries.navigation.internal.ef.h.ai);
    }

    @Override // com.google.android.libraries.navigation.internal.eg.h
    public final CharSequence j(Resources resources) {
        return resources.getText(com.google.android.libraries.navigation.internal.ef.h.ab);
    }

    @Override // com.google.android.libraries.navigation.internal.eg.h
    public final CharSequence k(Resources resources, com.google.android.libraries.navigation.internal.sx.d dVar) {
        dm dmVarM = dVar.m();
        String strU = dVar.u();
        if (TextUtils.isEmpty(strU) || !(dmVarM == dm.INCIDENT_POLICE_PRESENCE || dmVarM == dm.INCIDENT_MOBILE_SPEED_CAMERA)) {
            return !dVar.K().isEmpty() ? resources.getText(com.google.android.libraries.navigation.internal.ef.h.aa) : resources.getText(com.google.android.libraries.navigation.internal.ef.h.Z);
        }
        return strU;
    }

    @Override // com.google.android.libraries.navigation.internal.eg.h
    public final CharSequence l(Resources resources) {
        return resources.getText(com.google.android.libraries.navigation.internal.ef.h.ah);
    }
}
