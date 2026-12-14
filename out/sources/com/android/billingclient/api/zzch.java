package com.android.billingclient.api;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzib;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzil;
import com.google.android.gms.internal.play_billing.zzjo;
import com.google.android.gms.internal.play_billing.zzjs;

/* JADX INFO: loaded from: classes.dex */
interface zzch {
    public static final /* synthetic */ int zza = 0;

    static {
        com.google.android.gms.internal.play_billing.zzbw.zzc("com.android.vending.billing.PURCHASES_UPDATED", zzil.PURCHASES_UPDATED_ACTION, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", zzil.LOCAL_PURCHASES_UPDATED_ACTION, "com.android.vending.billing.ALTERNATIVE_BILLING", zzil.ALTERNATIVE_BILLING_ACTION);
    }

    void zza(zzhx zzhxVar);

    void zzb(@Nullable zzhx zzhxVar, int i7);

    void zzc(zzhx zzhxVar, int i7, long j7);

    void zzd(zzhx zzhxVar, long j7, boolean z6);

    void zze(zzhx zzhxVar, int i7, long j7, boolean z6);

    void zzf(@Nullable zzib zzibVar);

    void zzg(@Nullable zzib zzibVar, int i7);

    void zzh(zzib zzibVar, long j7, boolean z6);

    void zzi(zzij zzijVar);

    void zzj(zzjo zzjoVar);

    void zzk(@Nullable zzjs zzjsVar);
}
