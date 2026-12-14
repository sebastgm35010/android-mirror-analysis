package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
final class be extends bh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bf f39463b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(bf bfVar, bj bjVar, CharSequence charSequence) {
        super(bjVar, charSequence);
        this.f39463b = bfVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.bh
    public final int b(int i7) {
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.bh
    public final int c(int i7) {
        int i8 = i7 + 2;
        if (i8 < this.f39466c.length()) {
            return i8;
        }
        return -1;
    }
}
