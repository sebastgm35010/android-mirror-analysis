package net.easyconn.carman.common.utils;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.easyconn.carman.common.dialog.LoadingDialog;
import net.easyconn.carman.common.dialog.VirtualDialogLayer;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class VirtualDialogUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f55070a = "VirtualDialogUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f55071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List f55072c = Collections.synchronizedList(new ArrayList());

    public static class CarmanLoadingDialog extends LoadingDialog {
        public CarmanLoadingDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
            super(virtualDialogLayer);
        }

        @Override // net.easyconn.carman.common.dialog.LoadingDialog, net.easyconn.carman.common.dialog.VirtualBaseDialog
        public void onDismiss(int i7) {
            super.onDismiss(i7);
            VirtualDialogUtil.f55072c.remove(this);
            VirtualDialogUtil.d();
            L.p(VirtualDialogUtil.f55070a, "dialog onDismiss dialogLayer = " + VirtualDialogUtil.f55071b);
        }

        @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
        public void show() {
            super.show();
            VirtualDialogUtil.f55072c.add(this);
            VirtualDialogUtil.c();
            L.p(VirtualDialogUtil.f55070a, "dialog show dialogLayer = " + VirtualDialogUtil.f55071b);
        }
    }

    static /* synthetic */ int c() {
        int i7 = f55071b;
        f55071b = i7 + 1;
        return i7;
    }

    static /* synthetic */ int d() {
        int i7 = f55071b;
        f55071b = i7 - 1;
        return i7;
    }
}
