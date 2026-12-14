package com.google.android.libraries.places.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbnv extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void zzb();

    void zzc();

    boolean zzd();

    int zze();

    int zzf();

    zzbnv zzg(int i7);

    void zzi(ByteBuffer byteBuffer);

    void zzj(OutputStream outputStream, int i7) throws IOException;

    void zzk(byte[] bArr, int i7, int i8);

    void zzl(int i7);
}
