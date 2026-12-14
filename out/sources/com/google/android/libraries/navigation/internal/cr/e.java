package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.ev;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class e extends bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ev f21807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ev f21808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ya.an f21809c = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    @Override // com.google.android.libraries.navigation.internal.cr.bf
    public final bg a() {
        return new f(this.f21809c, this.f21807a, this.f21808b);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bf
    public final void b(com.google.android.libraries.navigation.internal.ya.an anVar) {
        Objects.requireNonNull(anVar);
        this.f21809c = anVar;
    }
}
