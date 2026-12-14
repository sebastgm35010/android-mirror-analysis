package com.mapbox.search.ui.view;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/ui/view/CommonSearchViewConfiguration;", "Landroid/os/Parcelable;", "distanceUnitType", "Lcom/mapbox/search/ui/view/DistanceUnitType;", "(Lcom/mapbox/search/ui/view/DistanceUnitType;)V", "getDistanceUnitType", "()Lcom/mapbox/search/ui/view/DistanceUnitType;", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CommonSearchViewConfiguration implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CommonSearchViewConfiguration> CREATOR = new Creator();

    @NotNull
    private final DistanceUnitType distanceUnitType;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CommonSearchViewConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CommonSearchViewConfiguration createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new CommonSearchViewConfiguration(DistanceUnitType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CommonSearchViewConfiguration[] newArray(int i7) {
            return new CommonSearchViewConfiguration[i7];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonSearchViewConfiguration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final DistanceUnitType getDistanceUnitType() {
        return this.distanceUnitType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.distanceUnitType.name());
    }

    public CommonSearchViewConfiguration(@NotNull DistanceUnitType distanceUnitType) {
        Intrinsics.j(distanceUnitType, "distanceUnitType");
        this.distanceUnitType = distanceUnitType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CommonSearchViewConfiguration(DistanceUnitType distanceUnitType, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i7 & 1) != 0) {
            DistanceUnitType.Companion companion = DistanceUnitType.INSTANCE;
            Locale locale = Locale.getDefault();
            Intrinsics.i(locale, "getDefault()");
            distanceUnitType = companion.getFromLocale(locale);
        }
        this(distanceUnitType);
    }
}
