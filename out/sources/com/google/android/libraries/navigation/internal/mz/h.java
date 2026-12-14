package com.google.android.libraries.navigation.internal.mz;

import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29146d;

    public h(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f29143a = aVar;
        this.f29144b = aVar2;
        this.f29145c = aVar3;
        this.f29146d = aVar4;
    }

    public static bl c(an anVar, an anVar2, final com.google.android.libraries.navigation.internal.aff.a aVar, Object obj) {
        ((p) obj).a();
        an anVarA = anVar.a(anVar2);
        Objects.requireNonNull(aVar);
        bl blVar = (bl) ((com.google.android.libraries.navigation.internal.aff.a) anVarA.e(new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.mz.a
            @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
            public final Object a() {
                return (bl) aVar.a();
            }
        })).a();
        com.google.android.libraries.navigation.internal.ael.j.d(blVar);
        return blVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bl a() {
        return c((an) this.f29143a.a(), (an) ((com.google.android.libraries.navigation.internal.ael.g) this.f29144b).f18183a, this.f29145c, this.f29146d.a());
    }
}
