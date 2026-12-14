package com.google.android.libraries.navigation.internal.nk;

import android.opengl.GLES32;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f29325a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f29326b = new AtomicBoolean(false);

    public static a a(String str) {
        if (c()) {
            return d(str);
        }
        return null;
    }

    public static final a b(String str, Enum r6) {
        if (c()) {
            return d(str.concat(String.valueOf(r6.name())));
        }
        return null;
    }

    public static final boolean c() {
        return f29326b.get();
    }

    private static a d(String str) {
        if (c()) {
            GLES32.glPushDebugGroup(33354, 1, str.length(), str);
        }
        return f29325a;
    }
}
