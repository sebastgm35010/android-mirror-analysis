package net.easyconn.carman.common.utils;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.dialog.LoadingDialog;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.dialog.VirtualDialogLayer;
import net.easyconn.carman.common.dialog.c;
import net.easyconn.carman.common.utils.CarmanDialogUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CarmanDialogUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f55068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f55069b = Collections.synchronizedList(new ArrayList());

    public static class CarmanLoadingDialog extends LoadingDialog {
        public CarmanLoadingDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
            super(virtualDialogLayer);
        }

        @Override // net.easyconn.carman.common.dialog.LoadingDialog, net.easyconn.carman.common.dialog.VirtualBaseDialog
        public void onDismiss(int i7) {
            super.onDismiss(i7);
            CarmanDialogUtil.f55069b.remove(this);
            CarmanDialogUtil.e();
            L.p("CarmanDialogUtil", "dialog onDismiss dialogLayer = " + CarmanDialogUtil.f55068a);
        }

        @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
        public void show() {
            super.show();
            CarmanDialogUtil.f55069b.add(this);
            CarmanDialogUtil.d();
            L.p("CarmanDialogUtil", "dialog show dialogLayer = " + CarmanDialogUtil.f55068a);
        }
    }

    static /* synthetic */ int d() {
        int i7 = f55068a;
        f55068a = i7 + 1;
        return i7;
    }

    static /* synthetic */ int e() {
        int i7 = f55068a;
        f55068a = i7 - 1;
        return i7;
    }

    public static void f() {
        if (f55069b.size() > 0) {
            List list = f55069b;
            final VirtualBaseDialog virtualBaseDialog = (VirtualBaseDialog) list.get(list.size() - 1);
            if (virtualBaseDialog != null) {
                virtualBaseDialog.post(new Runnable() { // from class: l2.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        CarmanDialogUtil.h(virtualBaseDialog);
                    }
                });
            }
        }
    }

    public static boolean g() {
        Iterator it = f55069b.iterator();
        while (it.hasNext()) {
            VirtualBaseDialog virtualBaseDialog = (VirtualBaseDialog) it.next();
            if (virtualBaseDialog != null) {
                if (virtualBaseDialog.isShowing()) {
                    return true;
                }
                it.remove();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(VirtualBaseDialog virtualBaseDialog) {
        if (virtualBaseDialog == null || !virtualBaseDialog.isShowing()) {
            return;
        }
        virtualBaseDialog.dismiss();
    }

    public static void i(String str) {
        j(str, null);
    }

    public static void j(String str, LoadingDialog.a aVar) {
        LoadingDialog loadingDialog = (LoadingDialog) c.a(CarmanLoadingDialog.class);
        if (loadingDialog != null) {
            loadingDialog.setMessage(str);
            loadingDialog.setOnDismissListener(aVar);
            loadingDialog.show();
        }
    }
}
