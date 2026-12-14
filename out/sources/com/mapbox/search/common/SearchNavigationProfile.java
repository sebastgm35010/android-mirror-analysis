package com.mapbox.search.common;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.search.common.NavigationProfile, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/common/NavigationProfile;", "Landroid/os/Parcelable;", "rawName", "", "(Ljava/lang/String;)V", "getRawName", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchNavigationProfile implements Parcelable {

    @NotNull
    private final String rawName;

    @NotNull
    public static final Parcelable.Creator<SearchNavigationProfile> CREATOR = new Creator();

    @JvmField
    @NotNull
    public static final SearchNavigationProfile DRIVING = new SearchNavigationProfile("driving");

    @JvmField
    @NotNull
    public static final SearchNavigationProfile CYCLING = new SearchNavigationProfile("cycling");

    @JvmField
    @NotNull
    public static final SearchNavigationProfile WALKING = new SearchNavigationProfile("walking");

    /* JADX INFO: renamed from: com.mapbox.search.common.NavigationProfile$Creator */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchNavigationProfile> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchNavigationProfile createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new SearchNavigationProfile(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchNavigationProfile[] newArray(int i7) {
            return new SearchNavigationProfile[i7];
        }
    }

    public SearchNavigationProfile(@NotNull String rawName) {
        Intrinsics.j(rawName, "rawName");
        this.rawName = rawName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchNavigationProfile.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.rawName, ((SearchNavigationProfile) other).rawName);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.common.NavigationProfile");
    }

    @NotNull
    public final String getRawName() {
        return this.rawName;
    }

    public int hashCode() {
        return this.rawName.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchNavigationProfile(rawName='" + this.rawName + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.rawName);
    }
}
