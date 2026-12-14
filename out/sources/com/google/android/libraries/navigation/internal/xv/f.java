package com.google.android.libraries.navigation.internal.xv;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ze.bh;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f39411a = new f();

    private f() {
    }

    public static final f b(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
        return f39411a;
    }

    @Override // com.google.android.libraries.navigation.internal.xv.a
    public final bh a(bh bhVar) {
        return bhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.ah, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Trace.endSection();
    }

    public final String toString() {
        return "NonTikTokGmmSpan";
    }
}
