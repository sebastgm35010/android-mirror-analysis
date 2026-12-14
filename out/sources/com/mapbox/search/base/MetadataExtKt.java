package com.mapbox.search.base;

import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.common.metadata.OpenPeriod;
import com.mapbox.search.common.metadata.WeekDay;
import com.mapbox.search.common.metadata.WeekTimestamp;
import com.mapbox.search.internal.bindgen.ImageInfo;
import com.mapbox.search.internal.bindgen.OpenHours;
import com.mapbox.search.internal.bindgen.OpenMode;
import com.mapbox.search.internal.bindgen.ParkingData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006*\u00020\u0007\u001a\u000e\u0010\u0004\u001a\u00060\bj\u0002`\t*\u00020\n\u001a\u000e\u0010\u0004\u001a\u00060\u000bj\u0002`\f*\u00020\r\u001a\u000e\u0010\u0004\u001a\u00060\u000ej\u0002`\u000f*\u00020\u0010\u001a\u000e\u0010\u0011\u001a\u00020\u0007*\u00060\u0005j\u0002`\u0006\u001a\u0010\u0010\u0011\u001a\u0004\u0018\u00010\n*\u00060\bj\u0002`\t\u001a\u000e\u0010\u0011\u001a\u00020\r*\u00060\u000bj\u0002`\f\u001a\u000e\u0010\u0011\u001a\u00020\u0010*\u00060\u000ej\u0002`\u000f¨\u0006\u0012"}, d2 = {"weekDayFromCore", "Lcom/mapbox/search/common/metadata/WeekDay;", "dayCode", "", "mapToCore", "Lcom/mapbox/search/internal/bindgen/ImageInfo;", "Lcom/mapbox/search/base/core/CoreImageInfo;", "Lcom/mapbox/search/common/metadata/ImageInfo;", "Lcom/mapbox/search/internal/bindgen/OpenHours;", "Lcom/mapbox/search/base/core/CoreOpenHours;", "Lcom/mapbox/search/common/metadata/OpenHours;", "Lcom/mapbox/search/internal/bindgen/OpenPeriod;", "Lcom/mapbox/search/base/core/CoreOpenPeriod;", "Lcom/mapbox/search/common/metadata/OpenPeriod;", "Lcom/mapbox/search/internal/bindgen/ParkingData;", "Lcom/mapbox/search/base/core/CoreParkingData;", "Lcom/mapbox/search/common/metadata/ParkingData;", "mapToPlatform", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MetadataExtKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OpenMode.values().length];
            iArr[OpenMode.ALWAYS_OPEN.ordinal()] = 1;
            iArr[OpenMode.TEMPORARILY_CLOSED.ordinal()] = 2;
            iArr[OpenMode.PERMANENTLY_CLOSED.ordinal()] = 3;
            iArr[OpenMode.SCHEDULED.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final OpenHours mapToCore(@NotNull com.mapbox.search.common.metadata.OpenHours openHours) {
        String simpleName;
        Intrinsics.j(openHours, "<this>");
        if (Intrinsics.e(openHours, com.mapbox.search.common.metadata.OpenHours.AlwaysOpen.INSTANCE)) {
            return new OpenHours(OpenMode.ALWAYS_OPEN, f.k());
        }
        if (Intrinsics.e(openHours, com.mapbox.search.common.metadata.OpenHours.TemporaryClosed.INSTANCE)) {
            return new OpenHours(OpenMode.TEMPORARILY_CLOSED, f.k());
        }
        if (Intrinsics.e(openHours, com.mapbox.search.common.metadata.OpenHours.PermanentlyClosed.INSTANCE)) {
            return new OpenHours(OpenMode.PERMANENTLY_CLOSED, f.k());
        }
        if (openHours instanceof com.mapbox.search.common.metadata.OpenHours.Scheduled) {
            OpenMode openMode = OpenMode.SCHEDULED;
            List<OpenPeriod> periods = ((com.mapbox.search.common.metadata.OpenHours.Scheduled) openHours).getPeriods();
            ArrayList arrayList = new ArrayList(g.v(periods, 10));
            Iterator<T> it = periods.iterator();
            while (it.hasNext()) {
                arrayList.add(mapToCore((OpenPeriod) it.next()));
            }
            return new OpenHours(openMode, arrayList);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown OpenHours subclass: ");
        Class<?> cls = openHours.getClass();
        if (cls.isAnonymousClass()) {
            simpleName = cls.getName();
            Intrinsics.i(simpleName, "{\n        name\n    }");
        } else {
            simpleName = cls.getSimpleName();
            Intrinsics.i(simpleName, "{\n        simpleName\n    }");
        }
        sb.append(simpleName);
        sb.append('.');
        throw new IllegalStateException(sb.toString().toString());
    }

    @Nullable
    public static final com.mapbox.search.common.metadata.OpenHours mapToPlatform(@NotNull OpenHours openHours) {
        Intrinsics.j(openHours, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[openHours.getMode().ordinal()];
        if (i7 == 1) {
            return com.mapbox.search.common.metadata.OpenHours.AlwaysOpen.INSTANCE;
        }
        if (i7 == 2) {
            return com.mapbox.search.common.metadata.OpenHours.TemporaryClosed.INSTANCE;
        }
        if (i7 == 3) {
            return com.mapbox.search.common.metadata.OpenHours.PermanentlyClosed.INSTANCE;
        }
        if (i7 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        List<com.mapbox.search.internal.bindgen.OpenPeriod> periods = openHours.getPeriods();
        Intrinsics.i(periods, "periods");
        List<com.mapbox.search.internal.bindgen.OpenPeriod> list = periods;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (com.mapbox.search.internal.bindgen.OpenPeriod it : list) {
            Intrinsics.i(it, "it");
            arrayList.add(mapToPlatform(it));
        }
        if (!arrayList.isEmpty()) {
            return new com.mapbox.search.common.metadata.OpenHours.Scheduled(arrayList);
        }
        new IllegalStateException("CoreOpenHours type is SCHEDULED, but periods is empty".toString(), null);
        LogKt.logw$default("CoreOpenHours type is SCHEDULED, but periods is empty".toString(), null, 2, null);
        return null;
    }

    @NotNull
    public static final WeekDay weekDayFromCore(byte b7) {
        WeekDay weekDay;
        WeekDay[] weekDayArrValues = WeekDay.values();
        int length = weekDayArrValues.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                weekDay = null;
                break;
            }
            weekDay = weekDayArrValues[i7];
            if (weekDay.getInternalRawCode() == b7) {
                break;
            }
            i7++;
        }
        if (weekDay != null) {
            return weekDay;
        }
        throw new IllegalArgumentException("Unknown day code (=" + ((int) b7) + ") from Core SDK.");
    }

    @NotNull
    public static final OpenPeriod mapToPlatform(@NotNull com.mapbox.search.internal.bindgen.OpenPeriod openPeriod) {
        Intrinsics.j(openPeriod, "<this>");
        return new OpenPeriod(new WeekTimestamp(weekDayFromCore(openPeriod.getOpenD()), openPeriod.getOpenH(), openPeriod.getOpenM()), new WeekTimestamp(weekDayFromCore(openPeriod.getClosedD()), openPeriod.getClosedH(), openPeriod.getClosedM()));
    }

    @NotNull
    public static final com.mapbox.search.internal.bindgen.OpenPeriod mapToCore(@NotNull OpenPeriod openPeriod) {
        Intrinsics.j(openPeriod, "<this>");
        return new com.mapbox.search.internal.bindgen.OpenPeriod(openPeriod.getOpen().getDay().getInternalRawCode(), (byte) openPeriod.getOpen().getHour(), (byte) openPeriod.getOpen().getMinute(), openPeriod.getClosed().getDay().getInternalRawCode(), (byte) openPeriod.getClosed().getHour(), (byte) openPeriod.getClosed().getMinute());
    }

    @NotNull
    public static final ParkingData mapToCore(@NotNull com.mapbox.search.common.metadata.ParkingData parkingData) {
        Intrinsics.j(parkingData, "<this>");
        return new ParkingData(parkingData.getTotalCapacity(), parkingData.getReservedForDisabilities());
    }

    @NotNull
    public static final ImageInfo mapToCore(@NotNull com.mapbox.search.common.metadata.ImageInfo imageInfo) {
        Intrinsics.j(imageInfo, "<this>");
        return new ImageInfo(imageInfo.getUrl(), imageInfo.getWidth(), imageInfo.getHeight());
    }

    @NotNull
    public static final com.mapbox.search.common.metadata.ParkingData mapToPlatform(@NotNull ParkingData parkingData) {
        Intrinsics.j(parkingData, "<this>");
        return new com.mapbox.search.common.metadata.ParkingData(parkingData.getCapacity(), parkingData.getForDisabilities());
    }

    @NotNull
    public static final com.mapbox.search.common.metadata.ImageInfo mapToPlatform(@NotNull ImageInfo imageInfo) {
        Intrinsics.j(imageInfo, "<this>");
        String url = imageInfo.getUrl();
        Intrinsics.i(url, "url");
        return new com.mapbox.search.common.metadata.ImageInfo(url, imageInfo.getWidth(), imageInfo.getHeight());
    }
}
