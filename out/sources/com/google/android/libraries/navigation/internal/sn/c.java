package com.google.android.libraries.navigation.internal.sn;

import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.di.ad;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35850b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.o f35849a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35851c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35852d = false;

    public final void a(com.google.android.libraries.navigation.internal.di.o oVar) {
        ad adVar;
        this.f35850b = null;
        if (!oVar.C() || (adVar = oVar.o().f22600d) == null || TextUtils.isEmpty(adVar.f22594a)) {
            return;
        }
        this.f35850b = adVar.f22594a;
    }
}
