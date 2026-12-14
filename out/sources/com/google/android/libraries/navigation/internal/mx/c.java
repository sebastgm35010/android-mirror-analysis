package com.google.android.libraries.navigation.internal.mx;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aee.w;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.kq.h;
import com.google.android.libraries.navigation.internal.we.m;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29120d;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f29117a = aVar;
        this.f29118b = aVar2;
        this.f29119c = aVar3;
        this.f29120d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) ((g) this.f29117a).f18183a;
        com.google.android.libraries.navigation.internal.kr.b bVar = (com.google.android.libraries.navigation.internal.kr.b) this.f29118b.a();
        Object obj = ((g) this.f29120d).f18183a;
        w wVarB = m.b();
        if (((Boolean) ((an) obj).e(Boolean.FALSE)).booleanValue()) {
            h hVarB = bVar.b(context, wVarB.f16284l);
            hVarB.f27751f = b.f29116a;
            return hVarB.c();
        }
        h hVarA = bVar.a(context, wVarB.f16284l);
        hVarA.f27751f = b.f29116a;
        return hVarA.c();
    }
}
