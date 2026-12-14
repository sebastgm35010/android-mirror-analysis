package net.easyconn.carman.common.base.mirror;

import android.graphics.Point;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.DisplayMetricsUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorFloatMirrorStandardDialog extends MirrorStandardDialog {
    private static final String TAG = "MirrorFloatMirrorStandardDialog";
    private int modifyWidth;

    public MirrorFloatMirrorStandardDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        net.easyconn.carman.common.base.x.a();
        Point phoneDisplaySize = DisplayMetricsUtil.getPhoneDisplaySize(net.easyconn.carman.common.base.x.a());
        if (phoneDisplaySize.x == 0 || phoneDisplaySize.y == 0) {
            L.d(TAG, "phoneSize.x == 0 || phoneSize.y == 0");
            return;
        }
        Protocol.ReqConfigCapture reqConfigCaptureA = o0.z().A();
        float fMin = (Math.min(phoneDisplaySize.x, phoneDisplaySize.y) * 1.0f) / Math.max(phoneDisplaySize.x, phoneDisplaySize.y);
        if (reqConfigCaptureA == null || reqConfigCaptureA.getDeviceWidth() == 0 || reqConfigCaptureA.getDeviceHeight() == 0) {
            L.d(TAG, "capture == null || capture.getDeviceWidth() == 0 || capture.getDeviceHeight() == 0");
            return;
        }
        boolean z6 = (((float) reqConfigCaptureA.getDeviceWidth()) * 1.0f) / ((float) reqConfigCaptureA.getDeviceHeight()) >= fMin;
        int height = dialogContainer.getHeight();
        this.modifyWidth = dialogContainer.getWidth();
        if (z6) {
            this.modifyWidth = (int) (height * fMin);
        }
        this.modifyWidth = dialogContainer.getWidth();
        if (z6) {
            this.modifyWidth = (int) (fMin * height);
        }
        L.d(TAG, "modifyWidth = " + this.modifyWidth + "  modifyHeight = " + height);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog
    public int getClipRect() {
        return R.dimen.r_5;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog, net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return net.easyconn.carman.common.R.layout.dialog_mirror_standard_float;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return (int) (this.modifyWidth - DimenUtil.dp2Pixel(getContext(), 24.0f));
    }
}
