package com.google.android.libraries.navigation.internal.aer;

import java.nio.charset.Charset;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public class bl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BitSet f18366b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18367a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18368c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c7 = '0'; c7 <= '9'; c7 = (char) (c7 + 1)) {
            bitSet.set(c7);
        }
        for (char c8 = 'a'; c8 <= 'z'; c8 = (char) (c8 + 1)) {
            bitSet.set(c8);
        }
        f18366b = bitSet;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[SYNTHETIC] */
    public bl(String str, boolean z6) {
        this.f18368c = str;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        com.google.android.libraries.navigation.internal.ya.ar.r(lowerCase, "name");
        com.google.android.libraries.navigation.internal.ya.ar.b(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals("connection")) {
            bo.f18369a.logp(Level.WARNING, "io.grpc.Metadata$Key", "validateName", "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        int i7 = 0;
        while (i7 < lowerCase.length()) {
            char cCharAt = lowerCase.charAt(i7);
            if (z6 && cCharAt == ':') {
                if (i7 == 0) {
                    i7 = 0;
                } else {
                    cCharAt = ':';
                    if (f18366b.get(cCharAt)) {
                        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.ya.bq.a("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                    }
                }
            } else if (f18366b.get(cCharAt)) {
                throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.ya.bq.a("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
            }
            i7++;
        }
        this.f18367a = lowerCase;
        Charset charset = com.google.android.libraries.navigation.internal.ya.t.f39544a;
    }

    public static void a(String str, bj bjVar) {
        new bi(str, bjVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f18367a.equals(((bl) obj).f18367a);
    }

    public final int hashCode() {
        return this.f18367a.hashCode();
    }

    public final String toString() {
        return "Key{name='" + this.f18367a + "'}";
    }
}
