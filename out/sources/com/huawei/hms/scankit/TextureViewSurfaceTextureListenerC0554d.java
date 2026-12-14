package com.huawei.hms.scankit;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.os.Process;
import android.view.TextureView;

/* JADX INFO: renamed from: com.huawei.hms.scankit.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class TextureViewSurfaceTextureListenerC0554d implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0556f f43833a;

    TextureViewSurfaceTextureListenerC0554d(C0556f c0556f) {
        this.f43833a = c0556f;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i8) {
        this.f43833a.E = false;
        if (surfaceTexture == null) {
            com.huawei.hms.scankit.util.a.b(C0556f.f43871a, "*** WARNING *** surfaceCreated() gave us a null surface!");
        }
        if (this.f43833a.f43887q) {
            return;
        }
        this.f43833a.f43887q = true;
        if (this.f43833a.f43877g.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) == 0) {
            C0556f c0556f = this.f43833a;
            c0556f.a(c0556f.f43882l);
        } else if (this.f43833a.f43877g instanceof Activity) {
            this.f43833a.E = true;
            ((Activity) this.f43833a.f43877g).requestPermissions(new String[]{"android.permission.CAMERA"}, 1);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f43833a.f43887q = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i8) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
