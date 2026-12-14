package net.easyconn.carman.common.utils;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.annotation.NonNull;
import j4.l;
import l2.e;
import l2.z;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.d;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.dialog.VirtualDialogLayer;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BlueToothPhoneTools {

    public static class OpenBlueToothDialog extends VirtualBaseDialog {
        private static final String TAG = "OpenBlueToothDialog";

        class a extends f {
            a() {
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                OpenBlueToothDialog.this.dismiss();
            }
        }

        class b extends f {
            b() {
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                OpenBlueToothDialog.this.dismiss();
                if (z.i() || z.j()) {
                    e.b(x.a(), R.string.locked_no_operation);
                } else {
                    e.b(x.a(), R.string.goto_phone_and_pair_toast);
                    BlueToothPhoneTools.d(OpenBlueToothDialog.this.getContext());
                }
            }
        }

        public OpenBlueToothDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
            super(virtualDialogLayer);
        }

        @NonNull
        public static String getSaveTag() {
            return TAG;
        }

        @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
        public int getDialogLayoutId() {
            return R.layout.dialog_open_bluetooth;
        }

        @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
        public void initView() {
            findViewById(R.id.tv_cancel).setOnClickListener(new a());
            findViewById(R.id.tv_enter).setOnClickListener(new b());
        }
    }

    class a extends MirrorStandardDialog.d {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCenterEnterClick() {
            super.onCenterEnterClick();
            BlueToothPhoneTools.e(x.a());
        }
    }

    public static boolean a() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            return defaultAdapter != null && defaultAdapter.isEnabled() && defaultAdapter.getProfileConnectionState(2) == 2;
        } catch (Throwable th) {
            L.e("BlueToothPhoneTools", th);
        }
    }

    public static boolean b() {
        return BluetoothUtil.isBlueToothHeadsetConnected() || BluetoothUtil.isBlueToothA2DPConnected();
    }

    public static boolean c() {
        return h0.k(x.a()).m().q0();
    }

    public static void d(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.settings.BLUETOOTH_SETTINGS");
        try {
            context.startActivity(intent);
        } catch (Throwable th) {
            L.e("BlueToothPhoneTools", th);
        }
    }

    public static void e(Context context) {
        b0 b0VarM = h0.k(context).m();
        if (b0VarM.O0()) {
            b0VarM.e(new l(context));
        } else {
            L.d("BlueToothPhoneTools", "not supportBTSetting");
        }
    }

    public static void f() {
        try {
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) d.d(MirrorStandardDialog.class);
            if (mirrorStandardDialog != null) {
                mirrorStandardDialog.setContent(R.string.open_bluetooth_title, 8388611);
                mirrorStandardDialog.setCenterEnterText(R.string.dialog_sure);
                mirrorStandardDialog.setActionListener(new a());
                mirrorStandardDialog.show();
            }
        } catch (Exception e7) {
            L.e("BlueToothPhoneTools", e7.getMessage());
        }
    }
}
