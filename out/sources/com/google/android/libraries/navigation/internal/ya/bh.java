package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
abstract class bh extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final CharSequence f39466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final s f39467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f39468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f39469f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f39470g = Integer.MAX_VALUE;

    protected bh(bj bjVar, CharSequence charSequence) {
        this.f39467d = bjVar.f39471a;
        this.f39468e = bjVar.f39472b;
        this.f39466c = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.b
    protected final /* bridge */ /* synthetic */ Object a() {
        int iB;
        int i7 = this.f39469f;
        while (true) {
            int i8 = this.f39469f;
            if (i8 == -1) {
                this.f39457a = 3;
                return null;
            }
            int iC = c(i8);
            if (iC == -1) {
                iC = this.f39466c.length();
                this.f39469f = -1;
                iB = -1;
            } else {
                iB = b(iC);
                this.f39469f = iB;
            }
            if (iB == i7) {
                int i9 = iB + 1;
                this.f39469f = i9;
                if (i9 > this.f39466c.length()) {
                    this.f39469f = -1;
                }
            } else {
                while (i7 < iC && this.f39467d.b(this.f39466c.charAt(i7))) {
                    i7++;
                }
                while (iC > i7) {
                    int i10 = iC - 1;
                    if (!this.f39467d.b(this.f39466c.charAt(i10))) {
                        break;
                    }
                    iC = i10;
                }
                if (!this.f39468e || i7 != iC) {
                    int i11 = this.f39470g;
                    if (i11 == 1) {
                        iC = this.f39466c.length();
                        this.f39469f = -1;
                        while (iC > i7) {
                            int i12 = iC - 1;
                            if (!this.f39467d.b(this.f39466c.charAt(i12))) {
                                break;
                            }
                            iC = i12;
                        }
                    } else {
                        this.f39470g = i11 - 1;
                    }
                    return this.f39466c.subSequence(i7, iC).toString();
                }
                i7 = this.f39469f;
            }
        }
    }

    public abstract int b(int i7);

    public abstract int c(int i7);
}
