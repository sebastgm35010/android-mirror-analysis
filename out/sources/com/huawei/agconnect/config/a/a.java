package com.huawei.agconnect.config.a;

import android.content.Context;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.LazyInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AGConnectServicesConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LazyInputStream f42940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile b f42941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f42942e = new Object();

    public a(Context context, String str) {
        this.f42938a = context;
        this.f42939b = str;
    }

    private static LazyInputStream a(Context context, final InputStream inputStream) {
        return new LazyInputStream(context) { // from class: com.huawei.agconnect.config.a.a.1
            @Override // com.huawei.agconnect.config.LazyInputStream
            public InputStream get(Context context2) {
                return inputStream;
            }
        };
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public int getInt(String str) {
        return getInt(str, 0);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public String getString(String str) {
        return getString(str, null);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(LazyInputStream lazyInputStream) {
        this.f42940c = lazyInputStream;
    }

    private static String a(String str) {
        int i7 = 0;
        if (str.length() > 0) {
            while (str.charAt(i7) == '/') {
                i7++;
            }
        }
        return '/' + str.substring(i7);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public boolean getBoolean(String str, boolean z6) {
        return Boolean.parseBoolean(getString(str, String.valueOf(z6)));
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public int getInt(String str, int i7) {
        try {
            return Integer.parseInt(getString(str, String.valueOf(i7)));
        } catch (NumberFormatException unused) {
            return i7;
        }
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public String getString(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("path must not be null.");
        }
        if (this.f42941d == null) {
            synchronized (this.f42942e) {
                try {
                    if (this.f42941d == null) {
                        LazyInputStream lazyInputStream = this.f42940c;
                        if (lazyInputStream != null) {
                            this.f42941d = new d(lazyInputStream.loadInputStream());
                            this.f42940c.close();
                            this.f42940c = null;
                        } else {
                            this.f42941d = new g(this.f42938a, this.f42939b);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f42941d.a(a(str), str2);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(InputStream inputStream) {
        overlayWith(a(this.f42938a, inputStream));
    }
}
