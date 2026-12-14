package com.carbit.map.sdk.entity;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.api.geocoding.v5.models.CarmenContext;
import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B!\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fB?\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010$\u001a\u00020\bJ\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\bHÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015¨\u0006,"}, d2 = {"Lcom/carbit/map/sdk/entity/SearchResultAddress;", "Ljava/io/Serializable;", "searchAddress", "Lcom/mapbox/search/result/SearchAddress;", "(Lcom/mapbox/search/result/SearchAddress;)V", "Lcom/carbit/map/sdk/entity/Feature;", "(Lcom/carbit/map/sdk/entity/Feature;)V", "address", "", "context", "", "Lcom/mapbox/api/geocoding/v5/models/CarmenContext;", "(Ljava/lang/String;Ljava/util/List;)V", "locality", "place", "region", "country", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getCountry", "setCountry", "getLocality", "setLocality", "getPlace", "setPlace", "getRegion", "setRegion", "component1", "component2", "component3", "component4", "component5", "copy", "descriptionText", "equals", "", "other", "", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchResultAddress implements Serializable {

    @Nullable
    private String address;

    @Nullable
    private String country;

    @Nullable
    private String locality;

    @Nullable
    private String place;

    @Nullable
    private String region;

    public SearchResultAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.address = str;
        this.locality = str2;
        this.place = str3;
        this.region = str4;
        this.country = str5;
    }

    public static /* synthetic */ SearchResultAddress copy$default(SearchResultAddress searchResultAddress, String str, String str2, String str3, String str4, String str5, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchResultAddress.address;
        }
        if ((i7 & 2) != 0) {
            str2 = searchResultAddress.locality;
        }
        String str6 = str2;
        if ((i7 & 4) != 0) {
            str3 = searchResultAddress.place;
        }
        String str7 = str3;
        if ((i7 & 8) != 0) {
            str4 = searchResultAddress.region;
        }
        String str8 = str4;
        if ((i7 & 16) != 0) {
            str5 = searchResultAddress.country;
        }
        return searchResultAddress.copy(str, str6, str7, str8, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocality() {
        return this.locality;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final SearchResultAddress copy(@Nullable String address, @Nullable String locality, @Nullable String place, @Nullable String region, @Nullable String country) {
        return new SearchResultAddress(address, locality, place, region, country);
    }

    @NotNull
    public final String descriptionText() {
        String str = this.address;
        String strS = (str == null || str.length() == 0) ? "" : Intrinsics.s(this.address, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        String str2 = this.place;
        return Intrinsics.s(strS, str2 != null ? str2 : "");
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultAddress)) {
            return false;
        }
        SearchResultAddress searchResultAddress = (SearchResultAddress) other;
        return Intrinsics.e(this.address, searchResultAddress.address) && Intrinsics.e(this.locality, searchResultAddress.locality) && Intrinsics.e(this.place, searchResultAddress.place) && Intrinsics.e(this.region, searchResultAddress.region) && Intrinsics.e(this.country, searchResultAddress.country);
    }

    @Nullable
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getLocality() {
        return this.locality;
    }

    @Nullable
    public final String getPlace() {
        return this.place;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        String str = this.address;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.locality;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.place;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.region;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.country;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setAddress(@Nullable String str) {
        this.address = str;
    }

    public final void setCountry(@Nullable String str) {
        this.country = str;
    }

    public final void setLocality(@Nullable String str) {
        this.locality = str;
    }

    public final void setPlace(@Nullable String str) {
        this.place = str;
    }

    public final void setRegion(@Nullable String str) {
        this.region = str;
    }

    @NotNull
    public String toString() {
        return "SearchResultAddress(address=" + ((Object) this.address) + ", locality=" + ((Object) this.locality) + ", place=" + ((Object) this.place) + ", region=" + ((Object) this.region) + ", country=" + ((Object) this.country) + ')';
    }

    public /* synthetic */ SearchResultAddress(String str, String str2, String str3, String str4, String str5, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : str4, (i7 & 16) != 0 ? null : str5);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchResultAddress(@NotNull SearchAddress searchAddress) {
        this(SearchAddress.formattedAddress$default(searchAddress, null, 1, null), null, null, null, null, 30, null);
        Intrinsics.j(searchAddress, "searchAddress");
        this.locality = searchAddress.getLocality();
        this.place = searchAddress.getPlace();
        this.region = searchAddress.getRegion();
        this.country = searchAddress.getCountry();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchResultAddress(@NotNull Feature searchAddress) {
        this(searchAddress.getProperties().getAddress(), null, null, null, null, 30, null);
        Intrinsics.j(searchAddress, "searchAddress");
        this.locality = searchAddress.getProperties().getContext().getLocality().getName();
        this.place = searchAddress.getProperties().getContext().getPlace().getName();
        this.region = searchAddress.getProperties().getContext().getRegion().getName();
        this.country = searchAddress.getProperties().getContext().getCountry().getName();
    }

    public SearchResultAddress(@Nullable String str, @Nullable List<? extends CarmenContext> list) {
        this(str, null, null, null, null, 30, null);
        if (list == null) {
            return;
        }
        for (CarmenContext carmenContext : list) {
            String strId = carmenContext.id();
            if (strId != null) {
                if (!m.I(strId, "locality", false, 2, null)) {
                    if (!m.I(strId, "place", false, 2, null)) {
                        if (!m.I(strId, "region", false, 2, null)) {
                            if (m.I(strId, "country", false, 2, null)) {
                                setCountry(carmenContext.text());
                            }
                        } else {
                            setRegion(carmenContext.text());
                        }
                    } else {
                        setPlace(carmenContext.text());
                    }
                } else {
                    setLocality(carmenContext.text());
                }
            }
        }
    }
}
