package net.easyconn.carman.common.base;

import android.accessibilityservice.AccessibilityService;
import android.media.MediaCodecInfo;
import android.view.Display;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface j {
    void A(int i7);

    void B(boolean z6);

    void C(z0 z0Var);

    void D(h1 h1Var, int i7);

    boolean E();

    boolean F();

    default void G(int i7) {
    }

    boolean H(int i7);

    AccessibilityService I();

    default void J(int i7) {
    }

    void K(g1 g1Var);

    default float a(int i7, int i8) {
        return 1.0f;
    }

    default void b() {
    }

    void c();

    default boolean d() {
        return false;
    }

    void e();

    boolean f();

    boolean g();

    default String getForegroundPackageName() {
        return "";
    }

    default void h(boolean z6) {
    }

    boolean i();

    default void j() {
    }

    Display k(int i7, int i8, int i9, int i10, Surface surface);

    void l(int i7);

    default void lightScreenAndDarkLater() {
    }

    void m(int i7);

    default Map n(MediaCodecInfo mediaCodecInfo) {
        return null;
    }

    void o();

    void p(MotionEvent motionEvent, int i7);

    void q(int i7);

    void r();

    void s(Display display, int i7, int i8);

    View t(int i7);

    default boolean u() {
        return false;
    }

    default int v() {
        return 0;
    }

    default String w() {
        return null;
    }

    default boolean x() {
        return false;
    }

    boolean y();

    default void z() {
    }
}
