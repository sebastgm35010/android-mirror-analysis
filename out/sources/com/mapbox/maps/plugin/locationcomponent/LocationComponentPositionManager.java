package com.mapbox.maps.plugin.locationcomponent;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.extension.style.StyleInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u001a\u0010\u0012\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPositionManager;", "", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/StyleManagerInterface;", "layerAbove", "", "layerBelow", "(Lcom/mapbox/maps/StyleManagerInterface;Ljava/lang/String;Ljava/lang/String;)V", "getLayerAbove$plugin_locationcomponent_publicRelease", "()Ljava/lang/String;", "setLayerAbove$plugin_locationcomponent_publicRelease", "(Ljava/lang/String;)V", "getLayerBelow$plugin_locationcomponent_publicRelease", "setLayerBelow$plugin_locationcomponent_publicRelease", "addLayerToMap", "", "layer", "Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerWrapper;", "update", "", "updateStyle", "Lcom/mapbox/maps/extension/style/StyleInterface;", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationComponentPositionManager {

    @Nullable
    private String layerAbove;

    @Nullable
    private String layerBelow;

    @NotNull
    private StyleManagerInterface style;

    public LocationComponentPositionManager(@NotNull StyleManagerInterface style, @Nullable String str, @Nullable String str2) {
        Intrinsics.j(style, "style");
        this.style = style;
        this.layerAbove = str;
        this.layerBelow = str2;
    }

    public final void addLayerToMap(@NotNull LocationLayerWrapper layer) {
        Intrinsics.j(layer, "layer");
        if (this.layerAbove != null) {
            layer.bindTo(this.style, new LayerPosition(this.layerAbove, null, null));
        } else if (this.layerBelow != null) {
            layer.bindTo(this.style, new LayerPosition(null, this.layerBelow, null));
        } else {
            layer.bindTo(this.style, null);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getLayerAbove$plugin_locationcomponent_publicRelease, reason: from getter */
    public final String getLayerAbove() {
        return this.layerAbove;
    }

    @Nullable
    /* JADX INFO: renamed from: getLayerBelow$plugin_locationcomponent_publicRelease, reason: from getter */
    public final String getLayerBelow() {
        return this.layerBelow;
    }

    public final void setLayerAbove$plugin_locationcomponent_publicRelease(@Nullable String str) {
        this.layerAbove = str;
    }

    public final void setLayerBelow$plugin_locationcomponent_publicRelease(@Nullable String str) {
        this.layerBelow = str;
    }

    public final boolean update(@Nullable String layerAbove, @Nullable String layerBelow) {
        String str;
        String str2;
        boolean z6 = (!Intrinsics.e(this.layerAbove, layerAbove) && ((str2 = this.layerAbove) == null || !Intrinsics.e(str2, layerAbove))) || (!Intrinsics.e(this.layerBelow, layerBelow) && ((str = this.layerBelow) == null || !Intrinsics.e(str, layerBelow)));
        this.layerAbove = layerAbove;
        this.layerBelow = layerBelow;
        return z6;
    }

    public final void updateStyle(@NotNull StyleInterface style) {
        Intrinsics.j(style, "style");
        this.style = style;
    }
}
