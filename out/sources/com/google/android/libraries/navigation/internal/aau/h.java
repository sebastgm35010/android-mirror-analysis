package com.google.android.libraries.navigation.internal.aau;

import android.opengl.GLSurfaceView;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aad.p;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8353a = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public volatile GLSurfaceView f8354b = null;

    protected abstract void a();

    public final void b() {
        p.f(f8353a, 3);
        a();
    }
}
