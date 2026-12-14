package com.google.android.libraries.navigation.internal.xd;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends d implements com.google.android.libraries.navigation.internal.xc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileOutputStream f39170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f39171b;

    public b(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.f39170a = fileOutputStream;
        this.f39171b = file;
    }

    @Override // com.google.android.libraries.navigation.internal.xc.a
    public final File a() {
        return this.f39171b;
    }

    public final void b() throws IOException {
        this.f39170a.getFD().sync();
    }
}
