package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
final class bc extends bh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f39461b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(bj bjVar, CharSequence charSequence, u uVar) {
        super(bjVar, charSequence);
        this.f39461b = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.bh
    public final int b(int i7) {
        return ((ac) this.f39461b).f39429a.end();
    }

    @Override // com.google.android.libraries.navigation.internal.ya.bh
    public final int c(int i7) {
        if (((ac) this.f39461b).f39429a.find(i7)) {
            return ((ac) this.f39461b).f39429a.start();
        }
        return -1;
    }
}
