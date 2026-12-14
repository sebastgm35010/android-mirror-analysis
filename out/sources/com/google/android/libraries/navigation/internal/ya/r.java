package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
final class r extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f39542a = Integer.numberOfLeadingZeros(31);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final s f39543b = new r();

    public r() {
        super("CharMatcher.whitespace()");
    }

    @Override // com.google.android.libraries.navigation.internal.ya.s
    public final boolean b(char c7) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c7) >>> f39542a) == c7;
    }
}
