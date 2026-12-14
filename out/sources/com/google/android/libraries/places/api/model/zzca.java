package com.google.android.libraries.places.api.model;

import androidx.annotation.IntRange;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue.Builder
abstract class zzca {
    zzca() {
    }

    abstract zzca zza(@IntRange(from = 1, to = 31) int i7);

    abstract zzca zzb(@IntRange(from = 1, to = 12) int i7);

    abstract LocalDate zzd();
}
