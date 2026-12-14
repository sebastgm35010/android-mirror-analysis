package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f22188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public er f22190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f22191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f22192e;

    @Override // com.google.android.libraries.navigation.internal.cv.x
    public final void a(boolean z6) {
        this.f22189b = z6;
        this.f22192e = (byte) 1;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.x
    public final void b(er erVar) {
        Objects.requireNonNull(erVar);
        this.f22190c = erVar;
    }
}
