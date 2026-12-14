package com.google.android.libraries.navigation.internal.yd;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends a {
    protected d() {
    }

    public static char[] d(char[] cArr, int i7, int i8) {
        if (i8 < 0) {
            throw new AssertionError("Cannot increase internal buffer any further");
        }
        char[] cArr2 = new char[i8];
        if (i7 > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i7);
        }
        return cArr2;
    }

    @Override // com.google.android.libraries.navigation.internal.yd.a
    public String a(String str) {
        throw null;
    }

    protected int b(CharSequence charSequence, int i7, int i8) {
        throw null;
    }

    protected abstract char[] c(int i7);
}
