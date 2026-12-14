package net.easyconn.carman.common.httpapi;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpCmsApiBase<R, T> extends HttpCommonApi<R, T> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public boolean isOTACorrelation() {
        return true;
    }
}
