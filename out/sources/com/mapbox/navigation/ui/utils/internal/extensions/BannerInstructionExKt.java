package com.mapbox.navigation.ui.utils.internal.extensions;

import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.BannerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u0004\u0018\u00010\u0003\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0003¨\u0006\u0006"}, d2 = {"getBannerComponents", "", "Lcom/mapbox/api/directions/v5/models/BannerComponents;", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "getBannerView", "Lcom/mapbox/api/directions/v5/models/BannerView;", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BannerInstructionExKt {
    @Nullable
    public static final List<BannerComponents> getBannerComponents(@Nullable BannerInstructions bannerInstructions) {
        List<BannerComponents> listComponents;
        BannerView bannerView = bannerInstructions == null ? null : getBannerView(bannerInstructions);
        if (bannerView == null || (listComponents = bannerView.components()) == null) {
            return null;
        }
        return listComponents;
    }

    @Nullable
    public static final BannerView getBannerView(@NotNull BannerInstructions bannerInstructions) {
        Intrinsics.j(bannerInstructions, "<this>");
        BannerView bannerViewView = bannerInstructions.view();
        if (bannerViewView != null) {
            return bannerViewView;
        }
        return null;
    }
}
