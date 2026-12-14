package net.easyconn.carman;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.XmlResourceParser;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.ParcelFileDescriptor;
import java.io.File;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.BroadcastReceiverUtils;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PendingIntentUtil;
import net.easyconn.carman.utils.ReflectUtil;

/* JADX INFO: loaded from: classes7.dex */
public class AccessoryManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f53618d = "AccessoryManager";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AccessoryManager f53619e = new AccessoryManager();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UsbAccessory f53620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ParcelFileDescriptor f53621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccessoryReceiver f53622c;

    public static class AccessoryReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            String str = AccessoryManager.f53618d;
            L.d(str, "AccessoryReceiver.onReceive: " + intent);
            if ("net.easyconn.carman.action.USB_PERMISSION".equals(action)) {
                AccessoryManager.f().j(context);
                UsbAccessory usbAccessory = (UsbAccessory) intent.getParcelableExtra("accessory");
                if (!intent.getBooleanExtra("permission", false)) {
                    L.d(str, "permission denied for accessory=" + usbAccessory);
                } else if (usbAccessory != null) {
                    AccessoryManager.f().h(context, usbAccessory);
                }
                ClientVerify.clearRefuseList();
                return;
            }
            if ("android.hardware.usb.action.USB_ACCESSORY_ATTACHED".equals(action)) {
                return;
            }
            if ("android.hardware.usb.action.USB_ACCESSORY_DETACHED".equals(action)) {
                AccessoryManager.f().j(context);
                AccessoryManager.f().d();
                ClientVerify.clearRefuseList();
            } else if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                ClientVerify.clearRefuseList();
                AccessoryManager.f().d();
            } else if ("android.intent.action.ACTION_POWER_DISCONNECTED".equalsIgnoreCase(action)) {
                ClientVerify.clearRefuseList();
                L.d(str, "ACTION_POWER_DISCONNECTED showDisconnectToast: " + AccessoryManager.f().d());
            }
        }
    }

    class a implements JAdbd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f53623a;

        a(Context context) {
            this.f53623a = context;
        }

        @Override // net.easyconn.carman.JAdbd.a
        public void a(String str) {
            ClientVerify.setCarUUID(str);
        }

        @Override // net.easyconn.carman.JAdbd.a
        public void onError(int i7, String str) {
            L.d(AccessoryManager.f53618d, "JAdbdErrorListener.onEvent code=" + i7 + "," + str);
            AccessoryManager.this.d();
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(this.f53623a).m().M();
            if (ecp_c2p_client_infoM != null) {
                int iH = ecp_c2p_client_infoM.H();
                if (iH == 0 || iH == 1) {
                    net.easyconn.carman.common.base.o0.z().M0();
                }
            }
        }
    }

    private AccessoryManager() {
    }

    private boolean c(UsbAccessory usbAccessory) {
        try {
            XmlResourceParser xml = net.easyconn.carman.common.base.x.a().getResources().getXml(net.easyconn.carman.ec.R.xml.accessory_filter);
            if (xml != null && usbAccessory != null) {
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && "usb-accessory".equals(xml.getName())) {
                        String attributeValue = "";
                        String attributeValue2 = "";
                        for (int i7 = 0; i7 < xml.getAttributeCount(); i7++) {
                            if ("model".equalsIgnoreCase(xml.getAttributeName(i7))) {
                                attributeValue = xml.getAttributeValue(i7);
                            } else if ("manufacturer".equalsIgnoreCase(xml.getAttributeName(i7))) {
                                attributeValue2 = xml.getAttributeValue(i7);
                            }
                            L.d(f53618d, xml.getAttributeName(i7) + " = " + xml.getAttributeValue(i7));
                        }
                        if (attributeValue != null && attributeValue2 != null && attributeValue.equalsIgnoreCase(usbAccessory.getModel()) && attributeValue2.equalsIgnoreCase(usbAccessory.getManufacturer())) {
                            return true;
                        }
                    }
                    xml.next();
                }
            }
        } catch (Throwable th) {
            L.e(f53618d, th);
        }
        return false;
    }

    private void e(Context context) {
        String str = f53618d;
        L.d(str, "discoverAccessory");
        UsbManager usbManager = (UsbManager) context.getSystemService("usb");
        if (usbManager == null) {
            L.e(str, "discoverAccessory: usbManager is null");
            return;
        }
        UsbAccessory[] accessoryList = usbManager.getAccessoryList();
        StringBuilder sb = new StringBuilder();
        sb.append("discoverAccessory: getAccessoryList accessories length=");
        sb.append(accessoryList == null ? 0 : accessoryList.length);
        L.d(str, sb.toString());
        if (accessoryList != null && accessoryList.length > 0) {
            for (UsbAccessory usbAccessory : accessoryList) {
                if (!usbManager.hasPermission(usbAccessory)) {
                    L.d(f53618d, "discoverAccessory: requestPermission");
                    usbManager.requestPermission(usbAccessory, PendingIntentUtil.getBroadcast(context, 0, new Intent("net.easyconn.carman.action.USB_PERMISSION"), 0));
                    break;
                } else {
                    if (h(context, usbAccessory)) {
                        break;
                    }
                }
            }
        }
        i(context);
    }

    public static AccessoryManager f() {
        return f53619e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(Context context, UsbAccessory usbAccessory) {
        String str = f53618d;
        L.d(str, "openAccessory: " + usbAccessory);
        if (usbAccessory == null) {
            return false;
        }
        if (!c(usbAccessory)) {
            L.d(str, "openAccessory: accessory properties are not matched");
            return false;
        }
        if (this.f53620a != null || this.f53621b != null) {
            L.ps(str, "openAccessory: accessory is online, do not need to reopen it");
            return false;
        }
        String absolutePath = f2.b.e().A() ? new File(FileStorageManager.getLogDir(), "jadbd.log").getAbsolutePath() : null;
        UsbManager usbManager = (UsbManager) context.getSystemService("usb");
        if (usbManager == null) {
            L.e(str, "openAccessory: usbManager is null");
            return false;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenAccessory = usbManager.openAccessory(usbAccessory);
            if (parcelFileDescriptorOpenAccessory == null) {
                L.e(str, "openAccessory: failed to open accessory=" + usbAccessory);
                return false;
            }
            if (JAdbd.getInstance().initJAdbd(parcelFileDescriptorOpenAccessory, new a(context), absolutePath) != 0) {
                L.d(str, "openAccessory: initJAdbd failed");
                return false;
            }
            L.d(str, "openAccessory: initJAdbd ok");
            this.f53620a = usbAccessory;
            this.f53621b = parcelFileDescriptorOpenAccessory;
            ReflectUtil.ecStartPXCByAccessory();
            i(context);
            ClientVerify.clearRefuseList();
            return true;
        } catch (Throwable th) {
            L.e(f53618d, th);
            return false;
        }
    }

    private void i(Context context) {
        if (this.f53622c == null) {
            this.f53622c = new AccessoryReceiver();
            IntentFilter intentFilter = new IntentFilter("net.easyconn.carman.action.USB_PERMISSION");
            intentFilter.addAction("android.hardware.usb.action.USB_ACCESSORY_DETACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            BroadcastReceiverUtils.registerReceiver(context.getApplicationContext(), this.f53622c, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context) {
        try {
            context.getApplicationContext().unregisterReceiver(this.f53622c);
        } catch (Throwable th) {
            L.e(f53618d, th);
        }
        this.f53622c = null;
    }

    public boolean d() {
        L.d(f53618d, "closeAccessory:" + this.f53620a);
        try {
            boolean zN = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n();
            JAdbd.getInstance().releaseJAdbd();
            this.f53620a = null;
            ParcelFileDescriptor parcelFileDescriptor = this.f53621b;
            if (parcelFileDescriptor == null) {
                return false;
            }
            parcelFileDescriptor.close();
            this.f53621b = null;
            return zN;
        } catch (Exception e7) {
            L.e(f53618d, e7);
            return false;
        }
    }

    public void g(Context context, Intent intent, boolean z6) {
        String action = intent == null ? "" : intent.getAction();
        String str = f53618d;
        L.d(str, "onReceiveIntent: " + action + ", fromOnCreate=" + z6);
        if (!"android.hardware.usb.action.USB_ACCESSORY_ATTACHED".equals(action)) {
            if (z6) {
                e(context);
                return;
            }
            return;
        }
        if (this.f53620a != null || this.f53621b != null) {
            L.d(str, "onReceiveIntent: accessory is online, do not need to reopen it");
            return;
        }
        UsbAccessory usbAccessory = (UsbAccessory) intent.getParcelableExtra("accessory");
        if (usbAccessory == null) {
            e(context);
            return;
        }
        UsbManager usbManager = (UsbManager) context.getSystemService("usb");
        if (usbManager == null) {
            L.e(str, "onReceiveIntent: usbManager is null");
        } else {
            if (usbManager.hasPermission(usbAccessory)) {
                h(context, usbAccessory);
                return;
            }
            L.d(str, "onReceiveIntent: requestPermission");
            i(context);
            usbManager.requestPermission(usbAccessory, PendingIntentUtil.getBroadcast(context, 0, new Intent("net.easyconn.carman.action.USB_PERMISSION"), 0));
        }
    }
}
