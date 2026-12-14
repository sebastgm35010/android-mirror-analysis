package net.easyconn.carman.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.HashMap;
import net.easyconn.carman.UsbDialog;
import net.easyconn.carman.common.dialog.CommonDialog;
import net.easyconn.carman.common.stats.StatsUtils;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;

/* JADX INFO: loaded from: classes8.dex */
public class ECUtils {
    private static final String FIRST_CONNECT = "first_connect";
    private static long connectStartTime;
    private static UsbDialog mUSBdialog;

    public static boolean checkHUID(Context context) {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(context).m().M();
        if (ecp_c2p_client_infoM == null) {
            return false;
        }
        ecp_c2p_client_infoM.H();
        return ClientVerify.checkHUID(context, ecp_c2p_client_infoM.w(), ecp_c2p_client_infoM.I(), ecp_c2p_client_infoM.x()) == 1;
    }

    public static void checkSplitMapScreen(final Context context) {
        if (net.easyconn.carman.sdk_communication.h0.k(context).m().k0()) {
            if (!LocalConfigFileUtils.getInstance().hasGooglePay()) {
                z2.m.a(false, new Runnable() { // from class: net.easyconn.carman.utils.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ECUtils.showSplitScreenDialog(context);
                    }
                });
            } else if (z2.m.c() && z2.m.e()) {
                showSplitScreenDialog(context);
            }
        }
    }

    private static String getConnectString(int i7) {
        if (i7 == 6) {
            return "WLAN直连";
        }
        if (i7 == 2) {
            return WifiUtls.isWifiApOpen(net.easyconn.carman.common.base.x.a()) ? "连接手机热点" : "连接车机热点";
        }
        return "USB连接";
    }

    public static void onConnectBegin() {
        connectStartTime = System.currentTimeMillis();
    }

    public static void onConnectEnd() {
        long jCurrentTimeMillis = (System.currentTimeMillis() - connectStartTime) / 60000;
        String str = Build.BRAND + "_" + Build.MODEL + "_" + Build.VERSION.SDK_INT;
        if (jCurrentTimeMillis >= 60) {
            connectStartTime = 0L;
            net.easyconn.carman.i1.onAction(NewMotion.EASY_CONNECT_TIME_LONG.value, str);
        }
        if (jCurrentTimeMillis >= 30) {
            connectStartTime = 0L;
            net.easyconn.carman.i1.onAction(NewMotion.EASY_CONNECT_TIME_MIDDLE.value, str);
        }
        if (jCurrentTimeMillis >= 10) {
            connectStartTime = 0L;
            net.easyconn.carman.i1.onAction(NewMotion.EASY_CONNECT_TIME_SHORT.value, str);
        }
    }

    public static void showAppUsageDialog(final Activity activity, final int i7) {
        CommonDialog commonDialog = (CommonDialog) net.easyconn.carman.common.dialog.c.a(CommonDialog.class);
        if (commonDialog != null) {
            commonDialog.setButton(activity.getString(net.easyconn.carman.common.R.string.auto_dialog_cancel), activity.getString(net.easyconn.carman.common.R.string.tosetting));
            commonDialog.setContent(activity.getString(net.easyconn.carman.common.R.string.useage_perssion), null);
            commonDialog.setCanceledOnTouchOutside(false);
            commonDialog.setCancelable(false);
            commonDialog.setOnActionListener(new CommonDialog.d() { // from class: net.easyconn.carman.utils.ECUtils.3
                @Override // net.easyconn.carman.common.dialog.CommonDialog.d
                public void onCancel() {
                    h1.b.a(activity);
                }

                @Override // net.easyconn.carman.common.dialog.CommonDialog.d
                public void onConfirm() {
                    try {
                        activity.startActivityForResult(new Intent("android.settings.USAGE_ACCESS_SETTINGS"), i7);
                    } catch (Exception e7) {
                        L.e("ECUtils", e7);
                    }
                }
            });
            commonDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showSplitScreenDialog(final Context context) {
        CommonDialog commonDialog = (CommonDialog) net.easyconn.carman.common.dialog.c.a(CommonDialog.class);
        if (commonDialog != null) {
            commonDialog.setContent(context.getString(net.easyconn.carman.common.R.string.attemp_split_screen), null);
            commonDialog.setButton(context.getString(net.easyconn.carman.common.R.string.ec_usb_cancel), context.getString(net.easyconn.carman.common.R.string.button_confirm));
            commonDialog.setCancelable(true);
            commonDialog.setCanceledOnTouchOutside(false);
            commonDialog.setOnActionListener(new CommonDialog.d() { // from class: net.easyconn.carman.utils.ECUtils.1
                @Override // net.easyconn.carman.common.dialog.CommonDialog.d
                public /* bridge */ /* synthetic */ void onCancel() {
                    super.onCancel();
                }

                @Override // net.easyconn.carman.common.dialog.CommonDialog.d
                public void onConfirm() {
                    L.d("ECUtils", "click confirm button show mapbox presentation");
                    MapboxUtils.initToken(context);
                    MapboxUtils.showMapboxPresentation(context);
                }
            });
            commonDialog.show();
        }
    }

    public static void showUsbDialog(final Context context) {
        UsbDialog usbDialog = mUSBdialog;
        if (usbDialog == null || !usbDialog.isShowing()) {
            UsbDialog usbDialog2 = (UsbDialog) net.easyconn.carman.common.dialog.c.a(UsbDialog.class);
            mUSBdialog = usbDialog2;
            if (usbDialog2 != null) {
                usbDialog2.setCanceledOnTouchOutside(false);
                mUSBdialog.setCancelable(false);
                mUSBdialog.setActionListener(new UsbDialog.d() { // from class: net.easyconn.carman.utils.ECUtils.2
                    @Override // net.easyconn.carman.UsbDialog.d
                    public void goSetting() {
                        try {
                            context.startActivity(new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS").addFlags(268435456));
                        } catch (Throwable unused) {
                            context.startActivity(new Intent("android.settings.SETTINGS").addFlags(268435456));
                        }
                    }

                    @Override // net.easyconn.carman.UsbDialog.d
                    public void onCheckedChanged(boolean z6) {
                        SpUtil.put(context, "SP_USB_DEBUG_DIALOG", Boolean.valueOf(z6));
                    }
                });
                mUSBdialog.show();
            }
        }
    }

    public static void uploadStats(Context context) {
        boolean z6 = SpUtil.getBoolean(context, FIRST_CONNECT, false);
        if (!z6) {
            SpUtil.put(context, FIRST_CONNECT, Boolean.TRUE);
        }
        HashMap map = new HashMap();
        map.put("connect-type", getConnectString(net.easyconn.carman.sdk_communication.b0.V()));
        map.put("connect-flavor", StatsUtils.getChannelName(context));
        net.easyconn.carman.i1.onAction((z6 ? NewMotion.APP_SECONDLY_CONNECT : NewMotion.APP_FIRSTLY_CONNECT).value, map);
    }
}
