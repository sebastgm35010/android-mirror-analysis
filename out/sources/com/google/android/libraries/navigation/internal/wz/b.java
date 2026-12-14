package com.google.android.libraries.navigation.internal.wz;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class b extends com.google.android.libraries.navigation.internal.xd.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f39128a;

    public b(OutputStream outputStream, List list) {
        super(outputStream);
        this.f39128a = list;
        com.google.android.libraries.navigation.internal.xd.f.a(true, "Output was null", new Object[0]);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Iterator it = this.f39128a.iterator();
        while (it.hasNext()) {
            try {
                ((com.google.android.libraries.navigation.internal.xg.d) it.next()).close();
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i7) throws IOException {
        ((FilterOutputStream) this).out.write(i7);
        Iterator it = this.f39128a.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.xg.d) it.next()).a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.xd.d, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        ((FilterOutputStream) this).out.write(bArr);
        for (com.google.android.libraries.navigation.internal.xg.d dVar : this.f39128a) {
            int length = bArr.length;
            dVar.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.xd.d, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i8) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i7, i8);
        Iterator it = this.f39128a.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.xg.d) it.next()).a();
        }
    }
}
