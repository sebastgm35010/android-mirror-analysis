package com.mapbox.search.ui.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"wrapWithSearchTheme", "Landroid/content/Context;", "context", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ThemePatcherKt {
    @NotNull
    public static final Context wrapWithSearchTheme(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return context instanceof SearchSdkContextThemeWrapper ? context : new SearchSdkContextThemeWrapper(context);
    }
}
