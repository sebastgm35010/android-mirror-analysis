package com.carbit.http.data;

import androidx.lifecycle.MutableLiveData;
import com.carbit.http.data.interceptor.CarbitInterceptor;
import net.easyconn.carman.utils.L;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class ApiCallback<T> implements Callback<ApiResponse<T>> {
    private static final String TAG = "ApiCallback";
    MutableLiveData<ApiResponse> mErrorData;
    MutableLiveData<T> mLiveData;

    public ApiCallback(MutableLiveData<T> mutableLiveData) {
        this.mLiveData = mutableLiveData;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<ApiResponse<T>> call, Throwable th) {
        MutableLiveData<ApiResponse> mutableLiveData = this.mErrorData;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(new ApiResponse(-1, th.getMessage()));
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call<ApiResponse<T>> call, Response<ApiResponse<T>> response) {
        ApiResponse<T> apiResponseBody = response.body();
        if (apiResponseBody == null) {
            okhttp3.Response responseRaw = response.raw();
            if (this.mErrorData != null) {
                String strMessage = responseRaw.message();
                L.e(TAG, strMessage);
                this.mErrorData.postValue(new ApiResponse(responseRaw.code(), strMessage));
                return;
            }
            return;
        }
        if (apiResponseBody.isSuccess()) {
            this.mLiveData.postValue(apiResponseBody.context);
            return;
        }
        if (apiResponseBody.isUserTokenInvalid()) {
            CarbitInterceptor.userToken = "";
        }
        if (apiResponseBody.isDeviceTokenInvalid()) {
            CarbitInterceptor.token = "";
        }
        if (this.mErrorData != null) {
            L.e(TAG, apiResponseBody.message);
            this.mErrorData.postValue(apiResponseBody);
        }
    }

    public ApiCallback(MutableLiveData<T> mutableLiveData, MutableLiveData<ApiResponse> mutableLiveData2) {
        this(mutableLiveData);
        this.mErrorData = mutableLiveData2;
    }
}
