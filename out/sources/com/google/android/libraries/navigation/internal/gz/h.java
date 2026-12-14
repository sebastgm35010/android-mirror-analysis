package com.google.android.libraries.navigation.internal.gz;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ByteBuffer f25590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ByteArrayOutputStream f25591b;

    public h() {
        this.f25590a = null;
        this.f25591b = new ByteArrayOutputStream(32768);
    }

    public h(int i7) {
        this.f25590a = ByteBuffer.allocate(i7);
        this.f25591b = null;
    }
}
