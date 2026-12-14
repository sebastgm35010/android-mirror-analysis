package com.google.android.libraries.navigation.internal.li;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static d f28323b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28324a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28325c = true;

    public d(@NonNull Context context) {
        this.f28324a = context;
    }

    public static synchronized d a(@NonNull Context context) {
        try {
            Context contextA = a.a(context);
            d dVar = f28323b;
            if (dVar == null || dVar.f28324a != contextA) {
                f28323b = new d(contextA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f28323b;
    }
}
