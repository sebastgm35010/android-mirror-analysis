package com.mapbox.search;

import com.mapbox.search.record.FavoritesDataProvider;
import com.mapbox.search.record.HistoryDataProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/ServiceProvider;", "", "favoritesDataProvider", "Lcom/mapbox/search/record/FavoritesDataProvider;", "historyDataProvider", "Lcom/mapbox/search/record/HistoryDataProvider;", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ServiceProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/ServiceProvider$Companion;", "", "()V", "INSTANCE", "Lcom/mapbox/search/ServiceProvider;", "getInstance$annotations", "getInstance", "()Lcom/mapbox/search/ServiceProvider;", "INTERNAL_INSTANCE", "Lcom/mapbox/search/InternalServiceProvider;", "getINTERNAL_INSTANCE$mapbox_search_android_ndk27_release", "()Lcom/mapbox/search/InternalServiceProvider;", "setINTERNAL_INSTANCE$mapbox_search_android_ndk27_release", "(Lcom/mapbox/search/InternalServiceProvider;)V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static /* synthetic */ InternalServiceProvider INTERNAL_INSTANCE;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        @NotNull
        public final InternalServiceProvider getINTERNAL_INSTANCE$mapbox_search_android_ndk27_release() {
            InternalServiceProvider internalServiceProvider = INTERNAL_INSTANCE;
            if (internalServiceProvider != null) {
                return internalServiceProvider;
            }
            Intrinsics.B("INTERNAL_INSTANCE");
            return null;
        }

        @JvmName(name = "getInstance")
        @NotNull
        public final ServiceProvider getInstance() {
            return getINTERNAL_INSTANCE$mapbox_search_android_ndk27_release();
        }

        public final void setINTERNAL_INSTANCE$mapbox_search_android_ndk27_release(@NotNull InternalServiceProvider internalServiceProvider) {
            Intrinsics.j(internalServiceProvider, "<set-?>");
            INTERNAL_INSTANCE = internalServiceProvider;
        }
    }

    @JvmName(name = "getInstance")
    @NotNull
    static ServiceProvider getInstance() {
        return INSTANCE.getInstance();
    }

    @NotNull
    FavoritesDataProvider favoritesDataProvider();

    @NotNull
    HistoryDataProvider historyDataProvider();
}
