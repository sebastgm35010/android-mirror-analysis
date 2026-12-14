package com.google.android.libraries.navigation.internal.ge;

import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
final class w implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f24841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ad f24842b;

    public w(com.google.android.libraries.navigation.internal.hi.d dVar, ad adVar) {
        this.f24841a = dVar;
        this.f24842b = adVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ge.k
    public final int a() {
        return ((Integer) this.f24842b.a(new br() { // from class: com.google.android.libraries.navigation.internal.ge.s
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Integer.valueOf(this.f24837a.f24841a.a(x.f24845c, 0));
            }
        })).intValue();
    }

    @Override // com.google.android.libraries.navigation.internal.ge.k
    public final int b() {
        return ((Integer) this.f24842b.a(new br() { // from class: com.google.android.libraries.navigation.internal.ge.v
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Integer.valueOf(this.f24840a.f24841a.a(x.f24846d, 0));
            }
        })).intValue();
    }

    @Override // com.google.android.libraries.navigation.internal.ge.k
    public final String c() {
        return (String) this.f24842b.a(new br() { // from class: com.google.android.libraries.navigation.internal.ge.t
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f24838a.f24841a.i(x.f24843a, "");
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ge.k
    public final String d() {
        return (String) this.f24842b.a(new br() { // from class: com.google.android.libraries.navigation.internal.ge.u
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f24839a.f24841a.i(x.f24844b, "");
            }
        });
    }
}
