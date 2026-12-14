package com.mapbox.search.autofill;

import com.google.android.gms.actions.SearchIntents;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J7\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\fJ)\u0010\r\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\u000e\u001a\u00020\u000fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J7\u0010\u0011\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00060\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofill;", "", "reverse", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "Lcom/mapbox/search/autofill/AddressAutofillResult;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "options", "Lcom/mapbox/search/autofill/AddressAutofillOptions;", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autofill/AddressAutofillOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "select", "suggestion", "Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", "(Lcom/mapbox/search/autofill/AddressAutofillSuggestion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suggestions", SearchIntents.EXTRA_QUERY, "Lcom/mapbox/search/autofill/Query;", "(Lcom/mapbox/search/autofill/Query;Lcom/mapbox/search/autofill/AddressAutofillOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AddressAutofill {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofill$Companion;", "", "()V", "create", "Lcom/mapbox/search/autofill/AddressAutofill;", "accessToken", "", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static /* synthetic */ AddressAutofill create$default(Companion companion, String str, LocationEngine locationEngine, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                locationEngine = LocationUtilsKt.defaultLocationEngine$default(null, 1, null);
            }
            return companion.create(str, locationEngine);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final AddressAutofill create(@NotNull String accessToken) {
            Intrinsics.j(accessToken, "accessToken");
            return create$default(this, accessToken, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final AddressAutofill create(@NotNull String accessToken, @NotNull LocationEngine locationEngine) {
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(locationEngine, "locationEngine");
            return AddressAutofillImpl.INSTANCE.create(accessToken, BaseSearchSdkInitializerImpl.INSTANCE.getApp(), locationEngine);
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static AddressAutofill create(@NotNull String str) {
        return INSTANCE.create(str);
    }

    @Nullable
    Object reverse(@NotNull Point point, @NotNull AddressAutofillOptions addressAutofillOptions, @NotNull Continuation<? super Expected<Exception, List<AddressAutofillResult>>> continuation);

    @Nullable
    Object select(@NotNull AddressAutofillSuggestion addressAutofillSuggestion, @NotNull Continuation<? super Expected<Exception, AddressAutofillResult>> continuation);

    @Nullable
    Object suggestions(@NotNull Query query, @NotNull AddressAutofillOptions addressAutofillOptions, @NotNull Continuation<? super Expected<Exception, List<AddressAutofillSuggestion>>> continuation);

    @JvmStatic
    @JvmOverloads
    @NotNull
    static AddressAutofill create(@NotNull String str, @NotNull LocationEngine locationEngine) {
        return INSTANCE.create(str, locationEngine);
    }
}
