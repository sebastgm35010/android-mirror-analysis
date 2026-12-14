package net.easyconn.carman.bridge;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class OpenMirrorAppBridge implements OpenMirrorAppBridgeInterface {
    private static final String TAG = "OpenMirrorAppBridge";
    private static OpenMirrorAppBridgeInterface sInstance;
    private OpenMirrorAppBridgeInterface mImpl;

    private OpenMirrorAppBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (OpenMirrorAppBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static OpenMirrorAppBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (OpenMirrorAppBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OpenMirrorAppBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void callbackMirrorStatusChange(int i7) {
        L.d(TAG, "callbackMirrorStatusChange cardId:" + i7);
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.callbackMirrorStatusChange(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void callbackTwinSpaceAppLaunch(@NonNull String str) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.callbackTwinSpaceAppLaunch(str);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void checkShowMirrorControlToast() {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.checkShowMirrorControlToast();
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public boolean isFloatMirror() {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        return openMirrorAppBridgeInterface != null ? openMirrorAppBridgeInterface.isFloatMirror() : SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "key_floating_mirror", false);
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public boolean isMoveToBackWhenMirrorMode() {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            return openMirrorAppBridgeInterface.isMoveToBackWhenMirrorMode();
        }
        return true;
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openFloatMirror(Context context) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.openFloatMirror(context);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openMirror(Context context) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.openMirror(context);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openMirrorApp(Context context, String str, @Nullable String str2, @Nullable Uri uri) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.openMirrorApp(context, str, str2, uri);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void removeMirrorReqeustRunnable(boolean z6) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.removeMirrorReqeustRunnable(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void saveAndSyncFloatMirrorState(Context context, boolean z6) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.saveAndSyncFloatMirrorState(context, z6);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setAppStatusCallback(@Nullable OpenMirrorAppBridgeInterface.OnAppStatusCallback onAppStatusCallback) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.setAppStatusCallback(onAppStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setFloatMirror(boolean z6) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.setFloatMirror(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setMoveToBackWhenMirrorMode(boolean z6) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.setMoveToBackWhenMirrorMode(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void setShowMirrorControlToast(boolean z6) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.setShowMirrorControlToast(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void status(String str) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.status(str);
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void toPhoneLauncher() {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.toPhoneLauncher();
        }
    }

    @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface
    public void openMirror(Context context, OpenMirrorAppBridgeInterface.OnFailCallback onFailCallback) {
        OpenMirrorAppBridgeInterface openMirrorAppBridgeInterface = this.mImpl;
        if (openMirrorAppBridgeInterface != null) {
            openMirrorAppBridgeInterface.openMirror(context, onFailCallback);
        }
    }
}
