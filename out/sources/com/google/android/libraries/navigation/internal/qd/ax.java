package com.google.android.libraries.navigation.internal.qd;

/* JADX INFO: loaded from: classes4.dex */
final class ax implements com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f33343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bi f33344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.kb.d f33345c;

    public ax(bi biVar, String str) {
        this.f33343a = str;
        this.f33344b = biVar;
        this.f33345c = ((com.google.android.libraries.navigation.internal.kc.b) biVar.f33375b.a()).c();
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final synchronized void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
        try {
            if (kVar.o()) {
                if (this.f33344b.f33389p.get()) {
                    bi biVar = this.f33344b;
                    if (biVar.f33378e.s(this.f33343a)) {
                    }
                } else {
                    bi biVar2 = this.f33344b;
                    if (biVar2.f33378e.s(this.f33343a)) {
                    }
                    bi biVar3 = this.f33344b;
                    if (biVar3.f33379f.s(this.f33343a)) {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
