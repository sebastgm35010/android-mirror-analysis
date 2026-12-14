package com.google.android.libraries.places.internal;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzmx extends zzlt {
    final CharSequence zzb;
    final zzma zzc;
    int zzd = 0;
    int zze = Integer.MAX_VALUE;

    protected zzmx(zzmy zzmyVar, CharSequence charSequence) {
        this.zzc = zzmyVar.zza;
        this.zzb = charSequence;
    }

    @Override // com.google.android.libraries.places.internal.zzlt
    @CheckForNull
    protected final /* bridge */ /* synthetic */ Object zza() {
        int iZzc;
        int i7 = this.zzd;
        while (true) {
            int i8 = this.zzd;
            if (i8 == -1) {
                zzb();
                return null;
            }
            int iZzd = zzd(i8);
            if (iZzd == -1) {
                iZzd = this.zzb.length();
                this.zzd = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zzd = iZzc;
            }
            if (iZzc != i7) {
                while (i7 < iZzd && this.zzc.zza(this.zzb.charAt(i7))) {
                    i7++;
                }
                while (iZzd > i7) {
                    int i9 = iZzd - 1;
                    if (!this.zzc.zza(this.zzb.charAt(i9))) {
                        break;
                    }
                    iZzd = i9;
                }
                int i10 = this.zze;
                if (i10 == 1) {
                    iZzd = this.zzb.length();
                    this.zzd = -1;
                    while (iZzd > i7) {
                        int i11 = iZzd - 1;
                        if (!this.zzc.zza(this.zzb.charAt(i11))) {
                            break;
                        }
                        iZzd = i11;
                    }
                } else {
                    this.zze = i10 - 1;
                }
                return this.zzb.subSequence(i7, iZzd).toString();
            }
            int i12 = iZzc + 1;
            this.zzd = i12;
            if (i12 > this.zzb.length()) {
                this.zzd = -1;
            }
        }
    }

    abstract int zzc(int i7);

    abstract int zzd(int i7);
}
