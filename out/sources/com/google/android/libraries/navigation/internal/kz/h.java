package com.google.android.libraries.navigation.internal.kz;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f28176a;

    public h(k kVar) {
        this.f28176a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.e
    public final void a(@NonNull com.google.android.libraries.navigation.internal.ku.a aVar) {
        if (aVar.c()) {
            k kVar = this.f28176a;
            kVar.k(null, ((ab) kVar).f28093s);
        } else {
            aa aaVar = this.f28176a.f28198r;
            if (aaVar != null) {
                aaVar.a(aVar);
            }
        }
    }
}
