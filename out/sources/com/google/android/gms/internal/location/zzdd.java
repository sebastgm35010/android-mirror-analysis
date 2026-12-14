package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.WorkSourceUtil;
import com.google.android.gms.location.LocationRequest;
import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationRequestInternalCreator")
@SafeParcelable.Reserved({2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 1000})
@Deprecated
public final class zzdd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdd> CREATOR = new zzde();

    @SafeParcelable.Field(defaultValueUnchecked = BuildConfig.TRAVIS, id = 1)
    LocationRequest zza;

    @SafeParcelable.Constructor
    zzdd(@SafeParcelable.Param(id = 1) LocationRequest locationRequest, @Nullable @SafeParcelable.RemovedParam(defaultValueUnchecked = BuildConfig.TRAVIS, id = 5) List list, @SafeParcelable.RemovedParam(defaultValue = DirectionsCriteria.OVERVIEW_FALSE, id = 8) boolean z6, @SafeParcelable.RemovedParam(defaultValue = DirectionsCriteria.OVERVIEW_FALSE, id = 9) boolean z7, @Nullable @SafeParcelable.RemovedParam(defaultValueUnchecked = BuildConfig.TRAVIS, id = 10) String str, @SafeParcelable.RemovedParam(defaultValue = DirectionsCriteria.OVERVIEW_FALSE, id = 11) boolean z8, @SafeParcelable.RemovedParam(defaultValue = DirectionsCriteria.OVERVIEW_FALSE, id = 12) boolean z9, @Nullable @SafeParcelable.RemovedParam(defaultValueUnchecked = BuildConfig.TRAVIS, id = 13) String str2, @SafeParcelable.RemovedParam(defaultValueUnchecked = "Long.MAX_VALUE", id = 14) long j7) {
        WorkSource workSource;
        LocationRequest.Builder builder = new LocationRequest.Builder(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ClientIdentity clientIdentity = (ClientIdentity) it.next();
                    WorkSourceUtil.add(workSource, clientIdentity.uid, clientIdentity.packageName);
                }
            }
            builder.zzd(workSource);
        }
        if (z6) {
            builder.setGranularity(1);
        }
        if (z7) {
            builder.zzc(2);
        }
        if (str != null) {
            builder.zzb(str);
        } else if (str2 != null) {
            builder.zzb(str2);
        }
        if (z8) {
            builder.zza(true);
        }
        if (z9) {
            builder.setWaitForAccurateLocation(true);
        }
        if (j7 != Long.MAX_VALUE) {
            builder.setMaxUpdateAgeMillis(j7);
        }
        this.zza = builder.build();
    }

    @Deprecated
    public static zzdd zza(@Nullable String str, LocationRequest locationRequest) {
        return new zzdd(locationRequest, null, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzdd) {
            return Objects.equal(this.zza, ((zzdd) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i7, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
