package com.mapbox.navigation.ui.speedlimit;

import androidx.annotation.StyleRes;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitConfig;", "", "()V", TtmlNode.TAG_STYLE, "", "getStyle", "()I", "setStyle", "(I)V", "textAppearance", "getTextAppearance", "setTextAppearance", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class SpeedLimitConfig {

    @StyleRes
    private int style = R.style.MapboxStyleSpeedLimit;

    @StyleRes
    private int textAppearance;

    public final int getStyle() {
        return this.style;
    }

    public final int getTextAppearance() {
        return this.textAppearance;
    }

    public final void setStyle(int i7) {
        this.style = i7;
    }

    public final void setTextAppearance(int i7) {
        this.textAppearance = i7;
    }
}
