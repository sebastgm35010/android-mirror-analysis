package com.google.android.libraries.navigation.internal.lb;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.libraries.navigation.internal.kw.au;
import com.google.android.libraries.navigation.internal.kw.r;
import com.google.android.libraries.navigation.internal.kz.ab;
import com.google.android.libraries.navigation.internal.kz.bl;
import com.google.android.libraries.navigation.internal.kz.p;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends ab {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final bl f28256t;

    public f(Context context, Looper looper, p pVar, bl blVar, r rVar, au auVar) {
        super(context, looper, SubsamplingScaleImageView.ORIENTATION_270, pVar, rVar, auVar);
        this.f28256t = blVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final com.google.android.libraries.navigation.internal.ku.d[] J() {
        return com.google.android.libraries.navigation.internal.kt.a.f27840b;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ab, com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final int a() {
        return 203400000;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    @Nullable
    protected final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    @NonNull
    protected final String c() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    @NonNull
    protected final String d() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final Bundle t() {
        return new Bundle();
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final boolean y() {
        return true;
    }
}
