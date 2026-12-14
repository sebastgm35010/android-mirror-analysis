package com.carbit.http.data.interceptor;

import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class MapboxInterceptor implements Interceptor {
    public static final String TAG = "MapboxInterceptor";

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        if (request.url().host().equals("api.mapbox.com")) {
            builderNewBuilder.addHeader(HttpHeaders.REFERER, "https://docs.mapbox.com/");
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
