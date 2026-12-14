package com.mapbox.search.utils.serialization;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.utils.serialization.DataAccessObject;
import com.mapbox.search.utils.serialization.RecordsSerializer.RecordsData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u0003*\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00052\u00020\u0006:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0007J\u001b\u0010\u0010\u001a\u00028\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H$¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0015\u0010\u0019\u001a\u00028\u00022\u0006\u0010\u001a\u001a\u00020\u001bH$¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012R\u0012\u0010\b\u001a\u00020\tX¤\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/utils/serialization/RecordsSerializer;", "DATA", "DAO", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "RECORDS", "Lcom/mapbox/search/utils/serialization/RecordsSerializer$RecordsData;", "", "()V", "actualDataVersion", "", "getActualDataVersion", "()I", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "createRecord", "records", "", "(Ljava/util/List;)Lcom/mapbox/search/utils/serialization/RecordsSerializer$RecordsData;", "deserialize", "data", "", "skipIncorrectEntries", "", "restoreRecord", "json", "", "(Ljava/lang/String;)Lcom/mapbox/search/utils/serialization/RecordsSerializer$RecordsData;", "serialize", "RecordsData", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RecordsSerializer<DATA, DAO extends DataAccessObject<DATA>, RECORDS extends RecordsData<DAO>> {

    @NotNull
    private final Gson gson;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0003\u0010\u00012\u00020\u0002R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/utils/serialization/RecordsSerializer$RecordsData;", "DAO", "", "records", "", "getRecords", "()Ljava/util/List;", WiseOpenHianalyticsData.UNION_VERSION, "", "getVersion", "()I", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface RecordsData<DAO> {
        @NotNull
        List<DAO> getRecords();

        int getVersion();
    }

    public RecordsSerializer() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Point.class, new PointTypeAdapter().nullSafe());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.i(gsonCreate, "with(GsonBuilder()) {\n  …))\n        create()\n    }");
        this.gson = gsonCreate;
    }

    public static /* synthetic */ List deserialize$default(RecordsSerializer recordsSerializer, byte[] bArr, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deserialize");
        }
        if ((i7 & 2) != 0) {
            z6 = true;
        }
        return recordsSerializer.deserialize(bArr, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: createRecord */
    protected abstract RECORDS createRecord2(@NotNull List<? extends DATA> records);

    @NotNull
    public final List<DATA> deserialize(@NotNull byte[] data, final boolean skipIncorrectEntries) {
        Intrinsics.j(data, "data");
        RecordsData recordsDataRestoreRecord = restoreRecord(new String(data, Charsets.UTF_8));
        if (recordsDataRestoreRecord.getVersion() == getActualDataVersion()) {
            return SequencesKt___SequencesKt.H(SequencesKt___SequencesKt.z(SequencesKt___SequencesKt.o(CollectionsKt___CollectionsKt.W(recordsDataRestoreRecord.getRecords()), new Function1<DAO, Boolean>() { // from class: com.mapbox.search.utils.serialization.RecordsSerializer.deserialize.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull DAO it) {
                    Intrinsics.j(it, "it");
                    boolean z6 = !skipIncorrectEntries || it.isValid();
                    if (!z6) {
                        LogKt.logw$default(it + " is not valid. Skipping it", null, 2, null);
                    }
                    return Boolean.valueOf(z6);
                }
            }), new Function1<DAO, DATA>() { // from class: com.mapbox.search.utils.serialization.RecordsSerializer.deserialize.2
                @Override // kotlin.jvm.functions.Function1
                public final DATA invoke(@NotNull DAO it) {
                    Intrinsics.j(it, "it");
                    return (DATA) it.createData();
                }
            }));
        }
        throw new IllegalStateException(Intrinsics.s("Unsupported data version ", Integer.valueOf(recordsDataRestoreRecord.getVersion())));
    }

    protected abstract int getActualDataVersion();

    @NotNull
    protected Gson getGson() {
        return this.gson;
    }

    @NotNull
    protected abstract RECORDS restoreRecord(@NotNull String json);

    @NotNull
    public final byte[] serialize(@NotNull List<? extends DATA> records) {
        Intrinsics.j(records, "records");
        String json = getGson().toJson(createRecord2(records));
        Intrinsics.i(json, "gson.toJson(data)");
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.i(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
