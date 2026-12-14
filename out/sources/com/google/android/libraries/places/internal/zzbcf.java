package com.google.android.libraries.places.internal;

import io.grpc.Metadata;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.NotThreadSafe;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public final class zzbcf {
    private Object[] zze;
    private int zzf;
    private static final Logger zzd = Logger.getLogger(zzbcf.class.getName());
    public static final zzbby zza = new zzbbt();
    public static final zzbbx zzb = new zzbbu();
    static final zzsi zzc = zzsi.zzj().zzf();

    public zzbcf() {
    }

    zzbcf(int i7, Object[] objArr) {
        this.zzf = i7;
        this.zze = objArr;
    }

    private final int zzh() {
        Object[] objArr = this.zze;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private final Object zzi(int i7) {
        return this.zze[i7 + i7 + 1];
    }

    private final void zzj(int i7) {
        Object[] objArr = new Object[i7];
        if (!zzk()) {
            Object[] objArr2 = this.zze;
            int i8 = this.zzf;
            System.arraycopy(objArr2, 0, objArr, 0, i8 + i8);
        }
        this.zze = objArr;
    }

    private final boolean zzk() {
        return this.zzf == 0;
    }

    private final byte[] zzl(int i7) {
        return (byte[]) this.zze[i7 + i7];
    }

    private final byte[] zzm(int i7) {
        Object objZzi = zzi(i7);
        if (objZzi instanceof byte[]) {
            return (byte[]) objZzi;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i7 = 0; i7 < this.zzf; i7++) {
            if (i7 != 0) {
                sb.append(',');
            }
            byte[] bArrZzl = zzl(i7);
            Charset charset = zzmb.zza;
            String str = new String(bArrZzl, charset);
            sb.append(str);
            sb.append('=');
            if (str.endsWith(Metadata.BINARY_HEADER_SUFFIX)) {
                zzsi zzsiVar = zzc;
                byte[] bArrZzm = zzm(i7);
                sb.append(zzsiVar.zzk(bArrZzm, 0, bArrZzm.length));
            } else {
                sb.append(new String(zzm(i7), charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    final int zza() {
        return this.zzf;
    }

    @Nullable
    public final Object zzb(zzbca zzbcaVar) {
        int i7 = this.zzf;
        do {
            i7--;
            if (i7 < 0) {
                return null;
            }
        } while (!Arrays.equals(zzbcaVar.zze(), zzl(i7)));
        Object objZzi = zzi(i7);
        if (objZzi instanceof byte[]) {
            return zzbcaVar.zza((byte[]) objZzi);
        }
        throw null;
    }

    public final void zzd(zzbca zzbcaVar) {
        if (zzk()) {
            return;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int i9 = this.zzf;
            if (i7 >= i9) {
                Arrays.fill(this.zze, i8 + i8, i9 + i9, (Object) null);
                this.zzf = i8;
                return;
            }
            if (!Arrays.equals(zzbcaVar.zze(), zzl(i7))) {
                int i10 = i8 + i8;
                this.zze[i10] = zzl(i7);
                Object objZzi = zzi(i7);
                if (this.zze instanceof byte[][]) {
                    zzj(zzh());
                }
                this.zze[i10 + 1] = objZzi;
                i8++;
            }
            i7++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void zze(zzbcf zzbcfVar) {
        if (zzbcfVar.zzk()) {
            return;
        }
        int iZzh = zzh();
        int i7 = this.zzf;
        int i8 = i7 + i7;
        int i9 = iZzh - i8;
        if (zzk()) {
            int i10 = zzbcfVar.zzf;
            zzj(i8 + i10 + i10);
        } else {
            int i11 = zzbcfVar.zzf;
            if (i9 < i11 + i11) {
                int i12 = zzbcfVar.zzf;
                zzj(i8 + i12 + i12);
            }
        }
        Object[] objArr = zzbcfVar.zze;
        Object[] objArr2 = this.zze;
        int i13 = this.zzf;
        int i14 = zzbcfVar.zzf;
        System.arraycopy(objArr, 0, objArr2, i13 + i13, i14 + i14);
        this.zzf += zzbcfVar.zzf;
    }

    public final void zzf(zzbca zzbcaVar, Object obj) {
        zzmt.zzc(zzbcaVar, "key");
        zzmt.zzc(obj, EasyDriveProp.VALUE);
        int i7 = this.zzf;
        int i8 = i7 + i7;
        if (i8 == 0 || i8 == zzh()) {
            zzj(Math.max(i8 + i8, 8));
        }
        int i9 = this.zzf;
        this.zze[i9 + i9] = zzbcaVar.zze();
        int i10 = this.zzf;
        this.zze[i10 + i10 + 1] = zzbcaVar.zzb(obj);
        this.zzf++;
    }

    @Nullable
    final byte[][] zzg() {
        int i7 = this.zzf;
        int i8 = i7 + i7;
        byte[][] bArr = new byte[i8][];
        Object[] objArr = this.zze;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i8);
        } else {
            for (int i9 = 0; i9 < this.zzf; i9++) {
                int i10 = i9 + i9;
                bArr[i10] = zzl(i9);
                bArr[i10 + 1] = zzm(i9);
            }
        }
        return bArr;
    }
}
