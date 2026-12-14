package com.mapbox.maps.plugin.logo;

import androidx.annotation.Px;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u000e\u001a\u00020\u000fH&J0\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u0012\u001a\u00020\t2\b\b\u0001\u0010\u0013\u001a\u00020\t2\b\b\u0001\u0010\u0014\u001a\u00020\tH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/mapbox/maps/plugin/logo/LogoView;", "", "logoEnabled", "", "getLogoEnabled", "()Z", "setLogoEnabled", "(Z)V", "logoGravity", "", "getLogoGravity", "()I", "setLogoGravity", "(I)V", "requestLayout", "", "setLogoMargins", "left", "top", "right", "bottom", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LogoView {
    boolean getLogoEnabled();

    int getLogoGravity();

    void requestLayout();

    void setLogoEnabled(boolean z6);

    void setLogoGravity(int i7);

    void setLogoMargins(@Px int left, @Px int top2, @Px int right, @Px int bottom);
}
