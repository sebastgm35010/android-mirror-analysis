package com.google.android.gms.fido.sourcedevice;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "SourceStartDirectTransferOptionsCreator")
public class SourceStartDirectTransferOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final int CALLER_TYPE_BROWSER = 2;
    public static final int CALLER_TYPE_UNKNOWN = 0;

    @NonNull
    public static final Parcelable.Creator<SourceStartDirectTransferOptions> CREATOR = new zzb();

    @SafeParcelable.Field(defaultValueUnchecked = "SourceStartDirectTransferOptions.CALLER_TYPE_UNKNOWN", getter = "getCallerType", id = 1)
    private int zza;

    @SafeParcelable.Field(defaultValueUnchecked = DirectionsCriteria.OVERVIEW_FALSE, getter = "getIsUserPresenceVerified", id = 2)
    private boolean zzb;

    @SafeParcelable.Field(defaultValueUnchecked = BuildConfig.TRAVIS, getter = "getAccountListForAuthentication", id = 3)
    private List zzc;

    @SafeParcelable.Field(defaultValueUnchecked = DirectionsCriteria.OVERVIEW_FALSE, getter = "getIsUserVerified", id = 4)
    private boolean zzd;

    @SafeParcelable.Field(defaultValueUnchecked = BuildConfig.TRAVIS, getter = "getUserVerificationOrigin", id = 5)
    private String zze;

    public SourceStartDirectTransferOptions(int i7) {
        this.zza = i7;
        this.zzb = false;
        this.zzd = false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzb);
        SafeParcelWriter.writeTypedList(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzd);
        SafeParcelWriter.writeString(parcel, 5, this.zze, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public SourceStartDirectTransferOptions(@SafeParcelable.Param(id = 1) int i7, @SafeParcelable.Param(id = 2) boolean z6, @NonNull @SafeParcelable.Param(id = 3) List list, @SafeParcelable.Param(id = 4) boolean z7, @NonNull @SafeParcelable.Param(id = 5) String str) {
        this.zza = i7;
        this.zzb = z6;
        this.zzc = list;
        this.zzd = z7;
        this.zze = str;
    }
}
