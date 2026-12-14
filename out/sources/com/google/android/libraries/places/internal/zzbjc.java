package com.google.android.libraries.places.internal;

import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzbjc implements zzbbx {
    zzbjc() {
    }

    @Override // com.google.android.libraries.places.internal.zzbbx
    public final /* bridge */ /* synthetic */ Object zza(String str) {
        zzmt.zzf(str.length() > 0, "empty timeout");
        zzmt.zzf(str.length() <= 9, "bad timeout format");
        long j7 = Long.parseLong(str.substring(0, str.length() - 1));
        char cCharAt = str.charAt(str.length() - 1);
        if (cCharAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(j7));
        }
        if (cCharAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(j7));
        }
        if (cCharAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(j7));
        }
        if (cCharAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j7));
        }
        if (cCharAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j7));
        }
        if (cCharAt == 'n') {
            return Long.valueOf(j7);
        }
        throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(cCharAt)));
    }

    @Override // com.google.android.libraries.places.internal.zzbbx
    public final /* bridge */ /* synthetic */ String zzb(Object obj) {
        Long l6 = (Long) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (l6.longValue() < 0) {
            throw new IllegalArgumentException("Timeout too small");
        }
        if (l6.longValue() < 100000000) {
            return String.valueOf(l6).concat("n");
        }
        if (l6.longValue() < 100000000000L) {
            return timeUnit.toMicros(l6.longValue()) + bc.aN;
        }
        if (l6.longValue() < 100000000000000L) {
            return timeUnit.toMillis(l6.longValue()) + "m";
        }
        if (l6.longValue() < 100000000000000000L) {
            return timeUnit.toSeconds(l6.longValue()) + ExifInterface.LATITUDE_SOUTH;
        }
        if (l6.longValue() < 6000000000000000000L) {
            return timeUnit.toMinutes(l6.longValue()) + "M";
        }
        return timeUnit.toHours(l6.longValue()) + "H";
    }
}
