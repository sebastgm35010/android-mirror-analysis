package com.mapbox.search.record;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.search.utils.serialization.HistoryRecordDAO;
import com.mapbox.search.utils.serialization.RecordsSerializer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00102\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0002\u0010\u0011B\u0005¢\u0006\u0002\u0010\u0005J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/record/HistoryRecordsSerializer;", "Lcom/mapbox/search/utils/serialization/RecordsSerializer;", "Lcom/mapbox/search/record/HistoryRecord;", "Lcom/mapbox/search/utils/serialization/HistoryRecordDAO;", "Lcom/mapbox/search/record/HistoryRecordsSerializer$HistoryData;", "()V", "actualDataVersion", "", "getActualDataVersion", "()I", "createRecord", "records", "", "restoreRecord", "json", "", "Companion", "HistoryData", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryRecordsSerializer extends RecordsSerializer<HistoryRecord, HistoryRecordDAO, HistoryData> {

    @Deprecated
    public static final int CURRENT_VERSION_DATA = 0;

    @NotNull
    private static final Companion Companion = new Companion(null);
    private final int actualDataVersion;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/search/record/HistoryRecordsSerializer$Companion;", "", "()V", "CURRENT_VERSION_DATA", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/record/HistoryRecordsSerializer$HistoryData;", "Lcom/mapbox/search/utils/serialization/RecordsSerializer$RecordsData;", "Lcom/mapbox/search/utils/serialization/HistoryRecordDAO;", WiseOpenHianalyticsData.UNION_VERSION, "", "records", "", "(ILjava/util/List;)V", "getRecords", "()Ljava/util/List;", "getVersion", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class HistoryData implements RecordsSerializer.RecordsData<HistoryRecordDAO> {

        @SerializedName("records")
        @NotNull
        private final List<HistoryRecordDAO> records;

        @SerializedName(WiseOpenHianalyticsData.UNION_VERSION)
        private final int version;

        public HistoryData(int i7, @NotNull List<HistoryRecordDAO> records) {
            Intrinsics.j(records, "records");
            this.version = i7;
            this.records = records;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HistoryData copy$default(HistoryData historyData, int i7, List list, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = historyData.getVersion();
            }
            if ((i8 & 2) != 0) {
                list = historyData.getRecords();
            }
            return historyData.copy(i7, list);
        }

        public final int component1() {
            return getVersion();
        }

        @NotNull
        public final List<HistoryRecordDAO> component2() {
            return getRecords();
        }

        @NotNull
        public final HistoryData copy(int version, @NotNull List<HistoryRecordDAO> records) {
            Intrinsics.j(records, "records");
            return new HistoryData(version, records);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoryData)) {
                return false;
            }
            HistoryData historyData = (HistoryData) other;
            return getVersion() == historyData.getVersion() && Intrinsics.e(getRecords(), historyData.getRecords());
        }

        @Override // com.mapbox.search.utils.serialization.RecordsSerializer.RecordsData
        @NotNull
        public List<HistoryRecordDAO> getRecords() {
            return this.records;
        }

        @Override // com.mapbox.search.utils.serialization.RecordsSerializer.RecordsData
        public int getVersion() {
            return this.version;
        }

        public int hashCode() {
            return (Integer.hashCode(getVersion()) * 31) + getRecords().hashCode();
        }

        @NotNull
        public String toString() {
            return "HistoryData(version=" + getVersion() + ", records=" + getRecords() + ')';
        }
    }

    @Override // com.mapbox.search.utils.serialization.RecordsSerializer
    protected int getActualDataVersion() {
        return this.actualDataVersion;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.search.utils.serialization.RecordsSerializer
    @NotNull
    /* JADX INFO: renamed from: createRecord */
    public HistoryData createRecord2(@NotNull List<? extends HistoryRecord> records) {
        Intrinsics.j(records, "records");
        List<? extends HistoryRecord> list = records;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(HistoryRecordDAO.INSTANCE.create((HistoryRecord) it.next()));
        }
        return new HistoryData(0, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.search.utils.serialization.RecordsSerializer
    @NotNull
    public HistoryData restoreRecord(@NotNull String json) {
        Intrinsics.j(json, "json");
        if (json.length() == 0) {
            return new HistoryData(0, kotlin.collections.f.k());
        }
        Object objFromJson = getGson().fromJson(json, (Class<Object>) HistoryData.class);
        Intrinsics.i(objFromJson, "gson.fromJson(json, HistoryData::class.java)");
        return (HistoryData) objFromJson;
    }
}
