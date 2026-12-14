package com.google.android.libraries.places.internal;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
final class zzbua implements zzbts {
    private final zzbwc zza;
    private final zzbwb zzb;
    private final zzbtv zzc;
    private int zzd;
    private boolean zze;

    zzbua(zzbwc zzbwcVar, boolean z6) {
        this.zza = zzbwcVar;
        zzbwb zzbwbVar = new zzbwb();
        this.zzb = zzbwbVar;
        this.zzc = new zzbtv(4096, false, zzbwbVar);
        this.zzd = 16384;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.zze = true;
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zza(zzbue zzbueVar) throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        this.zzd = zzbueVar.zzc(this.zzd);
        zzl(0, 0, (byte) 4, (byte) 1);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzb(boolean z6, int i7, int i8) throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        zzl(0, 8, (byte) 6, z6 ? (byte) 1 : (byte) 0);
        this.zza.zzw(i7);
        this.zza.zzw(i8);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzc(int i7, zzbtp zzbtpVar) throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        if (zzbtpVar.zzs == -1) {
            throw new IllegalArgumentException();
        }
        zzl(i7, 4, (byte) 3, (byte) 0);
        this.zza.zzw(zzbtpVar.zzs);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zze() throws IOException {
        try {
            if (this.zze) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            Logger logger = zzbub.zza;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                zzbub.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Writer", "connectionPreface", String.format(">> CONNECTION %s", zzbub.zzb.zze()));
            }
            zzbwc zzbwcVar = this.zza;
            byte[] source = zzbub.zzb.zzp();
            Intrinsics.j(source, "source");
            if (((zzbwk) zzbwcVar).zzc) {
                throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            zzbwb zzbwbVar = ((zzbwk) zzbwcVar).zzb;
            Intrinsics.j(source, "source");
            zzbwbVar.zzl(source, 0, source.length);
            ((zzbwk) zzbwcVar).zza();
            this.zza.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzf(boolean z6, int i7, zzbwb zzbwbVar, int i8) throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        zzl(i7, i8, (byte) 0, z6 ? (byte) 1 : (byte) 0);
        if (i8 > 0) {
            this.zza.zzn(zzbwbVar, i8);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzg() throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzh(int i7, zzbtp zzbtpVar, byte[] bArr) throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        if (zzbtpVar.zzs == -1) {
            throw zzbub.zzf("errorCode.httpCode == -1", new Object[0]);
        }
        zzl(0, 8, (byte) 7, (byte) 0);
        this.zza.zzw(0);
        this.zza.zzw(zzbtpVar.zzs);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzi(zzbue zzbueVar) throws IOException {
        int i7;
        try {
            if (this.zze) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            int i8 = 0;
            zzl(0, zzbueVar.zzd() * 6, (byte) 4, (byte) 0);
            while (i8 < 10) {
                if (zzbueVar.zzf(i8)) {
                    if (i8 == 4) {
                        int i9 = i8;
                        i8 = 3;
                        i7 = i9;
                    } else {
                        i7 = 7;
                        if (i8 == 7) {
                            i8 = 4;
                        } else {
                            i7 = i8;
                        }
                    }
                    zzbwc zzbwcVar = this.zza;
                    if (((zzbwk) zzbwcVar).zzc) {
                        throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
                    }
                    ((zzbwk) zzbwcVar).zzb.zzq(i8);
                    ((zzbwk) zzbwcVar).zza();
                    this.zza.zzw(zzbueVar.zza(i7));
                    i8 = i7;
                }
                i8++;
            }
            this.zza.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzj(boolean z6, boolean z7, int i7, int i8, List list) throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        this.zzc.zzb(list);
        long jZzg = this.zzb.zzg();
        int iMin = (int) Math.min(this.zzd, jZzg);
        long j7 = iMin;
        zzl(i7, iMin, (byte) 1, jZzg == j7 ? (byte) 4 : (byte) 0);
        this.zza.zzn(this.zzb, j7);
        if (jZzg > j7) {
            long j8 = jZzg - j7;
            while (j8 > 0) {
                int iMin2 = (int) Math.min(this.zzd, j8);
                long j9 = iMin2;
                j8 -= j9;
                zzl(i7, iMin2, (byte) 9, j8 == 0 ? (byte) 4 : (byte) 0);
                this.zza.zzn(this.zzb, j9);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbts
    public final synchronized void zzk(int i7, long j7) throws IOException {
        if (this.zze) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        if (j7 == 0) {
            throw zzbub.zzf("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", new Object[]{0L});
        }
        zzl(i7, 4, (byte) 8, (byte) 0);
        this.zza.zzw((int) j7);
        this.zza.flush();
    }

    final void zzl(int i7, int i8, byte b7, byte b8) throws IOException {
        Logger logger = zzbub.zza;
        Level level = Level.FINE;
        if (logger.isLoggable(level)) {
            zzbub.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Writer", "frameHeader", zzbty.zza(false, i7, i8, b7, b8));
        }
        int i9 = this.zzd;
        if (i8 > i9) {
            throw zzbub.zzf("FRAME_SIZE_ERROR length > %d: %d", new Object[]{Integer.valueOf(i9), Integer.valueOf(i8)});
        }
        if ((Integer.MIN_VALUE & i7) != 0) {
            throw zzbub.zzf("reserved bit set: %s", new Object[]{Integer.valueOf(i7)});
        }
        zzbwc zzbwcVar = this.zza;
        zzbwcVar.zzv((i8 >>> 16) & 255);
        zzbwcVar.zzv((i8 >>> 8) & 255);
        zzbwcVar.zzv(i8 & 255);
        this.zza.zzv(b7);
        this.zza.zzv(b8);
        this.zza.zzw(i7 & Integer.MAX_VALUE);
    }
}
