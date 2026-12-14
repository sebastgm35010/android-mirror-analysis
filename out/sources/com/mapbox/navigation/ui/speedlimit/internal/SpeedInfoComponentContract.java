package com.mapbox.navigation.ui.speedlimit.internal;

import com.mapbox.navigation.ui.speedlimit.model.SpeedInfoValue;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/internal/SpeedInfoComponentContract;", "", "onSpeedInfoClicked", "", "speedInfo", "Lcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoValue;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SpeedInfoComponentContract {
    void onSpeedInfoClicked(@Nullable SpeedInfoValue speedInfo);
}
