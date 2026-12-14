package com.carbit.map.sdk.entity;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\t\u0010*\u001a\u00020\u0011HÆ\u0003JY\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00063"}, d2 = {"Lcom/carbit/map/sdk/entity/Context;", "", "address", "Lcom/carbit/map/sdk/entity/Address;", "country", "Lcom/carbit/map/sdk/entity/Country;", "locality", "Lcom/carbit/map/sdk/entity/Locality;", "neighborhood", "Lcom/carbit/map/sdk/entity/Neighborhood;", "place", "Lcom/carbit/map/sdk/entity/Place;", "postcode", "Lcom/carbit/map/sdk/entity/Postcode;", "region", "Lcom/carbit/map/sdk/entity/Region;", V6FeatureType.STREET, "Lcom/carbit/map/sdk/entity/Street;", "(Lcom/carbit/map/sdk/entity/Address;Lcom/carbit/map/sdk/entity/Country;Lcom/carbit/map/sdk/entity/Locality;Lcom/carbit/map/sdk/entity/Neighborhood;Lcom/carbit/map/sdk/entity/Place;Lcom/carbit/map/sdk/entity/Postcode;Lcom/carbit/map/sdk/entity/Region;Lcom/carbit/map/sdk/entity/Street;)V", "getAddress", "()Lcom/carbit/map/sdk/entity/Address;", "getCountry", "()Lcom/carbit/map/sdk/entity/Country;", "getLocality", "()Lcom/carbit/map/sdk/entity/Locality;", "getNeighborhood", "()Lcom/carbit/map/sdk/entity/Neighborhood;", "getPlace", "()Lcom/carbit/map/sdk/entity/Place;", "getPostcode", "()Lcom/carbit/map/sdk/entity/Postcode;", "getRegion", "()Lcom/carbit/map/sdk/entity/Region;", "getStreet", "()Lcom/carbit/map/sdk/entity/Street;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Context {

    @NotNull
    private final Address address;

    @NotNull
    private final Country country;

    @NotNull
    private final Locality locality;

    @NotNull
    private final Neighborhood neighborhood;

    @NotNull
    private final Place place;

    @NotNull
    private final Postcode postcode;

    @NotNull
    private final Region region;

    @NotNull
    private final Street street;

    public Context(@NotNull Address address, @NotNull Country country, @NotNull Locality locality, @NotNull Neighborhood neighborhood, @NotNull Place place, @NotNull Postcode postcode, @NotNull Region region, @NotNull Street street) {
        Intrinsics.j(address, "address");
        Intrinsics.j(country, "country");
        Intrinsics.j(locality, "locality");
        Intrinsics.j(neighborhood, "neighborhood");
        Intrinsics.j(place, "place");
        Intrinsics.j(postcode, "postcode");
        Intrinsics.j(region, "region");
        Intrinsics.j(street, "street");
        this.address = address;
        this.country = country;
        this.locality = locality;
        this.neighborhood = neighborhood;
        this.place = place;
        this.postcode = postcode;
        this.region = region;
        this.street = street;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Country getCountry() {
        return this.country;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Locality getLocality() {
        return this.locality;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Neighborhood getNeighborhood() {
        return this.neighborhood;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Place getPlace() {
        return this.place;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Postcode getPostcode() {
        return this.postcode;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Region getRegion() {
        return this.region;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Street getStreet() {
        return this.street;
    }

    @NotNull
    public final Context copy(@NotNull Address address, @NotNull Country country, @NotNull Locality locality, @NotNull Neighborhood neighborhood, @NotNull Place place, @NotNull Postcode postcode, @NotNull Region region, @NotNull Street street) {
        Intrinsics.j(address, "address");
        Intrinsics.j(country, "country");
        Intrinsics.j(locality, "locality");
        Intrinsics.j(neighborhood, "neighborhood");
        Intrinsics.j(place, "place");
        Intrinsics.j(postcode, "postcode");
        Intrinsics.j(region, "region");
        Intrinsics.j(street, "street");
        return new Context(address, country, locality, neighborhood, place, postcode, region, street);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Context)) {
            return false;
        }
        Context context = (Context) other;
        return Intrinsics.e(this.address, context.address) && Intrinsics.e(this.country, context.country) && Intrinsics.e(this.locality, context.locality) && Intrinsics.e(this.neighborhood, context.neighborhood) && Intrinsics.e(this.place, context.place) && Intrinsics.e(this.postcode, context.postcode) && Intrinsics.e(this.region, context.region) && Intrinsics.e(this.street, context.street);
    }

    @NotNull
    public final Address getAddress() {
        return this.address;
    }

    @NotNull
    public final Country getCountry() {
        return this.country;
    }

    @NotNull
    public final Locality getLocality() {
        return this.locality;
    }

    @NotNull
    public final Neighborhood getNeighborhood() {
        return this.neighborhood;
    }

    @NotNull
    public final Place getPlace() {
        return this.place;
    }

    @NotNull
    public final Postcode getPostcode() {
        return this.postcode;
    }

    @NotNull
    public final Region getRegion() {
        return this.region;
    }

    @NotNull
    public final Street getStreet() {
        return this.street;
    }

    public int hashCode() {
        return (((((((((((((this.address.hashCode() * 31) + this.country.hashCode()) * 31) + this.locality.hashCode()) * 31) + this.neighborhood.hashCode()) * 31) + this.place.hashCode()) * 31) + this.postcode.hashCode()) * 31) + this.region.hashCode()) * 31) + this.street.hashCode();
    }

    @NotNull
    public String toString() {
        return "Context(address=" + this.address + ", country=" + this.country + ", locality=" + this.locality + ", neighborhood=" + this.neighborhood + ", place=" + this.place + ", postcode=" + this.postcode + ", region=" + this.region + ", street=" + this.street + ')';
    }
}
