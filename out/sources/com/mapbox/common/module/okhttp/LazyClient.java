package com.mapbox.common.module.okhttp;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;

/* JADX INFO: loaded from: classes5.dex */
class LazyClient {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long DEFAULT_CONNECT_TIMEOUT_SEC = 30;
    private static final long DEFAULT_READ_TIMEOUT_SEC = 60;
    private volatile OkHttpClient client;
    private final boolean disableHttp2;
    private byte maxRequestsPerHost = 0;
    private final SocketFactory socketFactory;

    LazyClient(@Nullable SocketFactory socketFactory, boolean z6) {
        this.socketFactory = socketFactory;
        this.disableHttp2 = z6;
    }

    private static OkHttpClient buildOkHttpClient(@Nullable SocketFactory socketFactory, boolean z6) {
        OkHttpClient.Builder builderEventListenerFactory = new OkHttpClient.Builder().eventListenerFactory(NetworkUsageListener.FACTORY);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builderEventListenerFactory.connectTimeout(DEFAULT_CONNECT_TIMEOUT_SEC, timeUnit).readTimeout(DEFAULT_READ_TIMEOUT_SEC, timeUnit);
        if (socketFactory != null) {
            timeout.socketFactory(socketFactory);
        }
        if (z6) {
            timeout.protocols(Arrays.asList(Protocol.HTTP_1_1));
        }
        return timeout.build();
    }

    OkHttpClient get() {
        if (this.client == null) {
            synchronized (this) {
                try {
                    if (this.client == null) {
                        this.client = buildOkHttpClient(this.socketFactory, this.disableHttp2);
                        if (this.maxRequestsPerHost != 0) {
                            this.client.dispatcher().setMaxRequestsPerHost(this.maxRequestsPerHost);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.client;
    }

    synchronized void setMaxRequestsPerHost(byte b7) {
        this.maxRequestsPerHost = b7;
        if (b7 != 0) {
            synchronized (this) {
                try {
                    OkHttpClient okHttpClient = this.client;
                    if (okHttpClient != null) {
                        okHttpClient.dispatcher().setMaxRequestsPerHost(b7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
