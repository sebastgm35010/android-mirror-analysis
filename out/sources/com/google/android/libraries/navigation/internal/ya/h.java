package com.google.android.libraries.navigation.internal.ya;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class h extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f39530a;

    public h(CharSequence charSequence) {
        char[] charArray = charSequence.toString().toCharArray();
        this.f39530a = charArray;
        Arrays.sort(charArray);
    }

    @Override // com.google.android.libraries.navigation.internal.ya.s
    public final boolean b(char c7) {
        return Arrays.binarySearch(this.f39530a, c7) >= 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
        for (char c7 : this.f39530a) {
            sb.append(s.f(c7));
        }
        sb.append("\")");
        return sb.toString();
    }
}
