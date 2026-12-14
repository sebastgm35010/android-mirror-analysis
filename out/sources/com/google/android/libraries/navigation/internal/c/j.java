package com.google.android.libraries.navigation.internal.c;

import androidx.annotation.Nullable;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final InputStream f21474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f21475d;

    public j(int i7, List list, int i8, InputStream inputStream) {
        this.f21472a = i7;
        this.f21475d = list;
        this.f21473b = i8;
        this.f21474c = inputStream;
    }

    public final List a() {
        return Collections.unmodifiableList(this.f21475d);
    }
}
