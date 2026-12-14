package com.mapbox.search.base.utils.orientation;

import android.app.Application;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/utils/orientation/AndroidScreenOrientationProvider;", "Lcom/mapbox/search/base/utils/orientation/ScreenOrientationProvider;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "(Landroid/app/Application;)V", "provideOrientation", "Lcom/mapbox/search/base/utils/orientation/ScreenOrientation;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AndroidScreenOrientationProvider implements ScreenOrientationProvider {

    @NotNull
    private final Application application;

    public AndroidScreenOrientationProvider(@NotNull Application application) {
        Intrinsics.j(application, "application");
        this.application = application;
    }

    @Override // com.mapbox.search.base.utils.orientation.ScreenOrientationProvider
    @NotNull
    public ScreenOrientation provideOrientation() {
        int i7 = this.application.getResources().getConfiguration().orientation;
        if (i7 == 1) {
            return ScreenOrientation.PORTRAIT;
        }
        if (i7 == 2) {
            return ScreenOrientation.LANDSCAPE;
        }
        throw new IllegalStateException("Unknown android orientation code (= " + i7 + ')');
    }
}
