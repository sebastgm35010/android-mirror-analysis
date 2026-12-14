package com.mapbox.search.offline;

import com.mapbox.search.internal.bindgen.OfflineIndexChangeEventType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0004*\u00060\u0005j\u0002`\u0006H\u0000¨\u0006\u0007"}, d2 = {"mapToPlatformType", "Lcom/mapbox/search/offline/OfflineIndexChangeEvent;", "Lcom/mapbox/search/internal/bindgen/OfflineIndexChangeEvent;", "Lcom/mapbox/search/base/core/CoreOfflineIndexChangeEvent;", "Lcom/mapbox/search/offline/OfflineIndexChangeEvent$EventType;", "Lcom/mapbox/search/internal/bindgen/OfflineIndexChangeEventType;", "Lcom/mapbox/search/base/core/CoreOfflineIndexChangeEventType;", "offline-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineIndexChangeEventKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfflineIndexChangeEventType.values().length];
            iArr[OfflineIndexChangeEventType.ADDED.ordinal()] = 1;
            iArr[OfflineIndexChangeEventType.REMOVED.ordinal()] = 2;
            iArr[OfflineIndexChangeEventType.UPDATED.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ OfflineIndexChangeEvent.EventType mapToPlatformType(OfflineIndexChangeEventType offlineIndexChangeEventType) {
        Intrinsics.j(offlineIndexChangeEventType, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[offlineIndexChangeEventType.ordinal()];
        if (i7 == 1) {
            return OfflineIndexChangeEvent.EventType.ADD;
        }
        if (i7 == 2) {
            return OfflineIndexChangeEvent.EventType.REMOVE;
        }
        if (i7 == 3) {
            return OfflineIndexChangeEvent.EventType.UPDATE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final /* synthetic */ OfflineIndexChangeEvent mapToPlatformType(com.mapbox.search.internal.bindgen.OfflineIndexChangeEvent offlineIndexChangeEvent) {
        Intrinsics.j(offlineIndexChangeEvent, "<this>");
        OfflineIndexChangeEventType type = offlineIndexChangeEvent.getType();
        Intrinsics.i(type, "type");
        OfflineIndexChangeEvent.EventType eventTypeMapToPlatformType = mapToPlatformType(type);
        String region = offlineIndexChangeEvent.getRegion();
        Intrinsics.i(region, "region");
        String dataset = offlineIndexChangeEvent.getDataset();
        Intrinsics.i(dataset, "dataset");
        String version = offlineIndexChangeEvent.getVersion();
        Intrinsics.i(version, "version");
        return new OfflineIndexChangeEvent(eventTypeMapToPlatformType, region, dataset, version);
    }
}
