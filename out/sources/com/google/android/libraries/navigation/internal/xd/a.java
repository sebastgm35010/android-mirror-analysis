package com.google.android.libraries.navigation.internal.xd;

import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c implements com.google.android.libraries.navigation.internal.xc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileInputStream f39168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f39169b;

    public a(FileInputStream fileInputStream, File file) {
        super(fileInputStream);
        this.f39168a = fileInputStream;
        this.f39169b = file;
    }

    @Override // com.google.android.libraries.navigation.internal.xc.a
    public final File a() {
        return this.f39169b;
    }
}
