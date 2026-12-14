package com.google.android.libraries.navigation.internal.id;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.ic.i;
import com.google.android.libraries.navigation.internal.ip.o;
import com.google.android.libraries.navigation.internal.mz.h;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26206d;

    public a(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f26203a = aVar;
        this.f26204b = aVar2;
        this.f26205c = aVar3;
        this.f26206d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Application application = (Application) ((g) this.f26203a).f18183a;
        i iVar = (i) this.f26204b.a();
        bl blVarA = ((o) this.f26205c).a();
        ((h) this.f26206d).a();
        return new com.google.android.libraries.navigation.internal.ic.h(iVar, blVarA, Long.toString(com.google.android.libraries.navigation.internal.ib.a.a(application)));
    }
}
