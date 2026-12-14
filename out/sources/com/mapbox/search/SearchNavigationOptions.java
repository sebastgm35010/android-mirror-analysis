package com.mapbox.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.common.SearchNavigationProfile;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/SearchNavigationOptions;", "Landroid/os/Parcelable;", "navigationProfile", "Lcom/mapbox/search/common/NavigationProfile;", "etaType", "Lcom/mapbox/search/EtaType;", "(Lcom/mapbox/search/common/NavigationProfile;Lcom/mapbox/search/EtaType;)V", "getEtaType", "()Lcom/mapbox/search/EtaType;", "getNavigationProfile", "()Lcom/mapbox/search/common/NavigationProfile;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchNavigationOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchNavigationOptions> CREATOR = new Creator();

    @Nullable
    private final EtaType etaType;

    @NotNull
    private final SearchNavigationProfile navigationProfile;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchNavigationOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchNavigationOptions createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new SearchNavigationOptions((SearchNavigationProfile) parcel.readParcelable(SearchNavigationOptions.class.getClassLoader()), parcel.readInt() == 0 ? null : EtaType.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchNavigationOptions[] newArray(int i7) {
            return new SearchNavigationOptions[i7];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SearchNavigationOptions(@NotNull SearchNavigationProfile navigationProfile) {
        this(navigationProfile, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(navigationProfile, "navigationProfile");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchNavigationOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.SearchNavigationOptions");
        }
        SearchNavigationOptions searchNavigationOptions = (SearchNavigationOptions) other;
        return Intrinsics.e(this.navigationProfile, searchNavigationOptions.navigationProfile) && Intrinsics.e(this.etaType, searchNavigationOptions.etaType);
    }

    @Nullable
    public final EtaType getEtaType() {
        return this.etaType;
    }

    @NotNull
    public final SearchNavigationProfile getNavigationProfile() {
        return this.navigationProfile;
    }

    public int hashCode() {
        int iHashCode = this.navigationProfile.hashCode() * 31;
        EtaType etaType = this.etaType;
        return iHashCode + (etaType == null ? 0 : etaType.hashCode());
    }

    @NotNull
    public String toString() {
        return "SearchNavigationOptions(navigationProfile=" + this.navigationProfile + ", etaType=" + this.etaType + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeParcelable(this.navigationProfile, flags);
        EtaType etaType = this.etaType;
        if (etaType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            etaType.writeToParcel(parcel, flags);
        }
    }

    @JvmOverloads
    public SearchNavigationOptions(@NotNull SearchNavigationProfile navigationProfile, @Nullable EtaType etaType) {
        Intrinsics.j(navigationProfile, "navigationProfile");
        this.navigationProfile = navigationProfile;
        this.etaType = etaType;
    }

    public /* synthetic */ SearchNavigationOptions(SearchNavigationProfile searchNavigationProfile, EtaType etaType, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(searchNavigationProfile, (i7 & 2) != 0 ? null : etaType);
    }
}
