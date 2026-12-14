package com.mapbox.search.autocomplete;

import com.google.android.gms.actions.SearchIntents;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseSearchSdkInitializerImpl;
import com.mapbox.search.base.location.LocationUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J9\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00032\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\fJ)\u0010\r\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u000f\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0010JQ\u0010\u0011\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00032\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocomplete;", "", "reverse", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "options", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "select", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteResult;", "suggestion", "(Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suggestions", SearchIntents.EXTRA_QUERY, "", "region", "Lcom/mapbox/geojson/BoundingBox;", "proximity", "(Ljava/lang/String;Lcom/mapbox/geojson/BoundingBox;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autocomplete/PlaceAutocompleteOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface PlaceAutocomplete {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocomplete$Companion;", "", "()V", "create", "Lcom/mapbox/search/autocomplete/PlaceAutocomplete;", "accessToken", "", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static /* synthetic */ PlaceAutocomplete create$default(Companion companion, String str, LocationEngine locationEngine, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                locationEngine = LocationUtilsKt.defaultLocationEngine$default(null, 1, null);
            }
            return companion.create(str, locationEngine);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PlaceAutocomplete create(@NotNull String accessToken) {
            Intrinsics.j(accessToken, "accessToken");
            return create$default(this, accessToken, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PlaceAutocomplete create(@NotNull String accessToken, @NotNull LocationEngine locationEngine) {
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(locationEngine, "locationEngine");
            return PlaceAutocompleteImpl.INSTANCE.create(accessToken, BaseSearchSdkInitializerImpl.INSTANCE.getApp(), locationEngine);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object reverse$default(PlaceAutocomplete placeAutocomplete, Point point, PlaceAutocompleteOptions placeAutocompleteOptions, Continuation continuation, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reverse");
            }
            if ((i7 & 2) != 0) {
                placeAutocompleteOptions = new PlaceAutocompleteOptions(0, null, null, null, null, 31, null);
            }
            return placeAutocomplete.reverse(point, placeAutocompleteOptions, continuation);
        }

        public static /* synthetic */ Object suggestions$default(PlaceAutocomplete placeAutocomplete, String str, BoundingBox boundingBox, Point point, PlaceAutocompleteOptions placeAutocompleteOptions, Continuation continuation, int i7, Object obj) {
            if (obj == null) {
                return placeAutocomplete.suggestions(str, (i7 & 2) != 0 ? null : boundingBox, (i7 & 4) != 0 ? null : point, (i7 & 8) != 0 ? new PlaceAutocompleteOptions(0, null, null, null, null, 31, null) : placeAutocompleteOptions, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: suggestions");
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static PlaceAutocomplete create(@NotNull String str) {
        return INSTANCE.create(str);
    }

    @Nullable
    Object reverse(@NotNull Point point, @NotNull PlaceAutocompleteOptions placeAutocompleteOptions, @NotNull Continuation<? super Expected<Exception, List<PlaceAutocompleteSuggestion>>> continuation);

    @Nullable
    Object select(@NotNull PlaceAutocompleteSuggestion placeAutocompleteSuggestion, @NotNull Continuation<? super Expected<Exception, PlaceAutocompleteResult>> continuation);

    @Nullable
    Object suggestions(@NotNull String str, @Nullable BoundingBox boundingBox, @Nullable Point point, @NotNull PlaceAutocompleteOptions placeAutocompleteOptions, @NotNull Continuation<? super Expected<Exception, List<PlaceAutocompleteSuggestion>>> continuation);

    @JvmStatic
    @JvmOverloads
    @NotNull
    static PlaceAutocomplete create(@NotNull String str, @NotNull LocationEngine locationEngine) {
        return INSTANCE.create(str, locationEngine);
    }
}
