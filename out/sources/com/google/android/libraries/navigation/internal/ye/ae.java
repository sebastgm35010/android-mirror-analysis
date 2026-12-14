package com.google.android.libraries.navigation.internal.ye;

/* JADX INFO: loaded from: classes4.dex */
final class ae extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f40249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ah f40250b;

    public ae(ah ahVar, ah ahVar2) {
        this.f40249a = ahVar;
        this.f40250b = ahVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.ah
    public final void a() {
        try {
            this.f40249a.a();
        } finally {
            this.f40250b.a();
        }
    }
}
