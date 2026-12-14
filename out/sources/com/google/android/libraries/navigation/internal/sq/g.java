package com.google.android.libraries.navigation.internal.sq;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.hw.m;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f36054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vc.a f36055b;

    public g(Application application, com.google.android.libraries.navigation.internal.vc.a aVar) {
        this.f36054a = new m(application.getResources());
        this.f36055b = aVar;
    }

    public final i a(com.google.android.libraries.navigation.internal.sn.f fVar) {
        String str = fVar.f35854b;
        if (!TextUtils.isEmpty(str)) {
            return i.e(str, null);
        }
        com.google.android.libraries.navigation.internal.vc.a aVar = this.f36055b;
        String str2 = aVar.f37913c;
        Intent intent = aVar.f37912b;
        ComponentName component = intent != null ? intent.getComponent() : null;
        return str2 != null ? i.e(str2, component) : i.e(this.f36054a.e(com.google.android.libraries.navigation.internal.ef.h.Q).b(), component);
    }
}
