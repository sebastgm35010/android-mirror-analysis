package com.carbit.http.data;

import androidx.lifecycle.LiveData;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class LiveDataCallAdapter<T> implements CallAdapter<T, LiveData<T>> {
    private boolean isApiResponse;
    private Type mResponseType;

    private static class NetLiveData<T> extends LiveData<T> {
        private final Call<T> call;
        private boolean isApiResponse;
        private AtomicBoolean stared = new AtomicBoolean(false);

        NetLiveData(Call<T> call, boolean z6) {
            this.call = call;
            this.isApiResponse = z6;
        }

        @Override // androidx.lifecycle.LiveData
        protected void onActive() {
            super.onActive();
            if (this.stared.compareAndSet(false, true)) {
                this.call.enqueue(new Callback<T>() { // from class: com.carbit.http.data.LiveDataCallAdapter.NetLiveData.1
                    @Override // retrofit2.Callback
                    public void onFailure(@NotNull Call<T> call, @NotNull Throwable th) {
                        if (NetLiveData.this.isApiResponse) {
                            NetLiveData.this.postValue(new ApiResponse(1, th.getMessage()));
                        } else {
                            NetLiveData.this.postValue(null);
                        }
                    }

                    @Override // retrofit2.Callback
                    public void onResponse(@NotNull Call<T> call, @NotNull Response<T> response) {
                        NetLiveData.this.postValue(response.body());
                    }
                });
            }
        }
    }

    LiveDataCallAdapter(Type type, boolean z6) {
        this.mResponseType = type;
        this.isApiResponse = z6;
    }

    @Override // retrofit2.CallAdapter
    @NotNull
    public Type responseType() {
        return this.mResponseType;
    }

    @Override // retrofit2.CallAdapter
    @NotNull
    public LiveData<T> adapt(@NotNull Call<T> call) {
        return new NetLiveData(call, this.isApiResponse);
    }
}
