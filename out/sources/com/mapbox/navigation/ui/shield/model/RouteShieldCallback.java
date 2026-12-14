package com.mapbox.navigation.ui.shield.model;

import androidx.annotation.UiThread;
import com.mapbox.bindgen.Expected;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005H'¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShieldCallback;", "", "onRoadShields", "", "shields", "", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RouteShieldCallback {
    @UiThread
    void onRoadShields(@NotNull List<? extends Expected<RouteShieldError, RouteShieldResult>> shields);
}
