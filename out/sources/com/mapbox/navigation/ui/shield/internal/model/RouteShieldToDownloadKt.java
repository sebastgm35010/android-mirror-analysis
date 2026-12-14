package com.mapbox.navigation.ui.shield.internal.model;

import com.mapbox.api.directions.v5.models.ShieldSprite;
import com.mapbox.api.directions.v5.models.ShieldSprites;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\u0016\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"REQUEST_ACCESS_TOKEN", "", "SPRITE", "SPRITE_BASE_URL", "SPRITE_JSON", "SVG_EXTENSION", "generateSpriteSheetUrl", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxDesign;", "getSpriteFrom", "Lcom/mapbox/api/directions/v5/models/ShieldSprite;", "shieldSprites", "Lcom/mapbox/api/directions/v5/models/ShieldSprites;", "libnavui-shield_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouteShieldToDownloadKt {

    @NotNull
    private static final String REQUEST_ACCESS_TOKEN = "?access_token=";

    @NotNull
    private static final String SPRITE = "/sprite";

    @NotNull
    private static final String SPRITE_BASE_URL = "https://api.mapbox.com/styles/v1/";

    @NotNull
    private static final String SPRITE_JSON = "sprite.json";

    @NotNull
    private static final String SVG_EXTENSION = ".svg";

    @NotNull
    public static final String generateSpriteSheetUrl(@NotNull RouteShieldToDownload.MapboxDesign mapboxDesign) {
        Intrinsics.j(mapboxDesign, "<this>");
        return SPRITE_BASE_URL + mapboxDesign.getShieldSpriteToDownload().getUserId() + '/' + mapboxDesign.getShieldSpriteToDownload().getStyleId() + "/sprite.json?access_token=" + mapboxDesign.getAccessToken();
    }

    @Nullable
    public static final ShieldSprite getSpriteFrom(@NotNull RouteShieldToDownload.MapboxDesign mapboxDesign, @NotNull ShieldSprites shieldSprites) {
        Object next;
        Intrinsics.j(mapboxDesign, "<this>");
        Intrinsics.j(shieldSprites, "shieldSprites");
        int refLen = MapboxShieldExKt.getRefLen(mapboxDesign.getMapboxShield());
        List<ShieldSprite> listSprites = shieldSprites.sprites();
        Intrinsics.i(listSprites, "shieldSprites.sprites()");
        Iterator<T> it = listSprites.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.e(((ShieldSprite) next).spriteName(), mapboxDesign.getMapboxShield().name() + '-' + refLen)) {
                return (ShieldSprite) next;
            }
        }
        next = null;
        return (ShieldSprite) next;
    }
}
