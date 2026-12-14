package net.easyconn.carman.sdk;

import android.graphics.Point;
import android.view.Surface;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Point f56836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f56837e;

    public int a() {
        return this.f56835c;
    }

    public int b() {
        Point point = this.f56836d;
        if (point == null) {
            return 0;
        }
        return point.y;
    }

    public int c() {
        Point point = this.f56836d;
        if (point == null) {
            return 0;
        }
        return point.x;
    }

    public void d(int i7) {
        this.f56835c = i7;
    }

    public void e(int i7) {
        this.f56834b = i7;
    }

    public void f(Surface surface) {
        this.f56837e = surface;
    }

    public void g(Point point) {
        this.f56836d = point;
    }

    public void h(int i7) {
        this.f56833a = i7;
    }

    public String toString() {
        return "CarInfo{width=" + this.f56833a + ", height=" + this.f56834b + ", dpi=" + this.f56835c + ", virtualDisplaySize=" + this.f56836d + '}';
    }
}
