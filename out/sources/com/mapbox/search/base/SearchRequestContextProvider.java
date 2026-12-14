package com.mapbox.search.base;

import android.app.Application;
import com.mapbox.search.base.result.SearchRequestContext;
import com.mapbox.search.base.utils.AndroidKeyboardLocaleProvider;
import com.mapbox.search.base.utils.KeyboardLocaleProvider;
import com.mapbox.search.base.utils.orientation.AndroidScreenOrientationProvider;
import com.mapbox.search.base.utils.orientation.ScreenOrientationProvider;
import com.mapbox.search.internal.bindgen.ApiType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\rj\u0002`\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/base/SearchRequestContextProvider;", "", "app", "Landroid/app/Application;", "(Landroid/app/Application;)V", "keyboardLocaleProvider", "Lcom/mapbox/search/base/utils/KeyboardLocaleProvider;", "orientationProvider", "Lcom/mapbox/search/base/utils/orientation/ScreenOrientationProvider;", "(Lcom/mapbox/search/base/utils/KeyboardLocaleProvider;Lcom/mapbox/search/base/utils/orientation/ScreenOrientationProvider;)V", "provide", "Lcom/mapbox/search/base/result/SearchRequestContext;", "apiType", "Lcom/mapbox/search/internal/bindgen/ApiType;", "Lcom/mapbox/search/base/core/CoreApiType;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchRequestContextProvider {

    @NotNull
    private final KeyboardLocaleProvider keyboardLocaleProvider;

    @NotNull
    private final ScreenOrientationProvider orientationProvider;

    public SearchRequestContextProvider(@NotNull KeyboardLocaleProvider keyboardLocaleProvider, @NotNull ScreenOrientationProvider orientationProvider) {
        Intrinsics.j(keyboardLocaleProvider, "keyboardLocaleProvider");
        Intrinsics.j(orientationProvider, "orientationProvider");
        this.keyboardLocaleProvider = keyboardLocaleProvider;
        this.orientationProvider = orientationProvider;
    }

    @NotNull
    public final SearchRequestContext provide(@NotNull ApiType apiType) {
        Intrinsics.j(apiType, "apiType");
        return new SearchRequestContext(apiType, this.keyboardLocaleProvider.provideKeyboardLocale(), this.orientationProvider.provideOrientation(), null, 8, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchRequestContextProvider(@NotNull Application app) {
        this(new AndroidKeyboardLocaleProvider(app), new AndroidScreenOrientationProvider(app));
        Intrinsics.j(app, "app");
    }
}
