package com.huawei.agconnect.core.a;

import android.content.Context;
import com.huawei.agconnect.AGConnectInstance;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AGConnectInstance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f42958b;

    public a(Context context) {
        this.f42957a = context;
        this.f42958b = new c(new b(context).a());
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public Context getContext() {
        return this.f42957a;
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public <T> T getService(Class<? super T> cls) {
        return (T) this.f42958b.a(this, cls);
    }
}
