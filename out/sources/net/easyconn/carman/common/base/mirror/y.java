package net.easyconn.carman.common.base.mirror;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MirrorLoadingDialog f54543a;

    class a implements MirrorDialog.b {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            MirrorLoadingDialog unused = y.f54543a = null;
        }
    }

    class b implements MirrorDialog.b {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            MirrorLoadingDialog unused = y.f54543a = null;
        }
    }

    public static void b() {
        MirrorLoadingDialog mirrorLoadingDialog = f54543a;
        if (mirrorLoadingDialog != null) {
            mirrorLoadingDialog.dismiss();
            f54543a = null;
        }
    }

    public static void c() {
        MirrorLoadingDialog mirrorLoadingDialog = f54543a;
        if (mirrorLoadingDialog != null) {
            mirrorLoadingDialog.dismissOnMainUI();
            f54543a = null;
        }
    }

    public static boolean d() {
        MirrorLoadingDialog mirrorLoadingDialog = f54543a;
        return mirrorLoadingDialog != null && mirrorLoadingDialog.isShowing();
    }

    public static void e(Context context) {
        if (f54543a == null) {
            f54543a = (MirrorLoadingDialog) d.c(context, MirrorLoadingDialog.class);
        }
        MirrorLoadingDialog mirrorLoadingDialog = f54543a;
        if (mirrorLoadingDialog != null) {
            mirrorLoadingDialog.setCanceledOnTouchOutside(false);
            f54543a.setCancelable(true);
            f54543a.setOnDismissListener(new a());
            f54543a.show();
        }
    }

    public static void f(Context context) {
        if (f54543a == null) {
            f54543a = (MirrorLoadingDialog) d.c(context, MirrorLoadingDialog.class);
        }
        MirrorLoadingDialog mirrorLoadingDialog = f54543a;
        if (mirrorLoadingDialog != null) {
            mirrorLoadingDialog.setCanceledOnTouchOutside(false);
            f54543a.setCancelable(true);
            f54543a.setOnDismissListener(new b());
            f54543a.showOnMainUI();
        }
    }
}
