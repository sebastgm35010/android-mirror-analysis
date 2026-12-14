package com.google.android.libraries.places.internal;

import io.grpc.Metadata;

/* JADX INFO: loaded from: classes3.dex */
final class zzbcd extends zzbca {
    private final zzbce zza;

    /* synthetic */ zzbcd(String str, boolean z6, zzbce zzbceVar, zzbcc zzbccVar) {
        super(str, z6, zzbceVar, null);
        zzmt.zzl(!str.endsWith(Metadata.BINARY_HEADER_SUFFIX), "ASCII header is named %s.  Only binary headers may end with %s", str, Metadata.BINARY_HEADER_SUFFIX);
        zzmt.zzc(zzbceVar, "marshaller");
        this.zza = zzbceVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbca
    final Object zza(byte[] bArr) {
        return this.zza.zza(bArr);
    }

    @Override // com.google.android.libraries.places.internal.zzbca
    final byte[] zzb(Object obj) {
        byte[] bArrZzb = this.zza.zzb(obj);
        zzmt.zzc(bArrZzb, "null marshaller.toAsciiString()");
        return bArrZzb;
    }
}
