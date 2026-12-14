package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s implements as {
    protected s() {
    }

    public static s e(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return p.f39539a;
        }
        if (length != 1) {
            return length != 2 ? new h(charSequence) : new n(charSequence.charAt(0), charSequence.charAt(1));
        }
        return new m(charSequence.charAt(0));
    }

    public static String f(char c7) {
        int i7 = 0;
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        int i8 = c7;
        while (i7 < 4) {
            cArr[5 - i7] = "0123456789ABCDEF".charAt(i8 & 15);
            i7++;
            i8 >>= 4;
        }
        return String.copyValueOf(cArr);
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    @Deprecated
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return b(((Character) obj).charValue());
    }

    public abstract boolean b(char c7);

    public s c(s sVar) {
        return new q(this, sVar);
    }

    public int d(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        ar.u(i7, length);
        while (i7 < length) {
            if (b(charSequence.charAt(i7))) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public final String g(CharSequence charSequence) {
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                return "";
            }
        } while (b(charSequence.charAt(length)));
        return charSequence.subSequence(0, length + 1).toString();
    }

    public final boolean h(CharSequence charSequence) {
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (b(charSequence.charAt(length)));
        return false;
    }
}
