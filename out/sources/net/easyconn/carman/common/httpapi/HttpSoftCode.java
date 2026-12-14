package net.easyconn.carman.common.httpapi;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.model.SoftCodeModel;

/* JADX INFO: loaded from: classes7.dex */
public class HttpSoftCode extends HttpApiBase<Object, SoftCodeModel> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "soft-decode-device";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<SoftCodeModel> getClazz() {
        return SoftCodeModel.class;
    }
}
