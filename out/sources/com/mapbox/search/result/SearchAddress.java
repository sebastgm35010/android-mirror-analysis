package com.mapbox.search.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 02\u00020\u0001:\u0004/012Bs\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJr\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020\u0019H\u0016J\u0012\u0010%\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010&\u001a\u00020'J\b\u0010(\u001a\u00020\u0003H\u0016J\u0019\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0019HÖ\u0001J\u000e\u0010.\u001a\u0004\u0018\u00010\u0003*\u00020#H\u0002R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u00063"}, d2 = {"Lcom/mapbox/search/result/SearchAddress;", "Landroid/os/Parcelable;", "houseNumber", "", V6FeatureType.STREET, "neighborhood", "locality", "postcode", "place", "district", "region", "country", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountry", "()Ljava/lang/String;", "getDistrict", "getHouseNumber", "getLocality", "getNeighborhood", "getPlace", "getPostcode", "getRegion", "getStreet", "copy", "describeContents", "", "equals", "", "other", "", "formattedAddress", TtmlNode.TAG_STYLE, "Lcom/mapbox/search/result/SearchAddress$FormatStyle;", "getComponentsByFormatStyle", "", "Lcom/mapbox/search/result/SearchAddress$FormatComponent;", "hashCode", "isCountryWithRegions", "toBuilder", "Lcom/mapbox/search/result/SearchAddress$Builder;", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapToField", "Builder", "Companion", "FormatComponent", "FormatStyle", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchAddress implements Parcelable {

    @Deprecated
    @NotNull
    public static final String SEPARATOR = ", ";

    @Nullable
    private final String country;

    @Nullable
    private final String district;

    @Nullable
    private final String houseNumber;

    @Nullable
    private final String locality;

    @Nullable
    private final String neighborhood;

    @Nullable
    private final String place;

    @Nullable
    private final String postcode;

    @Nullable
    private final String region;

    @Nullable
    private final String street;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<SearchAddress> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$Builder;", "", "searchAddress", "Lcom/mapbox/search/result/SearchAddress;", "(Lcom/mapbox/search/result/SearchAddress;)V", "()V", "country", "", "district", "houseNumber", "locality", "neighborhood", "place", "postcode", "region", V6FeatureType.STREET, "build", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private String country;

        @Nullable
        private String district;

        @Nullable
        private String houseNumber;

        @Nullable
        private String locality;

        @Nullable
        private String neighborhood;

        @Nullable
        private String place;

        @Nullable
        private String postcode;

        @Nullable
        private String region;

        @Nullable
        private String street;

        public Builder() {
        }

        @NotNull
        public final SearchAddress build() {
            return new SearchAddress(this.houseNumber, this.street, this.neighborhood, this.locality, this.postcode, this.place, this.district, this.region, this.country);
        }

        @NotNull
        public final Builder country(@NotNull String country) {
            Intrinsics.j(country, "country");
            this.country = country;
            return this;
        }

        @NotNull
        public final Builder district(@NotNull String district) {
            Intrinsics.j(district, "district");
            this.district = district;
            return this;
        }

        @NotNull
        public final Builder houseNumber(@NotNull String houseNumber) {
            Intrinsics.j(houseNumber, "houseNumber");
            this.houseNumber = houseNumber;
            return this;
        }

        @NotNull
        public final Builder locality(@NotNull String locality) {
            Intrinsics.j(locality, "locality");
            this.locality = locality;
            return this;
        }

        @NotNull
        public final Builder neighborhood(@NotNull String neighborhood) {
            Intrinsics.j(neighborhood, "neighborhood");
            this.neighborhood = neighborhood;
            return this;
        }

        @NotNull
        public final Builder place(@NotNull String place) {
            Intrinsics.j(place, "place");
            this.place = place;
            return this;
        }

        @NotNull
        public final Builder postcode(@NotNull String postcode) {
            Intrinsics.j(postcode, "postcode");
            this.postcode = postcode;
            return this;
        }

        @NotNull
        public final Builder region(@NotNull String region) {
            Intrinsics.j(region, "region");
            this.region = region;
            return this;
        }

        @NotNull
        public final Builder street(@NotNull String street) {
            Intrinsics.j(street, "street");
            this.street = street;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull SearchAddress searchAddress) {
            this();
            Intrinsics.j(searchAddress, "searchAddress");
            this.houseNumber = searchAddress.getHouseNumber();
            this.street = searchAddress.getStreet();
            this.neighborhood = searchAddress.getNeighborhood();
            this.locality = searchAddress.getLocality();
            this.postcode = searchAddress.getPostcode();
            this.place = searchAddress.getPlace();
            this.district = searchAddress.getDistrict();
            this.region = searchAddress.getRegion();
            this.country = searchAddress.getCountry();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$Companion;", "", "()V", "SEPARATOR", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchAddress> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchAddress createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new SearchAddress(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchAddress[] newArray(int i7) {
            return new SearchAddress[i7];
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$FormatComponent;", "", "rawName", "", "(Ljava/lang/String;)V", "equals", "", "other", "hashCode", "", "toString", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class FormatComponent {

        @NotNull
        private final String rawName;

        @JvmField
        @NotNull
        public static final FormatComponent HOUSE_NUMBER = new FormatComponent("house_number");

        @JvmField
        @NotNull
        public static final FormatComponent STREET = new FormatComponent(V6FeatureType.STREET);

        @JvmField
        @NotNull
        public static final FormatComponent NEIGHBORHOOD = new FormatComponent("neighborhood");

        @JvmField
        @NotNull
        public static final FormatComponent LOCALITY = new FormatComponent("locality");

        @JvmField
        @NotNull
        public static final FormatComponent POSTCODE = new FormatComponent("postcode");

        @JvmField
        @NotNull
        public static final FormatComponent PLACE = new FormatComponent("place");

        @JvmField
        @NotNull
        public static final FormatComponent DISTRICT = new FormatComponent("district");

        @JvmField
        @NotNull
        public static final FormatComponent REGION = new FormatComponent("region");

        @JvmField
        @NotNull
        public static final FormatComponent COUNTRY = new FormatComponent("country");

        private FormatComponent(String str) {
            this.rawName = str;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(FormatComponent.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.rawName, ((FormatComponent) other).rawName);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.result.SearchAddress.FormatComponent");
        }

        public int hashCode() {
            return this.rawName.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormatComponent(rawName='" + this.rawName + "')";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0000¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$FormatStyle;", "", "()V", "Full", "Long", "Medium", "Short", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class FormatStyle {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$FormatStyle$Full;", "Lcom/mapbox/search/result/SearchAddress$FormatStyle;", "()V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Full extends FormatStyle {

            @NotNull
            public static final Full INSTANCE = new Full();

            private Full() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$FormatStyle$Long;", "Lcom/mapbox/search/result/SearchAddress$FormatStyle;", "()V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Long extends FormatStyle {

            @NotNull
            public static final Long INSTANCE = new Long();

            private Long() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$FormatStyle$Medium;", "Lcom/mapbox/search/result/SearchAddress$FormatStyle;", "()V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Medium extends FormatStyle {

            @NotNull
            public static final Medium INSTANCE = new Medium();

            private Medium() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/result/SearchAddress$FormatStyle$Short;", "Lcom/mapbox/search/result/SearchAddress$FormatStyle;", "()V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Short extends FormatStyle {

            @NotNull
            public static final Short INSTANCE = new Short();

            private Short() {
            }
        }
    }

    @JvmOverloads
    public SearchAddress() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static /* synthetic */ String formattedAddress$default(SearchAddress searchAddress, FormatStyle formatStyle, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            formatStyle = FormatStyle.Medium.INSTANCE;
        }
        return searchAddress.formattedAddress(formatStyle);
    }

    private final List<FormatComponent> getComponentsByFormatStyle(FormatStyle style) {
        String simpleName;
        if (Intrinsics.e(style, FormatStyle.Short.INSTANCE)) {
            return f.n(FormatComponent.HOUSE_NUMBER, FormatComponent.STREET);
        }
        if (Intrinsics.e(style, FormatStyle.Medium.INSTANCE)) {
            return isCountryWithRegions(this.country) ? f.n(FormatComponent.HOUSE_NUMBER, FormatComponent.STREET, FormatComponent.PLACE, FormatComponent.REGION) : f.n(FormatComponent.HOUSE_NUMBER, FormatComponent.STREET, FormatComponent.PLACE);
        }
        if (Intrinsics.e(style, FormatStyle.Long.INSTANCE)) {
            return f.n(FormatComponent.HOUSE_NUMBER, FormatComponent.STREET, FormatComponent.NEIGHBORHOOD, FormatComponent.LOCALITY, FormatComponent.PLACE, FormatComponent.DISTRICT, FormatComponent.REGION, FormatComponent.COUNTRY);
        }
        if (Intrinsics.e(style, FormatStyle.Full.INSTANCE)) {
            return f.n(FormatComponent.HOUSE_NUMBER, FormatComponent.STREET, FormatComponent.NEIGHBORHOOD, FormatComponent.LOCALITY, FormatComponent.PLACE, FormatComponent.DISTRICT, FormatComponent.REGION, FormatComponent.COUNTRY, FormatComponent.POSTCODE);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown FormatStyle subclass: ");
        Class<?> cls = style.getClass();
        if (cls.isAnonymousClass()) {
            simpleName = cls.getName();
            Intrinsics.i(simpleName, "{\n        name\n    }");
        } else {
            simpleName = cls.getSimpleName();
            Intrinsics.i(simpleName, "{\n        simpleName\n    }");
        }
        sb.append(simpleName);
        sb.append('.');
        throw new IllegalStateException(sb.toString().toString());
    }

    private final boolean isCountryWithRegions(String country) {
        if (country == null) {
            return false;
        }
        List listN = f.n("united states of america", "united states", "usa");
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault()");
        String lowerCase = country.toLowerCase(locale);
        Intrinsics.i(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return listN.contains(lowerCase);
    }

    private final String mapToField(FormatComponent formatComponent) {
        if (Intrinsics.e(formatComponent, FormatComponent.HOUSE_NUMBER)) {
            return this.houseNumber;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.STREET)) {
            return this.street;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.NEIGHBORHOOD)) {
            return this.neighborhood;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.LOCALITY)) {
            return this.locality;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.POSTCODE)) {
            return this.postcode;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.PLACE)) {
            return this.place;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.DISTRICT)) {
            return this.district;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.REGION)) {
            return this.region;
        }
        if (Intrinsics.e(formatComponent, FormatComponent.COUNTRY)) {
            return this.country;
        }
        throw new IllegalStateException(("Can't find SearchAddress property for " + formatComponent + '.').toString());
    }

    public final /* synthetic */ SearchAddress copy(String houseNumber, String street, String neighborhood, String locality, String postcode, String place, String district, String region, String country) {
        return new SearchAddress(houseNumber, street, neighborhood, locality, postcode, place, district, region, country);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchAddress.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.result.SearchAddress");
        }
        SearchAddress searchAddress = (SearchAddress) other;
        return Intrinsics.e(this.houseNumber, searchAddress.houseNumber) && Intrinsics.e(this.street, searchAddress.street) && Intrinsics.e(this.neighborhood, searchAddress.neighborhood) && Intrinsics.e(this.locality, searchAddress.locality) && Intrinsics.e(this.postcode, searchAddress.postcode) && Intrinsics.e(this.place, searchAddress.place) && Intrinsics.e(this.district, searchAddress.district) && Intrinsics.e(this.region, searchAddress.region) && Intrinsics.e(this.country, searchAddress.country);
    }

    @JvmOverloads
    @Nullable
    public final String formattedAddress() {
        return formattedAddress$default(this, null, 1, null);
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getDistrict() {
        return this.district;
    }

    @Nullable
    public final String getHouseNumber() {
        return this.houseNumber;
    }

    @Nullable
    public final String getLocality() {
        return this.locality;
    }

    @Nullable
    public final String getNeighborhood() {
        return this.neighborhood;
    }

    @Nullable
    public final String getPlace() {
        return this.place;
    }

    @Nullable
    public final String getPostcode() {
        return this.postcode;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getStreet() {
        return this.street;
    }

    public int hashCode() {
        String str = this.houseNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.street;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.neighborhood;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.locality;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.postcode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.place;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.district;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.region;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.country;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this);
    }

    @NotNull
    public String toString() {
        return "SearchAddress(houseNumber=" + ((Object) this.houseNumber) + ", street=" + ((Object) this.street) + ", neighborhood=" + ((Object) this.neighborhood) + ", locality=" + ((Object) this.locality) + ", postcode=" + ((Object) this.postcode) + ", place=" + ((Object) this.place) + ", district=" + ((Object) this.district) + ", region=" + ((Object) this.region) + ", country=" + ((Object) this.country) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.houseNumber);
        parcel.writeString(this.street);
        parcel.writeString(this.neighborhood);
        parcel.writeString(this.locality);
        parcel.writeString(this.postcode);
        parcel.writeString(this.place);
        parcel.writeString(this.district);
        parcel.writeString(this.region);
        parcel.writeString(this.country);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str) {
        this(str, null, null, null, null, null, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
    }

    @JvmOverloads
    @Nullable
    public final String formattedAddress(@NotNull FormatStyle style) {
        String str;
        Intrinsics.j(style, "style");
        List<FormatComponent> componentsByFormatStyle = getComponentsByFormatStyle(style);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = componentsByFormatStyle.iterator();
        while (it.hasNext()) {
            String strMapToField = mapToField((FormatComponent) it.next());
            if (strMapToField != null) {
                arrayList.add(strMapToField);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        if (!Intrinsics.e(CollectionsKt___CollectionsKt.g0(componentsByFormatStyle), FormatComponent.HOUSE_NUMBER) || (str = this.houseNumber) == null || str.length() == 0) {
            return CollectionsKt___CollectionsKt.p0(arrayList2, SEPARATOR, null, null, 0, null, null, 62, null);
        }
        if (componentsByFormatStyle.size() == 1) {
            return (String) CollectionsKt___CollectionsKt.g0(arrayList2);
        }
        return ((String) CollectionsKt___CollectionsKt.g0(arrayList2)) + ' ' + CollectionsKt___CollectionsKt.p0(CollectionsKt___CollectionsKt.a0(arrayList2, 1), SEPARATOR, null, null, 0, null, null, 62, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2) {
        this(str, str2, null, null, null, null, null, null, null, TypedValues.PositionType.TYPE_CURVE_FIT, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, null, null, null, null, null, null, 504, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, null, null, null, null, null, 496, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, null, null, null, null, 480, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, null, null, null, 448, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, str6, str7, null, null, 384, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, str6, str7, str8, null, 256, null);
    }

    @JvmOverloads
    public SearchAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.houseNumber = str;
        this.street = str2;
        this.neighborhood = str3;
        this.locality = str4;
        this.postcode = str5;
        this.place = str6;
        this.district = str7;
        this.region = str8;
        this.country = str9;
    }

    public /* synthetic */ SearchAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : str4, (i7 & 16) != 0 ? null : str5, (i7 & 32) != 0 ? null : str6, (i7 & 64) != 0 ? null : str7, (i7 & 128) != 0 ? null : str8, (i7 & 256) == 0 ? str9 : null);
    }
}
