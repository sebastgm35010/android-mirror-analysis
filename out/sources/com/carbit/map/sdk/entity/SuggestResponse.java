package com.carbit.map.sdk.entity;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.umeng.analytics.pro.bc;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse;", "", "attribution", "", "response_id", "suggestions", "", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAttribution", "()Ljava/lang/String;", "getResponse_id", "getSuggestions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Suggestion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SuggestResponse {

    @NotNull
    private final String attribution;

    @NotNull
    private final String response_id;

    @NotNull
    private final List<Suggestion> suggestions;

    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0003EFGB\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0013HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\nHÆ\u0003J\t\u0010;\u001a\u00020\fHÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003JÁ\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\nHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001c¨\u0006H"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion;", "", "address", "", "brand", "", "brand_id", "context", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context;", "distance", "", "external_ids", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$ExternalIds;", "feature_type", "full_address", bc.N, "maki", "mapbox_id", TtmlNode.TAG_METADATA, "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Metadata;", "name", "place_formatted", "poi_category", "poi_category_ids", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context;ILcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$ExternalIds;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Metadata;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAddress", "()Ljava/lang/String;", "getBrand", "()Ljava/util/List;", "getBrand_id", "getContext", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context;", "getDistance", "()I", "getExternal_ids", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$ExternalIds;", "getFeature_type", "getFull_address", "getLanguage", "getMaki", "getMapbox_id", "getMetadata", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Metadata;", "getName", "getPlace_formatted", "getPoi_category", "getPoi_category_ids", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "Context", "ExternalIds", "Metadata", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Suggestion {

        @NotNull
        private final String address;

        @NotNull
        private final List<String> brand;

        @NotNull
        private final List<String> brand_id;

        @NotNull
        private final Context context;
        private final int distance;

        @NotNull
        private final ExternalIds external_ids;

        @NotNull
        private final String feature_type;

        @NotNull
        private final String full_address;

        @NotNull
        private final String language;

        @NotNull
        private final String maki;

        @NotNull
        private final String mapbox_id;

        @NotNull
        private final Metadata metadata;

        @NotNull
        private final String name;

        @NotNull
        private final String place_formatted;

        @NotNull
        private final List<String> poi_category;

        @NotNull
        private final List<String> poi_category_ids;

        @kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\b3456789:BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\t\u0010*\u001a\u00020\u0011HÆ\u0003JY\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006;"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context;", "", "address", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Address;", "country", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Country;", "locality", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Locality;", "neighborhood", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Neighborhood;", "place", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Place;", "postcode", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Postcode;", "region", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Region;", V6FeatureType.STREET, "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Street;", "(Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Address;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Country;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Locality;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Neighborhood;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Place;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Postcode;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Region;Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Street;)V", "getAddress", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Address;", "getCountry", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Country;", "getLocality", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Locality;", "getNeighborhood", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Neighborhood;", "getPlace", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Place;", "getPostcode", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Postcode;", "getRegion", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Region;", "getStreet", "()Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Street;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Address", "Country", "Locality", "Neighborhood", "Place", "Postcode", "Region", "Street", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Context {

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

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Address;", "", "address_number", "", "name", "street_name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress_number", "()Ljava/lang/String;", "getName", "getStreet_name", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Address {

                @NotNull
                private final String address_number;

                @NotNull
                private final String name;

                @NotNull
                private final String street_name;

                public Address(@NotNull String address_number, @NotNull String name, @NotNull String street_name) {
                    Intrinsics.j(address_number, "address_number");
                    Intrinsics.j(name, "name");
                    Intrinsics.j(street_name, "street_name");
                    this.address_number = address_number;
                    this.name = name;
                    this.street_name = street_name;
                }

                public static /* synthetic */ Address copy$default(Address address, String str, String str2, String str3, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = address.address_number;
                    }
                    if ((i7 & 2) != 0) {
                        str2 = address.name;
                    }
                    if ((i7 & 4) != 0) {
                        str3 = address.street_name;
                    }
                    return address.copy(str, str2, str3);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getAddress_number() {
                    return this.address_number;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getStreet_name() {
                    return this.street_name;
                }

                @NotNull
                public final Address copy(@NotNull String address_number, @NotNull String name, @NotNull String street_name) {
                    Intrinsics.j(address_number, "address_number");
                    Intrinsics.j(name, "name");
                    Intrinsics.j(street_name, "street_name");
                    return new Address(address_number, name, street_name);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Address)) {
                        return false;
                    }
                    Address address = (Address) other;
                    return Intrinsics.e(this.address_number, address.address_number) && Intrinsics.e(this.name, address.name) && Intrinsics.e(this.street_name, address.street_name);
                }

                @NotNull
                public final String getAddress_number() {
                    return this.address_number;
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final String getStreet_name() {
                    return this.street_name;
                }

                public int hashCode() {
                    return (((this.address_number.hashCode() * 31) + this.name.hashCode()) * 31) + this.street_name.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Address(address_number=" + this.address_number + ", name=" + this.name + ", street_name=" + this.street_name + ')';
                }
            }

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Country;", "", "country_code", "", "country_code_alpha_3", "name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountry_code", "()Ljava/lang/String;", "getCountry_code_alpha_3", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Country {

                @NotNull
                private final String country_code;

                @NotNull
                private final String country_code_alpha_3;

                @NotNull
                private final String name;

                public Country(@NotNull String country_code, @NotNull String country_code_alpha_3, @NotNull String name) {
                    Intrinsics.j(country_code, "country_code");
                    Intrinsics.j(country_code_alpha_3, "country_code_alpha_3");
                    Intrinsics.j(name, "name");
                    this.country_code = country_code;
                    this.country_code_alpha_3 = country_code_alpha_3;
                    this.name = name;
                }

                public static /* synthetic */ Country copy$default(Country country, String str, String str2, String str3, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = country.country_code;
                    }
                    if ((i7 & 2) != 0) {
                        str2 = country.country_code_alpha_3;
                    }
                    if ((i7 & 4) != 0) {
                        str3 = country.name;
                    }
                    return country.copy(str, str2, str3);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getCountry_code() {
                    return this.country_code;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getCountry_code_alpha_3() {
                    return this.country_code_alpha_3;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final Country copy(@NotNull String country_code, @NotNull String country_code_alpha_3, @NotNull String name) {
                    Intrinsics.j(country_code, "country_code");
                    Intrinsics.j(country_code_alpha_3, "country_code_alpha_3");
                    Intrinsics.j(name, "name");
                    return new Country(country_code, country_code_alpha_3, name);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Country)) {
                        return false;
                    }
                    Country country = (Country) other;
                    return Intrinsics.e(this.country_code, country.country_code) && Intrinsics.e(this.country_code_alpha_3, country.country_code_alpha_3) && Intrinsics.e(this.name, country.name);
                }

                @NotNull
                public final String getCountry_code() {
                    return this.country_code;
                }

                @NotNull
                public final String getCountry_code_alpha_3() {
                    return this.country_code_alpha_3;
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    return (((this.country_code.hashCode() * 31) + this.country_code_alpha_3.hashCode()) * 31) + this.name.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Country(country_code=" + this.country_code + ", country_code_alpha_3=" + this.country_code_alpha_3 + ", name=" + this.name + ')';
                }
            }

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Locality;", "", "id", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Locality {

                @NotNull
                private final String id;

                @NotNull
                private final String name;

                public Locality(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    this.id = id;
                    this.name = name;
                }

                public static /* synthetic */ Locality copy$default(Locality locality, String str, String str2, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = locality.id;
                    }
                    if ((i7 & 2) != 0) {
                        str2 = locality.name;
                    }
                    return locality.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final Locality copy(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    return new Locality(id, name);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Locality)) {
                        return false;
                    }
                    Locality locality = (Locality) other;
                    return Intrinsics.e(this.id, locality.id) && Intrinsics.e(this.name, locality.name);
                }

                @NotNull
                public final String getId() {
                    return this.id;
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    return (this.id.hashCode() * 31) + this.name.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Locality(id=" + this.id + ", name=" + this.name + ')';
                }
            }

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Neighborhood;", "", "id", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Neighborhood {

                @NotNull
                private final String id;

                @NotNull
                private final String name;

                public Neighborhood(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    this.id = id;
                    this.name = name;
                }

                public static /* synthetic */ Neighborhood copy$default(Neighborhood neighborhood, String str, String str2, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = neighborhood.id;
                    }
                    if ((i7 & 2) != 0) {
                        str2 = neighborhood.name;
                    }
                    return neighborhood.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final Neighborhood copy(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    return new Neighborhood(id, name);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Neighborhood)) {
                        return false;
                    }
                    Neighborhood neighborhood = (Neighborhood) other;
                    return Intrinsics.e(this.id, neighborhood.id) && Intrinsics.e(this.name, neighborhood.name);
                }

                @NotNull
                public final String getId() {
                    return this.id;
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    return (this.id.hashCode() * 31) + this.name.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Neighborhood(id=" + this.id + ", name=" + this.name + ')';
                }
            }

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Place;", "", "id", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Place {

                @NotNull
                private final String id;

                @NotNull
                private final String name;

                public Place(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    this.id = id;
                    this.name = name;
                }

                public static /* synthetic */ Place copy$default(Place place, String str, String str2, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = place.id;
                    }
                    if ((i7 & 2) != 0) {
                        str2 = place.name;
                    }
                    return place.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final Place copy(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    return new Place(id, name);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Place)) {
                        return false;
                    }
                    Place place = (Place) other;
                    return Intrinsics.e(this.id, place.id) && Intrinsics.e(this.name, place.name);
                }

                @NotNull
                public final String getId() {
                    return this.id;
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    return (this.id.hashCode() * 31) + this.name.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Place(id=" + this.id + ", name=" + this.name + ')';
                }
            }

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Postcode;", "", "id", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Postcode {

                @NotNull
                private final String id;

                @NotNull
                private final String name;

                public Postcode(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    this.id = id;
                    this.name = name;
                }

                public static /* synthetic */ Postcode copy$default(Postcode postcode, String str, String str2, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = postcode.id;
                    }
                    if ((i7 & 2) != 0) {
                        str2 = postcode.name;
                    }
                    return postcode.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final Postcode copy(@NotNull String id, @NotNull String name) {
                    Intrinsics.j(id, "id");
                    Intrinsics.j(name, "name");
                    return new Postcode(id, name);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Postcode)) {
                        return false;
                    }
                    Postcode postcode = (Postcode) other;
                    return Intrinsics.e(this.id, postcode.id) && Intrinsics.e(this.name, postcode.name);
                }

                @NotNull
                public final String getId() {
                    return this.id;
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    return (this.id.hashCode() * 31) + this.name.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Postcode(id=" + this.id + ", name=" + this.name + ')';
                }
            }

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Region;", "", "name", "", "region_code", "region_code_full", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getRegion_code", "getRegion_code_full", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Region {

                @NotNull
                private final String name;

                @NotNull
                private final String region_code;

                @NotNull
                private final String region_code_full;

                public Region(@NotNull String name, @NotNull String region_code, @NotNull String region_code_full) {
                    Intrinsics.j(name, "name");
                    Intrinsics.j(region_code, "region_code");
                    Intrinsics.j(region_code_full, "region_code_full");
                    this.name = name;
                    this.region_code = region_code;
                    this.region_code_full = region_code_full;
                }

                public static /* synthetic */ Region copy$default(Region region, String str, String str2, String str3, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = region.name;
                    }
                    if ((i7 & 2) != 0) {
                        str2 = region.region_code;
                    }
                    if ((i7 & 4) != 0) {
                        str3 = region.region_code_full;
                    }
                    return region.copy(str, str2, str3);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getRegion_code() {
                    return this.region_code;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getRegion_code_full() {
                    return this.region_code_full;
                }

                @NotNull
                public final Region copy(@NotNull String name, @NotNull String region_code, @NotNull String region_code_full) {
                    Intrinsics.j(name, "name");
                    Intrinsics.j(region_code, "region_code");
                    Intrinsics.j(region_code_full, "region_code_full");
                    return new Region(name, region_code, region_code_full);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Region)) {
                        return false;
                    }
                    Region region = (Region) other;
                    return Intrinsics.e(this.name, region.name) && Intrinsics.e(this.region_code, region.region_code) && Intrinsics.e(this.region_code_full, region.region_code_full);
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final String getRegion_code() {
                    return this.region_code;
                }

                @NotNull
                public final String getRegion_code_full() {
                    return this.region_code_full;
                }

                public int hashCode() {
                    return (((this.name.hashCode() * 31) + this.region_code.hashCode()) * 31) + this.region_code_full.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Region(name=" + this.name + ", region_code=" + this.region_code + ", region_code_full=" + this.region_code_full + ')';
                }
            }

            @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Context$Street;", "", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class Street {

                @NotNull
                private final String name;

                public Street(@NotNull String name) {
                    Intrinsics.j(name, "name");
                    this.name = name;
                }

                public static /* synthetic */ Street copy$default(Street street, String str, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = street.name;
                    }
                    return street.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final Street copy(@NotNull String name) {
                    Intrinsics.j(name, "name");
                    return new Street(name);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Street) && Intrinsics.e(this.name, ((Street) other).name);
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    return this.name.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Street(name=" + this.name + ')';
                }
            }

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

        @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$ExternalIds;", "", "dataplor", "", "federated", "(Ljava/lang/String;Ljava/lang/String;)V", "getDataplor", "()Ljava/lang/String;", "getFederated", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class ExternalIds {

            @NotNull
            private final String dataplor;

            @NotNull
            private final String federated;

            public ExternalIds(@NotNull String dataplor, @NotNull String federated) {
                Intrinsics.j(dataplor, "dataplor");
                Intrinsics.j(federated, "federated");
                this.dataplor = dataplor;
                this.federated = federated;
            }

            public static /* synthetic */ ExternalIds copy$default(ExternalIds externalIds, String str, String str2, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = externalIds.dataplor;
                }
                if ((i7 & 2) != 0) {
                    str2 = externalIds.federated;
                }
                return externalIds.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDataplor() {
                return this.dataplor;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFederated() {
                return this.federated;
            }

            @NotNull
            public final ExternalIds copy(@NotNull String dataplor, @NotNull String federated) {
                Intrinsics.j(dataplor, "dataplor");
                Intrinsics.j(federated, "federated");
                return new ExternalIds(dataplor, federated);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExternalIds)) {
                    return false;
                }
                ExternalIds externalIds = (ExternalIds) other;
                return Intrinsics.e(this.dataplor, externalIds.dataplor) && Intrinsics.e(this.federated, externalIds.federated);
            }

            @NotNull
            public final String getDataplor() {
                return this.dataplor;
            }

            @NotNull
            public final String getFederated() {
                return this.federated;
            }

            public int hashCode() {
                return (this.dataplor.hashCode() * 31) + this.federated.hashCode();
            }

            @NotNull
            public String toString() {
                return "ExternalIds(dataplor=" + this.dataplor + ", federated=" + this.federated + ')';
            }
        }

        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion$Metadata;", "", "()V", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Metadata {
        }

        public Suggestion(@NotNull String address, @NotNull List<String> brand, @NotNull List<String> brand_id, @NotNull Context context, int i7, @NotNull ExternalIds external_ids, @NotNull String feature_type, @NotNull String full_address, @NotNull String language, @NotNull String maki, @NotNull String mapbox_id, @NotNull Metadata metadata, @NotNull String name, @NotNull String place_formatted, @NotNull List<String> poi_category, @NotNull List<String> poi_category_ids) {
            Intrinsics.j(address, "address");
            Intrinsics.j(brand, "brand");
            Intrinsics.j(brand_id, "brand_id");
            Intrinsics.j(context, "context");
            Intrinsics.j(external_ids, "external_ids");
            Intrinsics.j(feature_type, "feature_type");
            Intrinsics.j(full_address, "full_address");
            Intrinsics.j(language, "language");
            Intrinsics.j(maki, "maki");
            Intrinsics.j(mapbox_id, "mapbox_id");
            Intrinsics.j(metadata, "metadata");
            Intrinsics.j(name, "name");
            Intrinsics.j(place_formatted, "place_formatted");
            Intrinsics.j(poi_category, "poi_category");
            Intrinsics.j(poi_category_ids, "poi_category_ids");
            this.address = address;
            this.brand = brand;
            this.brand_id = brand_id;
            this.context = context;
            this.distance = i7;
            this.external_ids = external_ids;
            this.feature_type = feature_type;
            this.full_address = full_address;
            this.language = language;
            this.maki = maki;
            this.mapbox_id = mapbox_id;
            this.metadata = metadata;
            this.name = name;
            this.place_formatted = place_formatted;
            this.poi_category = poi_category;
            this.poi_category_ids = poi_category_ids;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getMaki() {
            return this.maki;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getMapbox_id() {
            return this.mapbox_id;
        }

        @NotNull
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Metadata getMetadata() {
            return this.metadata;
        }

        @NotNull
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getPlace_formatted() {
            return this.place_formatted;
        }

        @NotNull
        public final List<String> component15() {
            return this.poi_category;
        }

        @NotNull
        public final List<String> component16() {
            return this.poi_category_ids;
        }

        @NotNull
        public final List<String> component2() {
            return this.brand;
        }

        @NotNull
        public final List<String> component3() {
            return this.brand_id;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getDistance() {
            return this.distance;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final ExternalIds getExternal_ids() {
            return this.external_ids;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getFeature_type() {
            return this.feature_type;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getFull_address() {
            return this.full_address;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final Suggestion copy(@NotNull String address, @NotNull List<String> brand, @NotNull List<String> brand_id, @NotNull Context context, int distance, @NotNull ExternalIds external_ids, @NotNull String feature_type, @NotNull String full_address, @NotNull String language, @NotNull String maki, @NotNull String mapbox_id, @NotNull Metadata metadata, @NotNull String name, @NotNull String place_formatted, @NotNull List<String> poi_category, @NotNull List<String> poi_category_ids) {
            Intrinsics.j(address, "address");
            Intrinsics.j(brand, "brand");
            Intrinsics.j(brand_id, "brand_id");
            Intrinsics.j(context, "context");
            Intrinsics.j(external_ids, "external_ids");
            Intrinsics.j(feature_type, "feature_type");
            Intrinsics.j(full_address, "full_address");
            Intrinsics.j(language, "language");
            Intrinsics.j(maki, "maki");
            Intrinsics.j(mapbox_id, "mapbox_id");
            Intrinsics.j(metadata, "metadata");
            Intrinsics.j(name, "name");
            Intrinsics.j(place_formatted, "place_formatted");
            Intrinsics.j(poi_category, "poi_category");
            Intrinsics.j(poi_category_ids, "poi_category_ids");
            return new Suggestion(address, brand, brand_id, context, distance, external_ids, feature_type, full_address, language, maki, mapbox_id, metadata, name, place_formatted, poi_category, poi_category_ids);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Suggestion)) {
                return false;
            }
            Suggestion suggestion = (Suggestion) other;
            return Intrinsics.e(this.address, suggestion.address) && Intrinsics.e(this.brand, suggestion.brand) && Intrinsics.e(this.brand_id, suggestion.brand_id) && Intrinsics.e(this.context, suggestion.context) && this.distance == suggestion.distance && Intrinsics.e(this.external_ids, suggestion.external_ids) && Intrinsics.e(this.feature_type, suggestion.feature_type) && Intrinsics.e(this.full_address, suggestion.full_address) && Intrinsics.e(this.language, suggestion.language) && Intrinsics.e(this.maki, suggestion.maki) && Intrinsics.e(this.mapbox_id, suggestion.mapbox_id) && Intrinsics.e(this.metadata, suggestion.metadata) && Intrinsics.e(this.name, suggestion.name) && Intrinsics.e(this.place_formatted, suggestion.place_formatted) && Intrinsics.e(this.poi_category, suggestion.poi_category) && Intrinsics.e(this.poi_category_ids, suggestion.poi_category_ids);
        }

        @NotNull
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        public final List<String> getBrand() {
            return this.brand;
        }

        @NotNull
        public final List<String> getBrand_id() {
            return this.brand_id;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public final int getDistance() {
            return this.distance;
        }

        @NotNull
        public final ExternalIds getExternal_ids() {
            return this.external_ids;
        }

        @NotNull
        public final String getFeature_type() {
            return this.feature_type;
        }

        @NotNull
        public final String getFull_address() {
            return this.full_address;
        }

        @NotNull
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final String getMaki() {
            return this.maki;
        }

        @NotNull
        public final String getMapbox_id() {
            return this.mapbox_id;
        }

        @NotNull
        public final Metadata getMetadata() {
            return this.metadata;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getPlace_formatted() {
            return this.place_formatted;
        }

        @NotNull
        public final List<String> getPoi_category() {
            return this.poi_category;
        }

        @NotNull
        public final List<String> getPoi_category_ids() {
            return this.poi_category_ids;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((this.address.hashCode() * 31) + this.brand.hashCode()) * 31) + this.brand_id.hashCode()) * 31) + this.context.hashCode()) * 31) + Integer.hashCode(this.distance)) * 31) + this.external_ids.hashCode()) * 31) + this.feature_type.hashCode()) * 31) + this.full_address.hashCode()) * 31) + this.language.hashCode()) * 31) + this.maki.hashCode()) * 31) + this.mapbox_id.hashCode()) * 31) + this.metadata.hashCode()) * 31) + this.name.hashCode()) * 31) + this.place_formatted.hashCode()) * 31) + this.poi_category.hashCode()) * 31) + this.poi_category_ids.hashCode();
        }

        @NotNull
        public String toString() {
            return "Suggestion(address=" + this.address + ", brand=" + this.brand + ", brand_id=" + this.brand_id + ", context=" + this.context + ", distance=" + this.distance + ", external_ids=" + this.external_ids + ", feature_type=" + this.feature_type + ", full_address=" + this.full_address + ", language=" + this.language + ", maki=" + this.maki + ", mapbox_id=" + this.mapbox_id + ", metadata=" + this.metadata + ", name=" + this.name + ", place_formatted=" + this.place_formatted + ", poi_category=" + this.poi_category + ", poi_category_ids=" + this.poi_category_ids + ')';
        }
    }

    public SuggestResponse(@NotNull String attribution, @NotNull String response_id, @NotNull List<Suggestion> suggestions) {
        Intrinsics.j(attribution, "attribution");
        Intrinsics.j(response_id, "response_id");
        Intrinsics.j(suggestions, "suggestions");
        this.attribution = attribution;
        this.response_id = response_id;
        this.suggestions = suggestions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestResponse copy$default(SuggestResponse suggestResponse, String str, String str2, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = suggestResponse.attribution;
        }
        if ((i7 & 2) != 0) {
            str2 = suggestResponse.response_id;
        }
        if ((i7 & 4) != 0) {
            list = suggestResponse.suggestions;
        }
        return suggestResponse.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttribution() {
        return this.attribution;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponse_id() {
        return this.response_id;
    }

    @NotNull
    public final List<Suggestion> component3() {
        return this.suggestions;
    }

    @NotNull
    public final SuggestResponse copy(@NotNull String attribution, @NotNull String response_id, @NotNull List<Suggestion> suggestions) {
        Intrinsics.j(attribution, "attribution");
        Intrinsics.j(response_id, "response_id");
        Intrinsics.j(suggestions, "suggestions");
        return new SuggestResponse(attribution, response_id, suggestions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestResponse)) {
            return false;
        }
        SuggestResponse suggestResponse = (SuggestResponse) other;
        return Intrinsics.e(this.attribution, suggestResponse.attribution) && Intrinsics.e(this.response_id, suggestResponse.response_id) && Intrinsics.e(this.suggestions, suggestResponse.suggestions);
    }

    @NotNull
    public final String getAttribution() {
        return this.attribution;
    }

    @NotNull
    public final String getResponse_id() {
        return this.response_id;
    }

    @NotNull
    public final List<Suggestion> getSuggestions() {
        return this.suggestions;
    }

    public int hashCode() {
        return (((this.attribution.hashCode() * 31) + this.response_id.hashCode()) * 31) + this.suggestions.hashCode();
    }

    @NotNull
    public String toString() {
        return "SuggestResponse(attribution=" + this.attribution + ", response_id=" + this.response_id + ", suggestions=" + this.suggestions + ')';
    }
}
