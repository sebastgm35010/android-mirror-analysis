package com.google.android.libraries.navigation.internal.wz;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.xd.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f39127a;

    public a(InputStream inputStream, List list) {
        super(inputStream);
        this.f39127a = list;
        com.google.android.libraries.navigation.internal.xd.f.a(true, "Input was null", new Object[0]);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Iterator it = this.f39127a.iterator();
        while (it.hasNext()) {
            try {
                ((com.google.android.libraries.navigation.internal.xg.c) it.next()).close();
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i7 = ((FilterInputStream) this).in.read();
        if (i7 != -1) {
            Iterator it = this.f39127a.iterator();
            while (it.hasNext()) {
                ((com.google.android.libraries.navigation.internal.xg.c) it.next()).a();
            }
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.xd.c, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i7 = ((FilterInputStream) this).in.read(bArr);
        if (i7 != -1) {
            Iterator it = this.f39127a.iterator();
            while (it.hasNext()) {
                ((com.google.android.libraries.navigation.internal.xg.c) it.next()).a();
            }
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = ((FilterInputStream) this).in.read(bArr, i7, i8);
        if (i9 != -1) {
            Iterator it = this.f39127a.iterator();
            while (it.hasNext()) {
                ((com.google.android.libraries.navigation.internal.xg.c) it.next()).a();
            }
        }
        return i9;
    }
}
