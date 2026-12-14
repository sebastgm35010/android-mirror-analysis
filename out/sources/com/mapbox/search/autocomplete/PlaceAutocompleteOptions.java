package com.mapbox.search.autocomplete;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.maps.MapboxMap;
import com.mapbox.search.base.IsoLanguageKt;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import com.mapbox.search.common.SearchNavigationProfile;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006$"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;", "Landroid/os/Parcelable;", MapboxMap.QFE_LIMIT, "", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", bc.N, "Lcom/mapbox/search/common/IsoLanguageCode;", "types", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "navigationProfile", "Lcom/mapbox/search/common/NavigationProfile;", "(ILjava/util/List;Lcom/mapbox/search/common/IsoLanguageCode;Ljava/util/List;Lcom/mapbox/search/common/NavigationProfile;)V", "getCountries", "()Ljava/util/List;", "getLanguage", "()Lcom/mapbox/search/common/IsoLanguageCode;", "getLimit", "()I", "getNavigationProfile", "()Lcom/mapbox/search/common/NavigationProfile;", "getTypes", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceAutocompleteOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PlaceAutocompleteOptions> CREATOR = new Creator();

    @Nullable
    private final List<Country> countries;

    @NotNull
    private final Language language;
    private final int limit;

    @Nullable
    private final SearchNavigationProfile navigationProfile;

    @Nullable
    private final List<PlaceAutocompleteType> types;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlaceAutocompleteOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PlaceAutocompleteOptions createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.j(parcel, "parcel");
            int i7 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i8 = parcel.readInt();
                arrayList = new ArrayList(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    arrayList.add(parcel.readParcelable(PlaceAutocompleteOptions.class.getClassLoader()));
                }
            }
            Language language = (Language) parcel.readParcelable(PlaceAutocompleteOptions.class.getClassLoader());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i10 = parcel.readInt();
                arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(parcel.readParcelable(PlaceAutocompleteOptions.class.getClassLoader()));
                }
            }
            return new PlaceAutocompleteOptions(i7, arrayList, language, arrayList2, (SearchNavigationProfile) parcel.readParcelable(PlaceAutocompleteOptions.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PlaceAutocompleteOptions[] newArray(int i7) {
            return new PlaceAutocompleteOptions[i7];
        }
    }

    @JvmOverloads
    public PlaceAutocompleteOptions() {
        this(0, null, null, null, null, 31, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PlaceAutocompleteOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.autocomplete.PlaceAutocompleteOptions");
        }
        PlaceAutocompleteOptions placeAutocompleteOptions = (PlaceAutocompleteOptions) other;
        return this.limit == placeAutocompleteOptions.limit && Intrinsics.e(this.countries, placeAutocompleteOptions.countries) && Intrinsics.e(this.language, placeAutocompleteOptions.language) && Intrinsics.e(this.types, placeAutocompleteOptions.types) && Intrinsics.e(this.navigationProfile, placeAutocompleteOptions.navigationProfile);
    }

    @Nullable
    public final List<Country> getCountries() {
        return this.countries;
    }

    @NotNull
    public final Language getLanguage() {
        return this.language;
    }

    public final int getLimit() {
        return this.limit;
    }

    @Nullable
    public final SearchNavigationProfile getNavigationProfile() {
        return this.navigationProfile;
    }

    @Nullable
    public final List<PlaceAutocompleteType> getTypes() {
        return this.types;
    }

    public int hashCode() {
        int i7 = this.limit * 31;
        List<Country> list = this.countries;
        int iHashCode = (((i7 + (list == null ? 0 : list.hashCode())) * 31) + this.language.hashCode()) * 31;
        List<PlaceAutocompleteType> list2 = this.types;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        SearchNavigationProfile searchNavigationProfile = this.navigationProfile;
        return iHashCode2 + (searchNavigationProfile != null ? searchNavigationProfile.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlaceAutocompleteOptions(limit=" + this.limit + ", countries=" + this.countries + ", language=" + this.language + ", types=" + this.types + ", navigationProfile=" + this.navigationProfile + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeInt(this.limit);
        List<Country> list = this.countries;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<Country> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable(it.next(), flags);
            }
        }
        parcel.writeParcelable(this.language, flags);
        List<PlaceAutocompleteType> list2 = this.types;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<PlaceAutocompleteType> it2 = list2.iterator();
            while (it2.hasNext()) {
                parcel.writeParcelable(it2.next(), flags);
            }
        }
        parcel.writeParcelable(this.navigationProfile, flags);
    }

    @JvmOverloads
    public PlaceAutocompleteOptions(int i7) {
        this(i7, null, null, null, null, 30, null);
    }

    @JvmOverloads
    public PlaceAutocompleteOptions(int i7, @Nullable List<Country> list) {
        this(i7, list, null, null, null, 28, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceAutocompleteOptions(int i7, @Nullable List<Country> list, @NotNull Language language) {
        this(i7, list, language, null, null, 24, null);
        Intrinsics.j(language, "language");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceAutocompleteOptions(int i7, @Nullable List<Country> list, @NotNull Language language, @Nullable List<? extends PlaceAutocompleteType> list2) {
        this(i7, list, language, list2, null, 16, null);
        Intrinsics.j(language, "language");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PlaceAutocompleteOptions(int i7, @Nullable List<Country> list, @NotNull Language language, @Nullable List<? extends PlaceAutocompleteType> list2, @Nullable SearchNavigationProfile searchNavigationProfile) {
        Intrinsics.j(language, "language");
        this.limit = i7;
        this.countries = list;
        this.language = language;
        this.types = list2;
        this.navigationProfile = searchNavigationProfile;
    }

    public /* synthetic */ PlaceAutocompleteOptions(int i7, List list, Language language, List list2, SearchNavigationProfile searchNavigationProfile, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 10 : i7, (i8 & 2) != 0 ? null : list, (i8 & 4) != 0 ? IsoLanguageKt.defaultLocaleLanguage() : language, (i8 & 8) != 0 ? null : list2, (i8 & 16) == 0 ? searchNavigationProfile : null);
    }
}
