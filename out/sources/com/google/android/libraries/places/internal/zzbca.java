package com.google.android.libraries.places.internal;

import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public abstract class zzbca {
    private static final BitSet zza;
    private final String zzb;
    private final String zzc;
    private final byte[] zzd;
    private final Object zze;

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
        zza = bitSet;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[SYNTHETIC] */
    /* synthetic */ zzbca(String str, boolean z6, Object obj, zzbbz zzbbzVar) {
        this.zzb = str;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        zzmt.zzc(lowerCase, "name");
        zzmt.zzf(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals("connection")) {
            zzbcf.zzd.logp(Level.WARNING, "io.grpc.Metadata$Key", "validateName", "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        int i7 = 0;
        while (i7 < lowerCase.length()) {
            char cCharAt = lowerCase.charAt(i7);
            if (z6 && cCharAt == ':') {
                if (i7 == 0) {
                    i7 = 0;
                } else {
                    cCharAt = ':';
                    if (zza.get(cCharAt)) {
                        throw new IllegalArgumentException(zznb.zzb("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                    }
                }
            } else if (zza.get(cCharAt)) {
                throw new IllegalArgumentException(zznb.zzb("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
            }
            i7++;
        }
        this.zzc = lowerCase;
        this.zzd = lowerCase.getBytes(zzmb.zza);
        this.zze = obj;
    }

    public static zzbca zzc(String str, zzbbx zzbbxVar) {
        return new zzbbw(str, false, zzbbxVar, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.zzc.equals(((zzbca) obj).zzc);
    }

    public final int hashCode() {
        return this.zzc.hashCode();
    }

    public final String toString() {
        return "Key{name='" + this.zzc + "'}";
    }

    abstract Object zza(byte[] bArr);

    abstract byte[] zzb(Object obj);

    public final String zzd() {
        return this.zzc;
    }

    final byte[] zze() {
        return this.zzd;
    }
}
