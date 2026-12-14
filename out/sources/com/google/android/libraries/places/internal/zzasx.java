package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzasx extends zzarz {
    private static final Logger zza = Logger.getLogger(zzasx.class.getName());
    private static final boolean zzb = zzawx.zzx();
    public static final /* synthetic */ int zzf = 0;
    zzasy zze;

    private zzasx() {
        throw null;
    }

    public static int zzA(String str) {
        int length;
        try {
            length = zzaxc.zzc(str);
        } catch (zzaxb unused) {
            length = str.getBytes(zzaud.zzb).length;
        }
        return zzB(length) + length;
    }

    public static int zzB(int i7) {
        return (352 - (Integer.numberOfLeadingZeros(i7) * 9)) >>> 6;
    }

    public static int zzC(long j7) {
        return (640 - (Long.numberOfLeadingZeros(j7) * 9)) >>> 6;
    }

    public static zzasx zzD(byte[] bArr, int i7, int i8) {
        return new zzast(bArr, i7, i8);
    }

    @Deprecated
    static int zzy(int i7, zzavf zzavfVar, zzavt zzavtVar) {
        int iZzB = zzB(i7 << 3);
        return iZzB + iZzB + ((zzart) zzavfVar).zzak(zzavtVar);
    }

    static int zzz(zzavf zzavfVar, zzavt zzavtVar) {
        int iZzak = ((zzart) zzavfVar).zzak(zzavtVar);
        return zzB(iZzak) + iZzak;
    }

    public final void zzE() {
        if (zzb() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zzF(String str, zzaxb zzaxbVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzaxbVar);
        byte[] bytes = str.getBytes(zzaud.zzb);
        try {
            int length = bytes.length;
            zzu(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e7) {
            throw new zzasu(e7);
        }
    }

    public abstract void zzJ() throws IOException;

    public abstract void zzK(byte b7) throws IOException;

    public abstract void zzL(int i7, boolean z6) throws IOException;

    public abstract void zzM(int i7, zzask zzaskVar) throws IOException;

    @Override // com.google.android.libraries.places.internal.zzarz
    public abstract void zza(byte[] bArr, int i7, int i8) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int i7, int i8) throws IOException;

    public abstract void zzi(int i7) throws IOException;

    public abstract void zzj(int i7, long j7) throws IOException;

    public abstract void zzk(long j7) throws IOException;

    public abstract void zzl(int i7, int i8) throws IOException;

    public abstract void zzm(int i7) throws IOException;

    abstract void zzn(int i7, zzavf zzavfVar, zzavt zzavtVar) throws IOException;

    public abstract void zzo(int i7, zzavf zzavfVar) throws IOException;

    public abstract void zzp(int i7, zzask zzaskVar) throws IOException;

    public abstract void zzq(int i7, String str) throws IOException;

    public abstract void zzs(int i7, int i8) throws IOException;

    public abstract void zzt(int i7, int i8) throws IOException;

    public abstract void zzu(int i7) throws IOException;

    public abstract void zzv(int i7, long j7) throws IOException;

    public abstract void zzw(long j7) throws IOException;

    /* synthetic */ zzasx(zzasw zzaswVar) {
    }
}
