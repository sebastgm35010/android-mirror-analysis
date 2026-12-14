package com.google.android.libraries.navigation.internal.sd;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ic.h;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static com.google.android.libraries.navigation.internal.by.d f35326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f35327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.cb.b f35328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f35329d;

    public b(h hVar, Context context, Executor executor) {
        ar.r(hVar, PlaceTypes.STORAGE);
        this.f35329d = hVar;
        this.f35327b = context;
        this.f35328c = new com.google.android.libraries.navigation.internal.cb.b(context, executor);
    }
}
