package net.easyconn.carman.common.base.mirror;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public abstract class v {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Context context, String str, int i7) {
        MirrorStandardToast mirrorStandardToast = (MirrorStandardToast) d.h(context, MirrorStandardToast.class);
        if (mirrorStandardToast != null) {
            mirrorStandardToast.setText(str);
            mirrorStandardToast.setDuration(i7);
            mirrorStandardToast.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(String str) {
        MirrorStandardToast mirrorStandardToast = (MirrorStandardToast) d.g(MirrorStandardToast.class);
        if (mirrorStandardToast != null) {
            mirrorStandardToast.setText(str);
            mirrorStandardToast.setDuration(3000);
            mirrorStandardToast.show();
        }
    }

    public static void e(int i7) {
        j(net.easyconn.carman.common.base.x.a().getString(i7));
    }

    public static void f(Context context, int i7) {
        h(context, net.easyconn.carman.common.base.x.a().getString(i7));
    }

    public static void g(Context context, int i7, int i8) {
        i(context, net.easyconn.carman.common.base.x.a().getString(i7), i8);
    }

    public static void h(Context context, String str) {
        i(context, str, 3000);
    }

    public static void i(final Context context, final String str, final int i7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.u
            @Override // java.lang.Runnable
            public final void run() {
                v.c(context, str, i7);
            }
        });
    }

    public static void j(String str) {
        h(null, str);
    }

    public static void k(String str) {
        MirrorStandardToast mirrorStandardToast = (MirrorStandardToast) d.b(MirrorStandardToast.class);
        if (mirrorStandardToast != null) {
            mirrorStandardToast.setText(str);
            mirrorStandardToast.setDuration(3000);
            mirrorStandardToast.show();
        }
    }

    public static void l(int i7) {
        m(net.easyconn.carman.common.base.x.a().getString(i7));
    }

    public static void m(final String str) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.t
            @Override // java.lang.Runnable
            public final void run() {
                v.d(str);
            }
        });
    }
}
