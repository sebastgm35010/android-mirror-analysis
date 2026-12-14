package net.easyconn.carman.sdk_communication;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes8.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static m f57000b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57001a;

    private m() {
    }

    public static m a() {
        if (f57000b == null) {
            f57000b = new m();
        }
        return f57000b;
    }

    private boolean d(Bitmap bitmap) {
        if (!net.easyconn.carman.common.base.o0.I()) {
            return false;
        }
        net.easyconn.carman.common.base.o0.z().x0(bitmap);
        return true;
    }

    private boolean f() {
        if (!net.easyconn.carman.common.base.o0.I()) {
            return false;
        }
        net.easyconn.carman.common.base.o0.z().L0(this.f57001a);
        return true;
    }

    public boolean b() {
        return net.easyconn.carman.common.base.o0.I();
    }

    public boolean c(int i7, Bitmap bitmap) {
        if (this.f57001a > i7) {
            return false;
        }
        this.f57001a = i7;
        if (bitmap == null) {
            return false;
        }
        d(bitmap);
        return false;
    }

    public void e(int i7) {
        if (this.f57001a > i7) {
            return;
        }
        this.f57001a = i7;
        f();
    }

    public void g(int i7) {
        net.easyconn.carman.common.base.o0.z().N0();
    }
}
