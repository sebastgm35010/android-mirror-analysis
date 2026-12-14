package net.easyconn.carman.common;

import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface g {
    void a(int i7, String str);

    void b(OrderListResponse orderListResponse, String str);

    void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str);

    void d(AcquireRightResponse acquireRightResponse, String str);

    default void e(Object obj, String str) {
    }

    void f(AcquireRightResponse acquireRightResponse, String str);

    void onError(int i7, String str);
}
