package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
public final class bc extends com.google.android.libraries.navigation.internal.ir.l {
    public bc(Class cls, ax axVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, axVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        ax axVar = (ax) this.f26733b;
        com.google.android.libraries.navigation.internal.p002do.ai aiVar = (com.google.android.libraries.navigation.internal.p002do.ai) aVar;
        if (aiVar.f()) {
            int i7 = az.f2552p;
            float f7 = aiVar.f22994b;
            long jC = axVar.f2548a.f2553b.c();
            Long lValueOf = Long.valueOf(jC);
            az azVar = axVar.f2548a;
            if (!azVar.f2557f.isEmpty()) {
                int i8 = 0;
                while (i8 < azVar.f2557f.size() && jC - ((Long) ((com.google.android.libraries.navigation.internal.ya.ao) azVar.f2557f.get(i8)).f39445b).longValue() >= az.f2550a) {
                    i8++;
                }
                azVar.f2557f.subList(0, i8).clear();
            }
            az azVar2 = axVar.f2548a;
            if (f7 <= azVar2.f2556e) {
                azVar2.f2557f.add(new com.google.android.libraries.navigation.internal.ya.ao(com.google.android.libraries.navigation.internal.eb.b.INDOOR, lValueOf));
            } else {
                azVar2.f2557f.add(new com.google.android.libraries.navigation.internal.ya.ao(com.google.android.libraries.navigation.internal.eb.b.OUTDOOR, lValueOf));
            }
        }
    }
}
