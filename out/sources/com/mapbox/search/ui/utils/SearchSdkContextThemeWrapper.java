package com.mapbox.search.ui.utils;

import android.content.Context;
import androidx.appcompat.view.ContextThemeWrapper;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/search/ui/utils/SearchSdkContextThemeWrapper;", "Landroidx/appcompat/view/ContextThemeWrapper;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class SearchSdkContextThemeWrapper extends ContextThemeWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSdkContextThemeWrapper(@NotNull Context context) {
        super(context, ContextKt.resolveAttr(context, R.attr.mapboxSearchSdkTheme, R.style.MapboxSearchSdk_Theme_Auto));
        Intrinsics.j(context, "context");
    }
}
