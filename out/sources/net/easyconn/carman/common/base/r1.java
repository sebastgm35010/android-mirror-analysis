package net.easyconn.carman.common.base;

import android.graphics.Rect;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes7.dex */
public class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f54638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f54639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DisplayMetrics f54640c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f54641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Rect f54642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DisplayMetrics f54643c;

        public r1 a() {
            Rect rect = this.f54641a;
            if (rect == null) {
                throw new RuntimeException("portraitRect null");
            }
            Rect rect2 = this.f54642b;
            if (rect2 == null) {
                throw new RuntimeException("landscapeRect null");
            }
            DisplayMetrics displayMetrics = this.f54643c;
            if (displayMetrics != null) {
                return new r1(rect, rect2, displayMetrics);
            }
            throw new RuntimeException("splitDisplayMetrics null");
        }

        public a b(Rect rect) {
            this.f54642b = rect;
            return this;
        }

        public a c(Rect rect) {
            this.f54641a = rect;
            return this;
        }

        public a d(DisplayMetrics displayMetrics) {
            this.f54643c = displayMetrics;
            return this;
        }
    }

    public r1(Rect rect, Rect rect2, DisplayMetrics displayMetrics) {
        this.f54638a = rect;
        this.f54639b = rect2;
        this.f54640c = displayMetrics;
    }

    Rect a() {
        return this.f54639b;
    }

    Rect b() {
        return this.f54638a;
    }

    DisplayMetrics c() {
        return this.f54640c;
    }

    public String toString() {
        return "SplitMirrorConfig{portraitRect=" + this.f54638a + ", landscapeRect=" + this.f54639b + ", splitDisplayMetrics=" + this.f54640c + '}';
    }
}
