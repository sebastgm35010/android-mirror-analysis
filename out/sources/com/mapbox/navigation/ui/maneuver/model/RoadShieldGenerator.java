package com.mapbox.navigation.ui.maneuver.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import com.mapbox.navigation.ui.utils.internal.SvgUtil;
import com.mapbox.navigation.ui.utils.internal.extensions.BitmapEx;
import java.io.ByteArrayInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldGenerator;", "", "()V", "styleAndGetRoadShield", "Landroid/text/SpannableStringBuilder;", "shieldText", "", "desiredHeight", "", "resources", "Landroid/content/res/Resources;", "routeShield", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadShieldGenerator {

    @NotNull
    public static final RoadShieldGenerator INSTANCE = new RoadShieldGenerator();

    private RoadShieldGenerator() {
    }

    public static /* synthetic */ SpannableStringBuilder styleAndGetRoadShield$default(RoadShieldGenerator roadShieldGenerator, String str, int i7, Resources resources, RouteShield routeShield, int i8, Object obj) {
        if ((i8 & 8) != 0) {
            routeShield = null;
        }
        return roadShieldGenerator.styleAndGetRoadShield(str, i7, resources, routeShield);
    }

    @NotNull
    public final SpannableStringBuilder styleAndGetRoadShield(@NotNull String shieldText, int desiredHeight, @NotNull Resources resources, @Nullable RouteShield routeShield) {
        Intrinsics.j(shieldText, "shieldText");
        Intrinsics.j(resources, "resources");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(shieldText);
        byte[] byteArray = routeShield == null ? null : routeShield.getByteArray();
        if (byteArray != null) {
            if (!(byteArray.length == 0)) {
                Bitmap bitmapRenderAsBitmapWithHeight$default = SvgUtil.renderAsBitmapWithHeight$default(SvgUtil.INSTANCE, new ByteArrayInputStream(byteArray), desiredHeight, null, 4, null);
                if (bitmapRenderAsBitmapWithHeight$default != null) {
                    spannableStringBuilder.setSpan(new ImageSpan(BitmapEx.drawableWithHeight(bitmapRenderAsBitmapWithHeight$default, desiredHeight, resources)), 0, shieldText.length(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }
}
