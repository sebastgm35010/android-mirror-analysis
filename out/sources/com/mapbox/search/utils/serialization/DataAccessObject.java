package com.mapbox.search.utils.serialization;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import net.easyconn.carman.common.httpapi.SDKConfigParams;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\r\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/mapbox/search/utils/serialization/DataAccessObject;", ExifInterface.GPS_DIRECTION_TRUE, "", SDKConfigParams.KEY_IS_VALID, "", "()Z", "createData", "()Ljava/lang/Object;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface DataAccessObject<T> {
    T createData();

    boolean isValid();
}
