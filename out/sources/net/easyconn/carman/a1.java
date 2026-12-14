package net.easyconn.carman;

import androidx.activity.result.ActivityResultCaller;
import java.lang.ref.WeakReference;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.utils.Config;

/* JADX INFO: loaded from: classes7.dex */
public class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f53794a;

    private class b implements n1.b {
        private b() {
        }

        @Override // n1.b
        public void onDeviceConnected(IDevice iDevice) {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                baseActivity.o0(iDevice);
                for (ActivityResultCaller activityResultCaller : baseActivity.getSupportFragmentManager().getFragments()) {
                    if (activityResultCaller instanceof n1.b) {
                        ((n1.b) activityResultCaller).onDeviceConnected(iDevice);
                    }
                }
            }
        }

        @Override // n1.b
        public void onDeviceDisconnected(IDevice iDevice, int i7) {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                baseActivity.p0(iDevice, i7);
                for (ActivityResultCaller activityResultCaller : baseActivity.getSupportFragmentManager().getFragments()) {
                    if (activityResultCaller instanceof n1.b) {
                        ((n1.b) activityResultCaller).onDeviceDisconnected(iDevice, i7);
                    }
                }
            }
        }

        @Override // n1.b
        public void onError(IErrorEvent iErrorEvent) {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                ActivityResultCaller activityResultCallerG0 = baseActivity.g0();
                if (activityResultCallerG0 instanceof n1.b) {
                    ((n1.b) activityResultCallerG0).onError(iErrorEvent);
                }
            }
        }

        @Override // n1.b
        public void onReadDeviceInfo(IDevice iDevice) {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                ActivityResultCaller activityResultCallerG0 = baseActivity.g0();
                if (activityResultCallerG0 instanceof n1.b) {
                    ((n1.b) activityResultCallerG0).onReadDeviceInfo(iDevice);
                }
            }
        }

        @Override // n1.b
        public void onScanDevice(IDevice iDevice, boolean z6) {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                ActivityResultCaller activityResultCallerG0 = baseActivity.g0();
                if (activityResultCallerG0 instanceof n1.b) {
                    ((n1.b) activityResultCallerG0).onScanDevice(iDevice, z6);
                }
            }
        }

        @Override // n1.b
        public void onScanError(String str) {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                ActivityResultCaller activityResultCallerG0 = baseActivity.g0();
                if (activityResultCallerG0 instanceof n1.b) {
                    ((n1.b) activityResultCallerG0).onScanError(str);
                }
            }
        }

        @Override // n1.b
        public void onStartScan() {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                ActivityResultCaller activityResultCallerG0 = baseActivity.g0();
                if (activityResultCallerG0 instanceof n1.b) {
                    ((n1.b) activityResultCallerG0).onStartScan();
                }
            }
        }

        @Override // n1.b
        public void onStopScan() {
            BaseActivity baseActivity = (BaseActivity) a1.this.f53794a.get();
            if (baseActivity != null) {
                ActivityResultCaller activityResultCallerG0 = baseActivity.g0();
                if (activityResultCallerG0 instanceof n1.b) {
                    ((n1.b) activityResultCallerG0).onStopScan();
                }
            }
        }
    }

    public a1(BaseActivity baseActivity) {
        if (Config.isMoto()) {
            this.f53794a = new WeakReference(baseActivity);
            k1.b.c0().g0(baseActivity.getApplicationContext(), net.easyconn.carman.bluetooth.b.a.HUD);
            k1.b.c0().v0(new b());
        }
    }

    public void b() {
        if (Config.isMoto()) {
            k1.b.c0().a0();
        }
    }
}
