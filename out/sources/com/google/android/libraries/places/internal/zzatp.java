package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzatp extends zzarv {
    private final zzatu zza;

    public zzatp(zzatu zzatuVar) {
        this.zza = zzatuVar;
    }

    @Override // com.google.android.libraries.places.internal.zzavn
    public final /* synthetic */ Object zzb(zzasq zzasqVar, zzatf zzatfVar) throws zzauf {
        int i7 = zzatu.zzd;
        zzatu zzatuVarZzat = this.zza.zzat();
        try {
            zzavt zzavtVarZzb = zzavp.zza().zzb(zzatuVarZzat.getClass());
            zzavtVarZzb.zzf(zzatuVarZzat, zzasr.zzq(zzasqVar), zzatfVar);
            zzavtVarZzb.zzd(zzatuVarZzat);
            return zzatuVarZzat;
        } catch (zzauf e7) {
            e = e7;
            if (e.zzl()) {
                e = new zzauf(e);
            }
            e.zzh(zzatuVarZzat);
            throw e;
        } catch (zzawm e8) {
            zzauf zzaufVarZza = e8.zza();
            zzaufVarZza.zzh(zzatuVarZzat);
            throw zzaufVarZza;
        } catch (IOException e9) {
            if (e9.getCause() instanceof zzauf) {
                throw ((zzauf) e9.getCause());
            }
            zzauf zzaufVar = new zzauf(e9);
            zzaufVar.zzh(zzatuVarZzat);
            throw zzaufVar;
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof zzauf) {
                throw ((zzauf) e10.getCause());
            }
            throw e10;
        }
    }
}
