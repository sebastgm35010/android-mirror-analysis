package com.google.android.libraries.navigation.internal.fe;

import android.content.Context;
import java.io.File;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24371a = "users".concat(String.valueOf(File.separator));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f24372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f24373c;

    public b(Context context) {
        this.f24372b = context;
        this.f24373c = context;
        Objects.requireNonNull(context);
    }
}
