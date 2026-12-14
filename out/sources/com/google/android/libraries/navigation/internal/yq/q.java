package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
final class q extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f40613a;

    public q(File file) {
        ar.q(file);
        this.f40613a = file;
    }

    @Override // com.google.android.libraries.navigation.internal.yq.i
    public final /* bridge */ /* synthetic */ InputStream a() throws IOException {
        throw null;
    }

    public final FileInputStream b() throws IOException {
        return new FileInputStream(this.f40613a);
    }

    public final String toString() {
        return "Files.asByteSource(" + String.valueOf(this.f40613a) + ")";
    }
}
