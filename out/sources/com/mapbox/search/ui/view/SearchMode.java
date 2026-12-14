package com.mapbox.search.ui.view;

import com.mapbox.common.ReachabilityInterface;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/ui/view/SearchMode;", "", "(Ljava/lang/String;I)V", "isOnlineSearch", "", "reachabilityInterface", "Lcom/mapbox/common/ReachabilityInterface;", "isOnlineSearch$mapbox_search_android_ui_ndk27_release", "ONLINE", "OFFLINE", "AUTO", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum SearchMode {
    ONLINE,
    OFFLINE,
    AUTO;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SearchMode.values().length];
            iArr[SearchMode.ONLINE.ordinal()] = 1;
            iArr[SearchMode.OFFLINE.ordinal()] = 2;
            iArr[SearchMode.AUTO.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean isOnlineSearch$mapbox_search_android_ui_ndk27_release(@NotNull ReachabilityInterface reachabilityInterface) {
        Intrinsics.j(reachabilityInterface, "reachabilityInterface");
        int i7 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i7 == 1) {
            return true;
        }
        if (i7 == 2) {
            return false;
        }
        if (i7 == 3) {
            return reachabilityInterface.isReachable();
        }
        throw new NoWhenBranchMatchedException();
    }
}
