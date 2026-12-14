package com.google.android.libraries.navigation.internal.ng;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.mz.b;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.zh.d;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29270d;

    public a(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f29267a = aVar;
        this.f29268b = aVar2;
        this.f29269c = aVar3;
        this.f29270d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Object obj = ((g) this.f29270d).f18183a;
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.g) this.f29267a).a();
        bl blVarA2 = ((b) this.f29268b).a();
        com.google.android.libraries.navigation.internal.zh.b bVar = new com.google.android.libraries.navigation.internal.zh.b();
        bVar.f42424b = blVarA2;
        bVar.f42423a = blVarA;
        bVar.f42425c = this.f29269c;
        bVar.f42426d.k((Set) obj);
        ar.r(bVar.f42423a, "Must set a lightweightExecutor");
        ar.r(bVar.f42424b, "Must set a backgroundExecutor");
        ar.r(bVar.f42425c, "Must set a cronetEngineProvider");
        return new d(bVar);
    }
}
