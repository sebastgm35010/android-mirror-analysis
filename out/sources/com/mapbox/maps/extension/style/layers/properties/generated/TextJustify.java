package com.mapbox.maps.extension.style.layers.properties.generated;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/properties/generated/TextJustify;", "", "Lcom/mapbox/maps/extension/style/layers/properties/generated/LayerProperty;", EasyDriveProp.VALUE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AUTO", "LEFT", "CENTER", "RIGHT", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum TextJustify implements LayerProperty {
    AUTO(TtmlNode.TEXT_EMPHASIS_AUTO),
    LEFT("left"),
    CENTER(TtmlNode.CENTER),
    RIGHT("right");


    @NotNull
    private final String value;

    TextJustify(String str) {
        this.value = str;
    }

    @Override // com.mapbox.maps.extension.style.layers.properties.generated.LayerProperty
    @NotNull
    public String getValue() {
        return this.value;
    }
}
