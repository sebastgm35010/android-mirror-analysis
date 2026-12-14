package com.google.android.libraries.navigation.internal.gg;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ny.f;
import com.google.android.libraries.navigation.internal.pt.ae;
import com.google.android.libraries.navigation.internal.pt.o;
import com.google.android.libraries.navigation.internal.pt.p;
import com.google.android.libraries.navigation.internal.pt.q;
import com.google.android.libraries.navigation.internal.pt.r;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ae f24856a = new ae();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f24857b;

    public a(o oVar) {
        this.f24857b = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.r
    public final boolean a(f fVar, q qVar, p pVar) {
        z zVarA = qVar.a();
        ar.q(zVarA);
        return ae.b(fVar, qVar, this.f24857b, zVarA, pVar);
    }
}
