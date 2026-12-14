package com.google.android.libraries.navigation.internal.lm;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.location.LocationCompat;
import com.google.android.libraries.navigation.internal.kz.az;
import com.mapbox.search.result.SearchAddress;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f28336b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List f28335a = Collections.emptyList();
    public static final Parcelable.Creator<ab> CREATOR = new ac();

    public ab(List list) {
        this.f28336b = list;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        if (Build.VERSION.SDK_INT >= 31) {
            return this.f28336b.equals(abVar.f28336b);
        }
        if (this.f28336b.size() != abVar.f28336b.size()) {
            return false;
        }
        Iterator it = abVar.f28336b.iterator();
        for (Location location : this.f28336b) {
            Location location2 = (Location) it.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !az.a(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f28336b});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationResult");
        List<Location> list = this.f28336b;
        sb.ensureCapacity(list.size() * 100);
        sb.append("[");
        boolean z6 = false;
        for (Location location : list) {
            sb.ensureCapacity(100);
            if (location == null) {
                sb.append((String) null);
            } else {
                sb.append("{");
                if (!TextUtils.isEmpty(location.getProvider())) {
                    sb.append(location.getProvider());
                    sb.append(SearchAddress.SEPARATOR);
                }
                if (LocationCompat.isMock(location)) {
                    sb.append("mock, ");
                }
                DecimalFormat decimalFormat = ad.f28337a;
                sb.append(decimalFormat.format(location.getLatitude()));
                sb.append(",");
                sb.append(decimalFormat.format(location.getLongitude()));
                if (location.hasAccuracy()) {
                    sb.append("±");
                    sb.append(ad.f28338b.format(location.getAccuracy()));
                    sb.append("m");
                }
                if (location.hasAltitude()) {
                    sb.append(", alt=");
                    DecimalFormat decimalFormat2 = ad.f28338b;
                    sb.append(decimalFormat2.format(location.getAltitude()));
                    if (LocationCompat.hasVerticalAccuracy(location)) {
                        sb.append("±");
                        sb.append(decimalFormat2.format(LocationCompat.getVerticalAccuracyMeters(location)));
                    }
                    sb.append("m");
                }
                if (location.hasSpeed()) {
                    sb.append(", spd=");
                    DecimalFormat decimalFormat3 = ad.f28338b;
                    sb.append(decimalFormat3.format(location.getSpeed()));
                    if (LocationCompat.hasSpeedAccuracy(location)) {
                        sb.append("±");
                        sb.append(decimalFormat3.format(LocationCompat.getSpeedAccuracyMetersPerSecond(location)));
                    }
                    sb.append("m/s");
                }
                if (location.hasBearing()) {
                    sb.append(", brg=");
                    DecimalFormat decimalFormat4 = ad.f28338b;
                    sb.append(decimalFormat4.format(location.getBearing()));
                    if (LocationCompat.hasBearingAccuracy(location)) {
                        sb.append("±");
                        sb.append(decimalFormat4.format(LocationCompat.getBearingAccuracyDegrees(location)));
                    }
                    sb.append("°");
                }
                Bundle extras = location.getExtras();
                String string = extras != null ? extras.getString("floorLabel") : null;
                if (string != null) {
                    sb.append(", fl=");
                    sb.append(string);
                }
                Bundle extras2 = location.getExtras();
                String string2 = extras2 != null ? extras2.getString("levelId") : null;
                if (string2 != null) {
                    sb.append(", lv=");
                    sb.append(string2);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                sb.append(", ert=");
                long elapsedRealtimeMillis = LocationCompat.getElapsedRealtimeMillis(location) + jCurrentTimeMillis;
                sb.append(elapsedRealtimeMillis >= 0 ? com.google.android.libraries.navigation.internal.lo.a.f28456a.format(new Date(elapsedRealtimeMillis)) : Long.toString(elapsedRealtimeMillis));
                sb.append('}');
            }
            sb.append(SearchAddress.SEPARATOR);
            z6 = true;
        }
        if (z6) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        List list = this.f28336b;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 1, list);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
