package com.mapbox.core;

import com.google.gson.GsonBuilder;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MapboxService<T, S> {
    public static final int MAX_URL_SIZE = 8192;
    private Call<T> call;
    private okhttp3.Call.Factory callFactory;
    private boolean enableDebug;
    protected OkHttpClient okHttpClient;
    private Retrofit retrofit;
    private S service;
    private final Class<S> serviceType;

    public MapboxService(Class<S> cls) {
        this.serviceType = cls;
    }

    protected abstract String baseUrl();

    public void cancelCall() {
        getCall().cancel();
    }

    public Call<T> cloneCall() {
        return getCall().clone();
    }

    public void enableDebug(boolean z6) {
        this.enableDebug = z6;
    }

    public void enqueueCall(Callback<T> callback) {
        getCall().enqueue(callback);
    }

    public Response<T> executeCall() throws IOException {
        return getCall().execute();
    }

    protected Call<T> getCall() {
        if (this.call == null) {
            this.call = initializeCall();
        }
        return this.call;
    }

    public okhttp3.Call.Factory getCallFactory() {
        return this.callFactory;
    }

    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder();
    }

    protected synchronized OkHttpClient getOkHttpClient() {
        try {
            if (this.okHttpClient == null) {
                if (isEnableDebug()) {
                    HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
                    httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    builder.addInterceptor(httpLoggingInterceptor);
                    this.okHttpClient = builder.build();
                } else {
                    this.okHttpClient = new OkHttpClient();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.okHttpClient;
    }

    public Retrofit getRetrofit() {
        return this.retrofit;
    }

    protected S getService() {
        S s6 = this.service;
        if (s6 != null) {
            return s6;
        }
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl(baseUrl()).addConverterFactory(GsonConverterFactory.create(getGsonBuilder().create()));
        if (getCallFactory() != null) {
            builderAddConverterFactory.callFactory(getCallFactory());
        } else {
            builderAddConverterFactory.client(getOkHttpClient());
        }
        Retrofit retrofitBuild = builderAddConverterFactory.build();
        this.retrofit = retrofitBuild;
        S s7 = (S) retrofitBuild.create(this.serviceType);
        this.service = s7;
        return s7;
    }

    protected abstract Call<T> initializeCall();

    public boolean isEnableDebug() {
        return this.enableDebug;
    }

    public void setCallFactory(okhttp3.Call.Factory factory) {
        this.callFactory = factory;
    }
}
