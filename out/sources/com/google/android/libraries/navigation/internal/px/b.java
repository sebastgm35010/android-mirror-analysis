package com.google.android.libraries.navigation.internal.px;

import com.google.android.libraries.navigation.internal.aak.d;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f32954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f32955b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f32956c;

    public b(Executor executor, d dVar) {
        this.f32954a = executor;
        this.f32956c = dVar;
    }
}
