package com.mapbox.maps.extension.observable.model;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/extension/observable/model/RequestType;", "", EasyDriveProp.VALUE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", GrsBaseInfo.CountryCodeSource.UNKNOWN, "STYLE", "SOURCE", "TILE", "GLYPHS", "SPRITE_IMAGE", "SPRITE_JSON", "IMAGE", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum RequestType {
    UNKNOWN("unknown"),
    STYLE(TtmlNode.TAG_STYLE),
    SOURCE("source"),
    TILE("tile"),
    GLYPHS("glyphs"),
    SPRITE_IMAGE("sprite-image"),
    SPRITE_JSON("sprite-json"),
    IMAGE("image");


    @NotNull
    private final String value;

    RequestType(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
