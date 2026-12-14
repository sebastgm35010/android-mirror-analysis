package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.request.UploadImageRequest;
import net.easyconn.carman.common.httpapi.response.UploadImageResponse;

/* JADX INFO: loaded from: classes7.dex */
public class UploadImageHttp extends HttpApiBase<UploadImageRequest, UploadImageResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "feedback-post";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<UploadImageResponse> getClazz() {
        return UploadImageResponse.class;
    }
}
