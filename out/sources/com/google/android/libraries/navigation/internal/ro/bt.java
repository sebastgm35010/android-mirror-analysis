package com.google.android.libraries.navigation.internal.ro;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
final class bt extends com.google.android.libraries.navigation.internal.yq.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ZipFile f34364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ZipEntry f34365b;

    public bt(ZipFile zipFile, ZipEntry zipEntry) {
        this.f34364a = zipFile;
        this.f34365b = zipEntry;
    }

    @Override // com.google.android.libraries.navigation.internal.yq.i
    public final InputStream a() throws IOException {
        InputStream inputStream = this.f34364a.getInputStream(this.f34365b);
        if (inputStream != null) {
            return inputStream;
        }
        throw new IOException("Error creating input stream from bundle");
    }
}
