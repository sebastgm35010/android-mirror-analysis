package com.mapbox.search.ui.view;

import com.mapbox.search.SearchOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/search/ui/view/GlobalViewPreferences;", "", "()V", "DEFAULT_CLICK_DEBOUNCE_MILLIS", "", "DEFAULT_REQUESTS_DEBOUNCE_MILLIS", "", "DEFAULT_SEARCH_OPTIONS", "Lcom/mapbox/search/SearchOptions;", "getDEFAULT_SEARCH_OPTIONS", "()Lcom/mapbox/search/SearchOptions;", "SEARCH_LIMIT", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GlobalViewPreferences {
    public static final long DEFAULT_CLICK_DEBOUNCE_MILLIS = 300;
    public static final int DEFAULT_REQUESTS_DEBOUNCE_MILLIS = 300;
    public static final int SEARCH_LIMIT = 10;

    @NotNull
    public static final GlobalViewPreferences INSTANCE = new GlobalViewPreferences();

    @NotNull
    private static final SearchOptions DEFAULT_SEARCH_OPTIONS = new SearchOptions(null, null, null, null, null, 10, null, 300, null, null, null, null, false, null, 16223, null);

    private GlobalViewPreferences() {
    }

    @NotNull
    public final SearchOptions getDEFAULT_SEARCH_OPTIONS() {
        return DEFAULT_SEARCH_OPTIONS;
    }
}
