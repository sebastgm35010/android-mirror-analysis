package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbnd {
    private List zza;
    private int zzb;
    private int zzc;

    public zzbnd(List list) {
        this.zza = list == null ? Collections.emptyList() : list;
    }

    public final int zza() {
        List list = this.zza;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final zzaye zzb() {
        if (zzg()) {
            return ((zzazs) this.zza.get(this.zzb)).zza();
        }
        throw new IllegalStateException("Index is off the end of the address group list");
    }

    public final SocketAddress zzc() {
        if (zzg()) {
            return (SocketAddress) ((zzazs) this.zza.get(this.zzb)).zzb().get(this.zzc);
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final void zzd() {
        this.zzb = 0;
        this.zzc = 0;
    }

    public final void zze(zznx zznxVar) {
        List listEmptyList = zznxVar;
        if (zznxVar == null) {
            listEmptyList = Collections.emptyList();
        }
        this.zza = listEmptyList;
        zzd();
    }

    public final boolean zzf() {
        if (!zzg()) {
            return false;
        }
        zzazs zzazsVar = (zzazs) this.zza.get(this.zzb);
        int i7 = this.zzc + 1;
        this.zzc = i7;
        if (i7 < zzazsVar.zzb().size()) {
            return true;
        }
        int i8 = this.zzb + 1;
        this.zzb = i8;
        this.zzc = 0;
        return i8 < this.zza.size();
    }

    public final boolean zzg() {
        return this.zzb < this.zza.size();
    }

    public final boolean zzh(SocketAddress socketAddress) {
        for (int i7 = 0; i7 < this.zza.size(); i7++) {
            int iIndexOf = ((zzazs) this.zza.get(i7)).zzb().indexOf(socketAddress);
            if (iIndexOf != -1) {
                this.zzb = i7;
                this.zzc = iIndexOf;
                return true;
            }
        }
        return false;
    }
}
