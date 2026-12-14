package com.google.android.libraries.navigation.internal.yo;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class e extends ByteArrayOutputStream {
    public e(int i7) {
        super(i7);
    }

    final int a() {
        return ((ByteArrayOutputStream) this).count;
    }

    final byte[] b() {
        return ((ByteArrayOutputStream) this).buf;
    }
}
