package com.google.android.libraries.navigation.internal.aau;

import android.annotation.TargetApi;
import android.opengl.GLSurfaceView;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.s;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
@VisibleForTesting
public final class g extends h implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Choreographer f8352c;

    public g(@NonNull Choreographer choreographer) {
        s.k(choreographer, "choreographer");
        this.f8352c = choreographer;
    }

    @Override // com.google.android.libraries.navigation.internal.aau.h
    protected final void a() {
        this.f8352c.postFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        GLSurfaceView gLSurfaceView = this.f8354b;
        if (gLSurfaceView == null) {
            p.f(h.f8353a, 3);
        } else {
            p.f(h.f8353a, 2);
            gLSurfaceView.requestRender();
        }
    }
}
