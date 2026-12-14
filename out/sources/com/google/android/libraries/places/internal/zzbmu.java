package com.google.android.libraries.places.internal;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzbmu extends OutputStream {
    final /* synthetic */ zzbmw zza;

    /* synthetic */ zzbmu(zzbmw zzbmwVar, zzbmt zzbmtVar) {
        this.zza = zzbmwVar;
    }

    @Override // java.io.OutputStream
    public final void write(int i7) {
        this.zza.zzk(new byte[]{(byte) i7}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i8) {
        this.zza.zzk(bArr, i7, i8);
    }
}
