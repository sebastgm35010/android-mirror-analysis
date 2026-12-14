package com.mapbox.navigation.core.routerefresh;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshProgressObserver;", "", "onCancel", "", "onClearedExpired", "onFailure", CrashHianalyticsData.MESSAGE, "", "onStarted", "onSuccess", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RouteRefreshProgressObserver {
    void onCancel();

    void onClearedExpired();

    void onFailure(@Nullable String message);

    void onStarted();

    void onSuccess();
}
