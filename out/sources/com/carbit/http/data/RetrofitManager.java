package com.carbit.http.data;

import com.blankj.utilcode.util.Utils;
import com.carbit.http.data.interceptor.CacheInterceptor;
import com.carbit.http.data.interceptor.CarbitInterceptor;
import com.carbit.http.data.interceptor.GroupInterceptor;
import com.carbit.http.data.interceptor.MapboxInterceptor;
import com.carbit.http.data.interceptor.logging.Level;
import com.carbit.http.data.interceptor.logging.LoggingInterceptor;
import com.carbit.http.data.interceptor.logging.Printer;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
public class RetrofitManager {
    private static String sBaseUrl = "http://smapboxapi.carbit.cn/";
    private static int sCacheTimeout = 36000;
    private static int sConnectTimeout = 10;
    private static OkHttpClient.Builder sOkHttpBuilder;
    private static ConcurrentHashMap<String, Retrofit> sRetrofitMap = new ConcurrentHashMap<>();
    private static Gson sDataFormat = new GsonBuilder().setDateFormat(EasyDriveProp.DATEFORMATE).create();

    private static Retrofit createRetrofit(String str) {
        Cache cache = new Cache(new File(Utils.getApp().getCacheDir(), "carbit"), sCacheTimeout);
        SSLUtils.SSLParams sslSocketFactory = SSLUtils.getSslSocketFactory();
        LoggingInterceptor.Builder builderResponse = new LoggingInterceptor.Builder().loggable(L.isDebug()).setLevel(Level.BASIC).log(4).request("OKHTTP Request").response("OKHTTP Response");
        Printer.builder = builderResponse;
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().cache(cache).addInterceptor(new CarbitInterceptor()).addInterceptor(new MapboxInterceptor()).addInterceptor(new GroupInterceptor()).addInterceptor(new CacheInterceptor(Utils.getApp())).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(SSLUtils.UnSafeHostnameVerifier).addInterceptor(builderResponse.build());
        long j7 = sConnectTimeout;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        sOkHttpBuilder = builderAddInterceptor.connectTimeout(j7, timeUnit).writeTimeout(sConnectTimeout, timeUnit).connectionPool(new ConnectionPool(8, 15L, timeUnit));
        return new Retrofit.Builder().baseUrl(str).client(sOkHttpBuilder.build()).addConverterFactory(GsonConverterFactory.create(sDataFormat)).build();
    }

    public static Retrofit get() {
        Retrofit retrofit = sRetrofitMap.get(sBaseUrl);
        if (retrofit != null) {
            return retrofit;
        }
        throw new RuntimeException("BASE_URL为空");
    }

    public static String getsBaseUrl() {
        return sBaseUrl;
    }

    public static void init(String str) {
        sBaseUrl = str;
    }

    public static void setConnectTimeout(int i7) {
        sConnectTimeout = i7;
    }

    public static Retrofit get(String str) {
        Retrofit retrofit = sRetrofitMap.get(str);
        if (retrofit != null) {
            return retrofit;
        }
        Retrofit retrofitCreateRetrofit = createRetrofit(str);
        sRetrofitMap.put(str, retrofitCreateRetrofit);
        return retrofitCreateRetrofit;
    }
}
