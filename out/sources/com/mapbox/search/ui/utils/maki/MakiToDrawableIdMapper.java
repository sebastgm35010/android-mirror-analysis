package com.mapbox.search.ui.utils.maki;

import androidx.annotation.DrawableRes;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.search.ui.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\rR'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/ui/utils/maki/MakiToDrawableIdMapper;", "", "()V", "makiIconsMap", "", "", "", "getMakiIconsMap", "()Ljava/util/Map;", "makiIconsMap$delegate", "Lkotlin/Lazy;", "getDrawableIdByMaki", "maki", "(Ljava/lang/String;)Ljava/lang/Integer;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MakiToDrawableIdMapper {

    @NotNull
    public static final MakiToDrawableIdMapper INSTANCE = new MakiToDrawableIdMapper();

    /* JADX INFO: renamed from: makiIconsMap$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy makiIconsMap = LazyKt__LazyJVMKt.b(new Function0<HashMap<String, Integer>>() { // from class: com.mapbox.search.ui.utils.maki.MakiToDrawableIdMapper$makiIconsMap$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HashMap<String, Integer> invoke() {
            HashMap<String, Integer> map = new HashMap<>(250);
            map.put("aerialway", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_aerialway));
            map.put("airfield", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_airfield));
            map.put(PlaceTypes.AIRPORT, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_airport));
            map.put("alcohol-shop", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_alcohol_shop));
            map.put("american-football", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_american_football));
            map.put("amusement-park", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_amusement_park));
            map.put(PlaceTypes.AQUARIUM, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_aquarium));
            map.put("art-gallery", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_art_gallery));
            map.put("attraction", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_attraction));
            map.put(PlaceTypes.BAKERY, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bakery));
            map.put(PlaceTypes.BANK, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bank));
            map.put("bank-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bank_jp));
            map.put(PlaceTypes.BAR, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bar));
            map.put("barrier", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_barrier));
            map.put("baseball", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_baseball));
            map.put("basketball", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_basketball));
            map.put("bbq", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bbq));
            map.put("beach", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_beach));
            map.put("beer", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_beer));
            map.put("bicycle", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bicycle));
            map.put("bicycle-share", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bicycle_share));
            map.put("blood-bank", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_blood_bank));
            map.put("bowling-alley", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bowling_alley));
            map.put("bridge", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bridge));
            map.put(MapExtensionsKt.BUILDING_LAYER, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_building));
            map.put("building-alt1", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_building_alt1));
            map.put("bus", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_bus));
            map.put(PlaceTypes.CAFE, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_cafe));
            map.put("campsite", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_campsite));
            map.put("car", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_car));
            map.put("car-rental", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_car_rental));
            map.put("car-repair", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_car_repair));
            map.put(PlaceTypes.CASINO, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_casino));
            map.put("castle", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_castle));
            map.put("castle-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_castle_jp));
            map.put(PlaceTypes.CEMETERY, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_cemetery));
            map.put("cemetery-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_cemetery_jp));
            map.put("charging-station", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_charging_station));
            map.put("cinema", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_cinema));
            map.put(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_circle));
            map.put("circle-stroked", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_circle_stroked));
            map.put("city", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_city));
            map.put("clothing-store", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_clothing_store));
            map.put("college", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_college));
            map.put("college-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_college_jp));
            map.put("commercial", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_commercial));
            map.put("communications-tower", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_communications_tower));
            map.put("confectionery", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_confectionery));
            map.put("convenience", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_convenience));
            map.put("cricket", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_cricket));
            map.put("cross", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_cross));
            map.put("dam", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_dam));
            map.put("danger", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_danger));
            map.put("defibrillator", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_defibrillator));
            map.put(PlaceTypes.DENTIST, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_dentist));
            map.put(PlaceTypes.DOCTOR, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_doctor));
            map.put("dog-park", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_dog_park));
            map.put("drinking-water", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_drinking_water));
            map.put(PlaceTypes.EMBASSY, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_embassy));
            map.put("emergency-phone", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_emergency_phone));
            map.put(BannerComponents.EXPRESSWAY_ENTRANCE, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_entrance));
            map.put("entrance-alt1", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_entrance_alt1));
            map.put("farm", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_farm));
            map.put("fast-food", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_fast_food));
            map.put("fence", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_fence));
            map.put(DirectionsCriteria.EXCLUDE_FERRY, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_ferry));
            map.put("fire-station", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_fire_station));
            map.put("fire-station-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_fire_station_jp));
            map.put("fitness-centre", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_fitness_centre));
            map.put(PlaceTypes.FLORIST, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_florist));
            map.put("fuel", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_fuel));
            map.put("furniture", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_furniture));
            map.put("gaming", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_gaming));
            map.put("garden", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_garden));
            map.put("garden-centre", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_garden_centre));
            map.put("gift", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_gift));
            map.put("globe", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_globe));
            map.put("golf", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_golf));
            map.put("grocery", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_grocery));
            map.put("hairdresser", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_hairdresser));
            map.put("harbor", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_harbor));
            map.put("hardware", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_hardware));
            map.put("heart", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_heart));
            map.put("heliport", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_heliport));
            map.put(EasyDriveProp.HOME, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_home));
            map.put("horse-riding", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_horse_riding));
            map.put(PlaceTypes.HOSPITAL, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_hospital));
            map.put("hospital-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_hospital_jp));
            map.put("ice-cream", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_ice_cream));
            map.put("industry", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_industry));
            map.put(TtmlNode.TAG_INFORMATION, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_information));
            map.put("jewelry-store", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_jewelry_store));
            map.put("karaoke", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_karaoke));
            map.put(PlaceTypes.LANDMARK, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_landmark));
            map.put("landmark-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_landmark_jp));
            map.put("landuse", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_landuse));
            map.put(PlaceTypes.LAUNDRY, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_laundry));
            map.put(PlaceTypes.LIBRARY, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_library));
            map.put("lighthouse", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_lighthouse));
            map.put(PlaceTypes.LODGING, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_lodging));
            map.put("logging", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_logging));
            map.put("marker", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_marker));
            map.put("marker-stroked", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_marker_stroked));
            map.put("mobile-phone", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_mobile_phone));
            map.put("monument", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_monument));
            map.put("mountain", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_mountain));
            map.put(PlaceTypes.MUSEUM, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_museum));
            map.put(EasyDriveProp.MUSIC, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_music));
            map.put("natural", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_natural));
            map.put("optician", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_optician));
            map.put("paint", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_paint));
            map.put(PlaceTypes.PARK, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_park));
            map.put("park-alt1", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_park_alt1));
            map.put(PlaceTypes.PARKING, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_parking));
            map.put("parking-garage", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_parking_garage));
            map.put(PlaceTypes.PHARMACY, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_pharmacy));
            map.put("picnic-site", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_picnic_site));
            map.put("pitch", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_pitch));
            map.put("place-of-worship", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_place_of_worship));
            map.put("playground", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_playground));
            map.put(PlaceTypes.POLICE, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_police));
            map.put("police-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_police_jp));
            map.put("post", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_post));
            map.put("post-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_post_jp));
            map.put("prison", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_prison));
            map.put("rail", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_rail));
            map.put("rail-light", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_rail_light));
            map.put("rail-metro", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_rail_metro));
            map.put("ranger-station", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_ranger_station));
            map.put("recycling", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_recycling));
            map.put("religious-buddhist", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_religious_buddhist));
            map.put("religious-christian", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_religious_christian));
            map.put("religious-jewish", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_religious_jewish));
            map.put("religious-muslim", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_religious_muslim));
            map.put("religious-shinto", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_religious_shinto));
            map.put("residential-community", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_residential_community));
            map.put("restaurant", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_restaurant));
            map.put("restaurant-noodle", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_restaurant_noodle));
            map.put("restaurant-pizza", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_restaurant_pizza));
            map.put("restaurant-seafood", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_restaurant_seafood));
            map.put("roadblock", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_roadblock));
            map.put("rocket", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_rocket));
            map.put(PlaceTypes.SCHOOL, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_school));
            map.put("school-JP", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_school_jp));
            map.put("scooter", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_scooter));
            map.put("shelter", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_shelter));
            map.put("shoe", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_shoe));
            map.put("shop", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_shop));
            map.put("skateboard", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_skateboard));
            map.put("skiing", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_skiing));
            map.put("slaughterhouse", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_slaughterhouse));
            map.put("slipway", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_slipway));
            map.put("snowmobile", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_snowmobile));
            map.put("soccer", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_soccer));
            map.put("square", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_square));
            map.put("square-stroked", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_square_stroked));
            map.put(PlaceTypes.STADIUM, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_stadium));
            map.put("star", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_star));
            map.put("star-stroked", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_star_stroked));
            map.put("suitcase", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_suitcase));
            map.put("sushi", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_sushi));
            map.put("swimming", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_swimming));
            map.put("table-tennis", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_table_tennis));
            map.put("teahouse", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_teahouse));
            map.put("telephone", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_telephone));
            map.put("tennis", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_tennis));
            map.put("theatre", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_theatre));
            map.put("toilet", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_toilet));
            map.put("town", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_town));
            map.put("town-hall", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_town_hall));
            map.put("triangle", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_triangle));
            map.put("triangle-stroked", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_triangle_stroked));
            map.put("veterinary", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_veterinary));
            map.put("viewpoint", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_viewpoint));
            map.put("village", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_village));
            map.put("volcano", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_volcano));
            map.put("volleyball", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_volleyball));
            map.put("warehouse", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_warehouse));
            map.put("waste-basket", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_waste_basket));
            map.put("watch", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_watch));
            map.put("water", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_water));
            map.put("waterfall", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_waterfall));
            map.put("watermill", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_watermill));
            map.put("wetland", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_wetland));
            map.put("wheelchair", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_wheelchair));
            map.put("windmill", Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_windmill));
            map.put(PlaceTypes.ZOO, Integer.valueOf(R.drawable.mapbox_search_sdk_ic_maki_zoo));
            return map;
        }
    });

    private MakiToDrawableIdMapper() {
    }

    private final Map<String, Integer> getMakiIconsMap() {
        return (Map) makiIconsMap.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @DrawableRes
    @Nullable
    public final Integer getDrawableIdByMaki(@Nullable String maki) {
        return getMakiIconsMap().get(maki);
    }
}
