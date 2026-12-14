package com.google.android.libraries.navigation.internal.aat;

import java.io.ByteArrayInputStream;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8285a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8286b = new a();

    private a() {
    }

    public static b a(byte[] bArr) {
        return new b(new InflaterInputStream(new ByteArrayInputStream(bArr)));
    }
}
