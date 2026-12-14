package com.mapbox.navigation.utils.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\bJ\u0015\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u001b\u0010\r\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u0012J\u0015\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/utils/internal/RequestMap;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", "requestIdGenerator", "Lcom/mapbox/navigation/utils/internal/RequestIdGenerator;", "requests", "", "", "generateNextRequestId", "get", "id", "(J)Ljava/lang/Object;", "put", EasyDriveProp.VALUE, "(Ljava/lang/Object;)J", "", "requestId", "(JLjava/lang/Object;)V", "remove", "removeAll", "", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RequestMap<T> {

    @NotNull
    private final RequestIdGenerator requestIdGenerator = new RequestIdGenerator();

    @NotNull
    private final Map<Long, T> requests = new LinkedHashMap();

    public final long generateNextRequestId() {
        return this.requestIdGenerator.generateRequestId();
    }

    @Nullable
    public final T get(long id) {
        return this.requests.get(Long.valueOf(id));
    }

    public final long put(T value) {
        long jGenerateRequestId = this.requestIdGenerator.generateRequestId();
        put(jGenerateRequestId, value);
        return jGenerateRequestId;
    }

    @Nullable
    public final T remove(long id) {
        return this.requests.remove(Long.valueOf(id));
    }

    @NotNull
    public final List<T> removeAll() {
        List<T> listS0 = CollectionsKt___CollectionsKt.S0(this.requests.values());
        this.requests.clear();
        return listS0;
    }

    public final void put(long requestId, T value) {
        if (this.requests.put(Long.valueOf(requestId), value) == null) {
            return;
        }
        throw new IllegalArgumentException("The request with ID '" + requestId + "' is already in progress.");
    }
}
