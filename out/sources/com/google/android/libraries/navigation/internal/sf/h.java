package com.google.android.libraries.navigation.internal.sf;

import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35358e;

    public h(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f35354a = aVar;
        this.f35355b = aVar2;
        this.f35356c = aVar3;
        this.f35357d = aVar4;
        this.f35358e = aVar5;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.ru.b a() {
        ((com.google.android.libraries.navigation.internal.mz.g) this.f35354a).a();
        Set set = (Set) ((com.google.android.libraries.navigation.internal.ael.g) this.f35356c).f18183a;
        er erVarA = ((f) this.f35357d).a();
        com.google.android.libraries.navigation.internal.ry.a aVar = (com.google.android.libraries.navigation.internal.ry.a) this.f35358e.a();
        em emVar = new em();
        emVar.j(erVarA);
        emVar.j(set);
        emVar.h(aVar);
        return new t(emVar.g());
    }
}
