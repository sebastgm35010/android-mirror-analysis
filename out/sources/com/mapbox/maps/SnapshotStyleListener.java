package com.mapbox.maps;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/mapbox/maps/SnapshotStyleListener;", "", "onDidFailLoadingStyle", "", CrashHianalyticsData.MESSAGE, "", "onDidFinishLoadingStyle", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "onDidFullyLoadStyle", "onStyleImageMissing", "imageId", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SnapshotStyleListener {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void onDidFailLoadingStyle(@NotNull SnapshotStyleListener snapshotStyleListener, @NotNull String message) {
            Intrinsics.j(snapshotStyleListener, "this");
            Intrinsics.j(message, "message");
        }

        public static void onDidFullyLoadStyle(@NotNull SnapshotStyleListener snapshotStyleListener, @NotNull Style style) {
            Intrinsics.j(snapshotStyleListener, "this");
            Intrinsics.j(style, "style");
        }

        public static void onStyleImageMissing(@NotNull SnapshotStyleListener snapshotStyleListener, @NotNull String imageId) {
            Intrinsics.j(snapshotStyleListener, "this");
            Intrinsics.j(imageId, "imageId");
        }
    }

    void onDidFailLoadingStyle(@NotNull String message);

    void onDidFinishLoadingStyle(@NotNull Style style);

    void onDidFullyLoadStyle(@NotNull Style style);

    void onStyleImageMissing(@NotNull String imageId);
}
