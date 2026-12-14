package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
final class ba extends bh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bb f39459b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(bb bbVar, bj bjVar, CharSequence charSequence) {
        super(bjVar, charSequence);
        this.f39459b = bbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.bh
    public final int b(int i7) {
        return i7 + this.f39459b.f39460a.length();
    }

    @Override // com.google.android.libraries.navigation.internal.ya.bh
    public final int c(int i7) {
        int length = this.f39466c.length();
        int length2 = this.f39459b.f39460a.length();
        int i8 = length - length2;
        while (i7 <= i8) {
            for (int i9 = 0; i9 < length2; i9++) {
                if (this.f39466c.charAt(i9 + i7) != this.f39459b.f39460a.charAt(i9)) {
                    i7++;
                }
            }
            return i7;
        }
        return -1;
    }
}
