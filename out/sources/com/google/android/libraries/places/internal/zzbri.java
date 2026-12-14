package com.google.android.libraries.places.internal;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
final class zzbri implements zzbwq {
    private final zzbqe zzc;
    private final zzbrj zzd;

    @Nullable
    private zzbwq zzh;

    @Nullable
    private Socket zzi;
    private boolean zzj;
    private int zzk;

    @GuardedBy("lock")
    private int zzl;
    private final Object zza = new Object();
    private final zzbwb zzb = new zzbwb();

    @GuardedBy("lock")
    private boolean zze = false;

    @GuardedBy("lock")
    private boolean zzf = false;
    private boolean zzg = false;

    private zzbri(zzbqe zzbqeVar, zzbrj zzbrjVar, int i7) {
        zzmt.zzc(zzbqeVar, "executor");
        this.zzc = zzbqeVar;
        this.zzd = zzbrjVar;
    }

    static zzbri zzc(zzbqe zzbqeVar, zzbrj zzbrjVar, int i7) {
        return new zzbri(zzbqeVar, zzbrjVar, 10000);
    }

    @Override // com.google.android.libraries.places.internal.zzbwq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.zzg) {
            return;
        }
        this.zzg = true;
        this.zzc.execute(new zzbre(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbwq, java.io.Flushable
    public final void flush() throws IOException {
        if (this.zzg) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        int i7 = zzbvr.zza;
        synchronized (this.zza) {
            try {
                if (this.zzf) {
                    return;
                }
                this.zzf = true;
                this.zzc.execute(new zzbrd(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void zzm(zzbwq zzbwqVar, Socket socket) {
        zzmt.zzp(this.zzh == null, "AsyncSink's becomeConnected should only be called once.");
        this.zzh = zzbwqVar;
        zzmt.zzc(socket, "socket");
        this.zzi = socket;
    }

    @Override // com.google.android.libraries.places.internal.zzbwq
    public final void zzn(zzbwb zzbwbVar, long j7) throws IOException {
        if (this.zzg) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        int i7 = zzbvr.zza;
        synchronized (this.zza) {
            try {
                this.zzb.zzn(zzbwbVar, j7);
                int i8 = this.zzl + this.zzk;
                this.zzl = i8;
                boolean z6 = false;
                this.zzk = 0;
                if (this.zzj || i8 <= 10000) {
                    if (!this.zze && !this.zzf && this.zzb.zzf() > 0) {
                        this.zze = true;
                    }
                    return;
                }
                this.zzj = true;
                z6 = true;
                if (!z6) {
                    this.zzc.execute(new zzbrc(this));
                    return;
                }
                try {
                    this.zzi.close();
                } catch (IOException e7) {
                    this.zzd.zzb(e7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
