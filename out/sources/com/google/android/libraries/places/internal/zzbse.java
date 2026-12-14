package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
final class zzbse implements Runnable, zzbtq {
    final zzbtr zza;
    final /* synthetic */ zzbsf zzc;
    private final zzbsi zzd = new zzbsi(Level.FINE, zzbsf.class);
    boolean zzb = true;

    zzbse(zzbsf zzbsfVar, zzbtr zzbtrVar) {
        this.zzc = zzbsfVar;
        this.zza = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbdo zzbdoVarZzg;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.zza.zza(this)) {
            try {
                zzbsf zzbsfVar = this.zzc;
                if (zzbsfVar.zzK != null) {
                    zzbsfVar.zzK.zza();
                }
            } catch (Throwable th) {
                try {
                    this.zzc.zzaa(0, zzbtp.PROTOCOL_ERROR, zzbdo.zzo.zzg("error in frame handler").zzf(th));
                } catch (Throwable th2) {
                    try {
                        this.zza.close();
                    } catch (IOException e7) {
                        zzbsf.zzd.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e7);
                    } catch (RuntimeException e8) {
                        if (!"bio == null".equals(e8.getMessage())) {
                            throw e8;
                        }
                    }
                    this.zzc.zzl.zze();
                    Thread.currentThread().setName(name);
                    throw th2;
                }
            }
        }
        synchronized (this.zzc.zzo) {
            zzbdoVarZzg = this.zzc.zzz;
        }
        if (zzbdoVarZzg == null) {
            zzbdoVarZzg = zzbdo.zzp.zzg("End of stream or IOException");
        }
        this.zzc.zzaa(0, zzbtp.INTERNAL_ERROR, zzbdoVarZzg);
        try {
            this.zza.close();
        } catch (IOException e9) {
            zzbsf.zzd.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e9);
        } catch (RuntimeException e10) {
            if (!"bio == null".equals(e10.getMessage())) {
                throw e10;
            }
        }
        this.zzc.zzl.zze();
        Thread.currentThread().setName(name);
    }

    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zza(boolean z6, int i7, zzbwd zzbwdVar, int i8, int i9) throws IOException {
        this.zzd.zza(1, i7, ((zzbwl) zzbwdVar).zzb, i8, z6);
        zzbry zzbryVarZzr = this.zzc.zzr(i7);
        if (zzbryVarZzr != null) {
            long j7 = i8;
            zzbwdVar.zzD(j7);
            zzbwb zzbwbVar = new zzbwb();
            zzbwbVar.zzn(((zzbwl) zzbwdVar).zzb, j7);
            zzbryVarZzr.zzD().zzI();
            int i10 = zzbvr.zza;
            synchronized (this.zzc.zzo) {
                zzbryVarZzr.zzD().zzO(zzbwbVar, z6, i9 - i8);
            }
        } else {
            if (!this.zzc.zzU(i7)) {
                zzbsf zzbsfVar = this.zzc;
                zzbtp zzbtpVar = zzbtp.PROTOCOL_ERROR;
                zzbsfVar.zzaa(0, zzbtpVar, zzbsf.zzm(zzbtpVar).zzc("Received data for unknown stream: " + i7));
                return;
            }
            synchronized (this.zzc.zzo) {
                this.zzc.zzm.zzc(i7, zzbtp.STREAM_CLOSED);
            }
            zzbwdVar.zzF(i8);
        }
        this.zzc.zzw += i9;
        zzbsf zzbsfVar2 = this.zzc;
        if (zzbsfVar2.zzw >= zzbsfVar2.zzj * 0.5f) {
            synchronized (zzbsfVar2.zzo) {
                zzbsf zzbsfVar3 = this.zzc;
                zzbsfVar3.zzm.zzk(0, zzbsfVar3.zzw);
            }
            this.zzc.zzw = 0;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zzb(int i7, zzbtp zzbtpVar, zzbwf zzbwfVar) {
        this.zzd.zzb(1, i7, zzbtpVar, zzbwfVar);
        if (zzbtpVar == zzbtp.ENHANCE_YOUR_CALM) {
            String strZzf = zzbwfVar.zzf();
            zzbsf.zzd.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "goAway", String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, strZzf));
            if ("too_many_pings".equals(strZzf)) {
                ((zzbrs) this.zzc.zzL).zza.zza();
            }
        }
        zzbdo zzbdoVarZzc = zzbjb.zza(zzbtpVar.zzs).zzc("Received Goaway");
        if (zzbwfVar.zzc() > 0) {
            zzbdoVarZzc = zzbdoVarZzc.zzc(zzbwfVar.zzf());
        }
        this.zzc.zzaa(i7, null, zzbdoVarZzc);
    }

    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zzc(boolean z6, int i7, int i8) {
        zzbjh zzbjhVar;
        long j7 = (((long) i7) << 32) | (((long) i8) & 4294967295L);
        this.zzd.zzd(1, j7);
        if (!z6) {
            synchronized (this.zzc.zzo) {
                this.zzc.zzm.zzb(true, i7, i8);
            }
            return;
        }
        synchronized (this.zzc.zzo) {
            try {
                zzbsf zzbsfVar = this.zzc;
                zzbjhVar = null;
                if (zzbsfVar.zzB == null) {
                    zzbsf.zzd.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", "Received unexpected ping ack. No ping outstanding");
                } else if (zzbsfVar.zzB.zza() == j7) {
                    zzbsf zzbsfVar2 = this.zzc;
                    zzbjh zzbjhVar2 = zzbsfVar2.zzB;
                    zzbsfVar2.zzB = null;
                    zzbjhVar = zzbjhVar2;
                } else {
                    zzbsf.zzd.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(this.zzc.zzB.zza()), Long.valueOf(j7)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbjhVar != null) {
            zzbjhVar.zzc();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zzd(int i7, int i8, List list) throws IOException {
        this.zzd.zzf(1, i7, i8, list);
        synchronized (this.zzc.zzo) {
            this.zzc.zzm.zzc(i7, zzbtp.PROTOCOL_ERROR);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zze(int i7, zzbtp zzbtpVar) {
        boolean z6 = true;
        this.zzd.zzg(1, i7, zzbtpVar);
        zzbdo zzbdoVarZzc = zzbsf.zzm(zzbtpVar).zzc("Rst Stream");
        if (zzbdoVarZzc.zza() != zzbdj.CANCELLED && zzbdoVarZzc.zza() != zzbdj.DEADLINE_EXCEEDED) {
            z6 = false;
        }
        boolean z7 = z6;
        synchronized (this.zzc.zzo) {
            try {
                zzbry zzbryVar = (zzbry) this.zzc.zzr.get(Integer.valueOf(i7));
                if (zzbryVar != null) {
                    zzbryVar.zzD().zzI();
                    int i8 = zzbvr.zza;
                    this.zzc.zzP(i7, zzbdoVarZzc, zzbtpVar == zzbtp.REFUSED_STREAM ? zzbfs.REFUSED : zzbfs.PROCESSED, z7, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zzf(boolean z6, zzbue zzbueVar) {
        boolean zZzh;
        this.zzd.zzh(1, zzbueVar);
        synchronized (this.zzc.zzo) {
            try {
                if (zzbueVar.zzf(4)) {
                    this.zzc.zzH = zzbueVar.zza(4);
                }
                if (zzbueVar.zzf(7)) {
                    zZzh = this.zzc.zzn.zzh(zzbueVar.zza(7));
                } else {
                    zZzh = false;
                }
                if (this.zzb) {
                    zzbsf zzbsfVar = this.zzc;
                    zzbmk zzbmkVar = zzbsfVar.zzl;
                    zzaye zzayeVar = zzbsfVar.zzy;
                    zzbmkVar.zza(zzayeVar);
                    zzbsfVar.zzy = zzayeVar;
                    this.zzc.zzl.zzc();
                    this.zzb = false;
                }
                this.zzc.zzm.zza(zzbueVar);
                if (zZzh) {
                    this.zzc.zzn.zzg();
                }
                this.zzc.zzad();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x0050, please report this as an issue */
    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zzg(int i7, long j7) {
        boolean z6 = true;
        this.zzd.zzj(1, i7, j7);
        synchronized (this.zzc.zzo) {
            try {
                if (i7 == 0) {
                    this.zzc.zzn.zza(null, (int) j7);
                    return;
                }
                zzbry zzbryVar = (zzbry) this.zzc.zzr.get(Integer.valueOf(i7));
                if (zzbryVar == null) {
                    if (this.zzc.zzU(i7)) {
                    }
                    if (z6) {
                        zzbsf zzbsfVar = this.zzc;
                        zzbtp zzbtpVar = zzbtp.PROTOCOL_ERROR;
                        zzbsfVar.zzaa(0, zzbtpVar, zzbsf.zzm(zzbtpVar).zzc("Received window_update for unknown stream: " + i7));
                    }
                }
                this.zzc.zzn.zza(zzbryVar.zzD().zzH(), (int) j7);
                z6 = false;
                if (z6) {
                    zzbsf zzbsfVar2 = this.zzc;
                    zzbtp zzbtpVar2 = zzbtp.PROTOCOL_ERROR;
                    zzbsfVar2.zzaa(0, zzbtpVar2, zzbsf.zzm(zzbtpVar2).zzc("Received window_update for unknown stream: " + i7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbtq
    public final void zzh(boolean z6, boolean z7, int i7, int i8, List list, int i9) {
        boolean z8 = true;
        this.zzd.zzc(1, i7, list, z7);
        zzbdo zzbdoVarZzg = null;
        if (this.zzc.zzM != Integer.MAX_VALUE) {
            long jZzc = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                zzbtt zzbttVar = (zzbtt) list.get(i10);
                jZzc += (long) (zzbttVar.zzh.zzc() + 32 + zzbttVar.zzi.zzc());
            }
            int iMin = (int) Math.min(jZzc, 2147483647L);
            if (iMin > this.zzc.zzM) {
                zzbdo zzbdoVar = zzbdo.zzj;
                Locale locale = Locale.US;
                Object[] objArr = new Object[3];
                objArr[0] = true != z7 ? "header" : "trailer";
                objArr[1] = Integer.valueOf(this.zzc.zzM);
                objArr[2] = Integer.valueOf(iMin);
                zzbdoVarZzg = zzbdoVar.zzg(String.format(locale, "Response %s metadata larger than %d: %d", objArr));
            }
        }
        synchronized (this.zzc.zzo) {
            try {
                zzbry zzbryVar = (zzbry) this.zzc.zzr.get(Integer.valueOf(i7));
                if (zzbryVar == null) {
                    if (this.zzc.zzU(i7)) {
                        this.zzc.zzm.zzc(i7, zzbtp.STREAM_CLOSED);
                    }
                } else if (zzbdoVarZzg == null) {
                    zzbryVar.zzD().zzI();
                    int i11 = zzbvr.zza;
                    zzbryVar.zzD().zzP(list, z7);
                } else {
                    if (!z7) {
                        this.zzc.zzm.zzc(i7, zzbtp.CANCEL);
                    }
                    zzbryVar.zzD().zzj(zzbdoVarZzg, zzbfs.PROCESSED, false, new zzbcf());
                }
                z8 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            zzbsf zzbsfVar = this.zzc;
            zzbtp zzbtpVar = zzbtp.PROTOCOL_ERROR;
            zzbsfVar.zzaa(0, zzbtpVar, zzbsf.zzm(zzbtpVar).zzc("Received header for unknown stream: " + i7));
        }
    }
}
