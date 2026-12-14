package com.carbit.http.data;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.carbit.http.data.interceptor.CarbitInterceptor;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002:\u0001\u001aBx\u0012:\b\u0002\u0010\u0004\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e\u0012#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0002\u0010\u0012J$\u0010\u0004\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J0\u0010\u0017\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00142\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0019H\u0016R@\u0010\u0004\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\f0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/carbit/http/data/ApiResponseCallback;", ExifInterface.GPS_DIRECTION_TRUE, "Lretrofit2/Callback;", "Lcom/carbit/http/data/ApiResponse;", "onFailure", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "code", "", NotificationCompat.CATEGORY_MESSAGE, "", "onTokenInvalid", "Lkotlin/Function0;", "onSuccess", "Lkotlin/Function1;", "context", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Call;", bc.aO, "", "onResponse", "response", "Lretrofit2/Response;", "Companion", "module_http_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ApiResponseCallback<T> implements Callback<ApiResponse<T>> {

    @NotNull
    private static final String TAG = "ApiCallback";

    @Nullable
    private final Function2<Integer, String, Unit> onFailure;

    @NotNull
    private final Function1<T, Unit> onSuccess;

    @Nullable
    private final Function0<Unit> onTokenInvalid;

    /* JADX WARN: Multi-variable type inference failed */
    public ApiResponseCallback(@Nullable Function2<? super Integer, ? super String, Unit> function2, @Nullable Function0<Unit> function0, @NotNull Function1<? super T, Unit> onSuccess) {
        Intrinsics.j(onSuccess, "onSuccess");
        this.onFailure = function2;
        this.onTokenInvalid = function0;
        this.onSuccess = onSuccess;
    }

    @Override // retrofit2.Callback
    public void onFailure(@NotNull Call<ApiResponse<T>> call, @NotNull Throwable t6) {
        Intrinsics.j(call, "call");
        Intrinsics.j(t6, "t");
        String message = t6.getMessage();
        if (message == null) {
            return;
        }
        L.e(TAG, message);
        Function1<Throwable, Unit> showTips = ResponseTips.INSTANCE.getShowTips();
        if (showTips == null) {
            return;
        }
        showTips.invoke(t6);
    }

    @Override // retrofit2.Callback
    public void onResponse(@NotNull Call<ApiResponse<T>> call, @NotNull Response<ApiResponse<T>> response) {
        Intrinsics.j(call, "call");
        Intrinsics.j(response, "response");
        ApiResponse<T> apiResponseBody = response.body();
        if (apiResponseBody == null) {
            okhttp3.Response responseRaw = response.raw();
            String strMessage = responseRaw.message();
            L.e(TAG, strMessage);
            Function2<Integer, String, Unit> function2 = this.onFailure;
            if (function2 == null) {
                return;
            }
            function2.invoke(Integer.valueOf(responseRaw.code()), strMessage);
            return;
        }
        if (apiResponseBody.isSuccess()) {
            this.onSuccess.invoke(apiResponseBody.context);
            return;
        }
        if (apiResponseBody.isUserTokenInvalid()) {
            CarbitInterceptor.userToken = "";
            Function0<Unit> function0 = this.onTokenInvalid;
            if (function0 == null) {
                return;
            }
            function0.invoke();
            return;
        }
        if (apiResponseBody.isDeviceTokenInvalid()) {
            CarbitInterceptor.token = "";
            Function0<Unit> function1 = this.onTokenInvalid;
            if (function1 == null) {
                return;
            }
            function1.invoke();
            return;
        }
        String msg = apiResponseBody.message;
        L.e(TAG, msg);
        Function2<Integer, String, Unit> function3 = this.onFailure;
        if (function3 == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(apiResponseBody.code);
        Intrinsics.i(msg, "msg");
        function3.invoke(numValueOf, msg);
    }

    public /* synthetic */ ApiResponseCallback(Function2 function2, Function0 function0, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : function2, (i7 & 2) != 0 ? null : function0, function1);
    }
}
