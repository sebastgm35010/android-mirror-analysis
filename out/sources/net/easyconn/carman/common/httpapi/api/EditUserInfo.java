package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.NonNull;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.request.EditUserInfoRequest;
import net.easyconn.carman.common.httpapi.response.EditUserInfoResponse;

/* JADX INFO: loaded from: classes7.dex */
public class EditUserInfo extends HttpApiBase<EditUserInfoRequest, EditUserInfoResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return HttpConstants.EDIT_USER_INFO;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected Class<EditUserInfoResponse> getClazz() {
        return EditUserInfoResponse.class;
    }
}
