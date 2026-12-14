package com.mapbox.search.base.utils.orientation;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mapbox/search/base/utils/orientation/ScreenOrientationProvider;", "", "provideOrientation", "Lcom/mapbox/search/base/utils/orientation/ScreenOrientation;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ScreenOrientationProvider {
    @Nullable
    ScreenOrientation provideOrientation();
}
