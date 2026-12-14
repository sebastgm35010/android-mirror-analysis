package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.request.ProjectConnectConfigRequest;
import net.easyconn.carman.common.httpapi.response.ProjectConnectConfigResponse;

/* JADX INFO: loaded from: classes7.dex */
public class ProjectConnectConfig extends HttpApiBase<ProjectConnectConfigRequest, ProjectConnectConfigResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "project-connect-config";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<ProjectConnectConfigResponse> getClazz() {
        return ProjectConnectConfigResponse.class;
    }
}
