package com.google.android.libraries.navigation.internal.aak;

/* JADX INFO: loaded from: classes4.dex */
public final class av implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7293h;

    public av(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8) {
        this.f7286a = aVar;
        this.f7287b = aVar2;
        this.f7288c = aVar3;
        this.f7289d = aVar4;
        this.f7290e = aVar5;
        this.f7291f = aVar6;
        this.f7292g = aVar7;
        this.f7293h = aVar8;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.pc.f fVar = (com.google.android.libraries.navigation.internal.pc.f) this.f7286a.a();
        com.google.android.libraries.navigation.internal.aaf.be beVar = (com.google.android.libraries.navigation.internal.aaf.be) ((com.google.android.libraries.navigation.internal.ael.g) this.f7287b).f18183a;
        com.google.android.libraries.navigation.internal.ov.j jVar = (com.google.android.libraries.navigation.internal.ov.j) ((com.google.android.libraries.navigation.internal.ael.g) this.f7288c).f18183a;
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) ((com.google.android.libraries.navigation.internal.ael.g) this.f7289d).f18183a;
        String str = (String) ((com.google.android.libraries.navigation.internal.ael.g) this.f7290e).f18183a;
        Integer num = (Integer) ((com.google.android.libraries.navigation.internal.ael.g) this.f7291f).f18183a;
        boolean zBooleanValue = ((Boolean) ((com.google.android.libraries.navigation.internal.ael.g) this.f7292g).f18183a).booleanValue();
        boolean zBooleanValue2 = ((Boolean) ((com.google.android.libraries.navigation.internal.ael.g) this.f7293h).f18183a).booleanValue();
        com.google.android.libraries.navigation.internal.np.l lVarG = com.google.android.libraries.navigation.internal.np.m.g();
        if (zBooleanValue2) {
            lVarG.c();
        }
        com.google.android.libraries.navigation.internal.pc.e eVarA = fVar.a();
        eVarA.f31157a = beVar.i();
        eVarA.f31158b = lVarG.b();
        eVarA.f31159c = com.google.android.libraries.navigation.internal.ph.c.PHONES_AND_TABLETS;
        eVarA.f31161e = jVar;
        eVarA.f31163g = str;
        eVarA.f31162f = zBooleanValue;
        if (num != null) {
            eVarA.f31164h = num;
        }
        final com.google.android.libraries.navigation.internal.rk.l lVar = (com.google.android.libraries.navigation.internal.rk.l) anVar.f();
        if (lVar != null) {
            eVarA.f31160d = new com.google.android.libraries.navigation.internal.nx.c() { // from class: com.google.android.libraries.navigation.internal.aak.aq
                @Override // com.google.android.libraries.navigation.internal.nx.c
                public final com.google.android.libraries.navigation.internal.ov.l a(com.google.android.libraries.navigation.internal.oq.s sVar) {
                    return com.google.android.libraries.navigation.internal.rk.l.a(sVar);
                }
            };
        }
        com.google.android.libraries.navigation.internal.nx.b bVarA = eVarA.a();
        com.google.android.libraries.navigation.internal.ael.j.d(bVarA);
        return bVarA;
    }
}
