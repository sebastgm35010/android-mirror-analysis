package com.mapbox.navigation.base.trip.model.roadobject.reststop;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/reststop/AmenityType;", "", "()V", DirectionsCriteria.AMENITY_TYPE_ATM, "", "BABY_CARE", "COFFEE", "ELECTRIC_CHARGING_STATION", "FACILITIES_FOR_DISABLED", DirectionsCriteria.AMENITY_TYPE_FAX, "GAS_STATION", "HOTEL", "HOTSPRING", "INFO", "PICNIC_SHELTER", "POST", "RESTAURANT", "SHOP", "SHOWER", "SNACK", "TELEPHONE", "TOILET", "UNDEFINED", "Type", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AmenityType {

    @NotNull
    public static final String ATM = "atm";

    @NotNull
    public static final String BABY_CARE = "baby_care";

    @NotNull
    public static final String COFFEE = "coffee";

    @NotNull
    public static final String ELECTRIC_CHARGING_STATION = "electric_charging_station";

    @NotNull
    public static final String FACILITIES_FOR_DISABLED = "facilities_for_disabled";

    @NotNull
    public static final String FAX = "fax";

    @NotNull
    public static final String GAS_STATION = "gas_station";

    @NotNull
    public static final String HOTEL = "hotel";

    @NotNull
    public static final String HOTSPRING = "hotspring";

    @NotNull
    public static final String INFO = "info";

    @NotNull
    public static final AmenityType INSTANCE = new AmenityType();

    @NotNull
    public static final String PICNIC_SHELTER = "picnic_shelter";

    @NotNull
    public static final String POST = "post";

    @NotNull
    public static final String RESTAURANT = "restaurant";

    @NotNull
    public static final String SHOP = "shop";

    @NotNull
    public static final String SHOWER = "shower";

    @NotNull
    public static final String SNACK = "snack";

    @NotNull
    public static final String TELEPHONE = "telephone";

    @NotNull
    public static final String TOILET = "toilet";

    @NotNull
    public static final String UNDEFINED = "undefined";

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/reststop/AmenityType$Type;", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface Type {
    }

    private AmenityType() {
    }
}
