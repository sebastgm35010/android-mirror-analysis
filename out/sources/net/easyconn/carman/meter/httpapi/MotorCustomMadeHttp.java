package net.easyconn.carman.meter.httpapi;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.meter.httpapi.request.MotorCustomMadeRequest;
import net.easyconn.carman.meter.httpapi.response.MotorCustomMadeResponse;

/* JADX INFO: loaded from: classes7.dex */
public class MotorCustomMadeHttp extends HttpCommonApi<MotorCustomMadeRequest, MotorCustomMadeResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "motor-custom-made";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<MotorCustomMadeResponse> getClazz() {
        return MotorCustomMadeResponse.class;
    }
}
