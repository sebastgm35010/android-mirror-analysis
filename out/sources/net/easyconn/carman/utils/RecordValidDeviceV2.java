package net.easyconn.carman.utils;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.response.RecordValidDeviceResponse;

/* JADX INFO: loaded from: classes8.dex */
public class RecordValidDeviceV2 extends HttpApiBase<Object, RecordValidDeviceResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "twin-space-v2";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<RecordValidDeviceResponse> getClazz() {
        return RecordValidDeviceResponse.class;
    }
}
