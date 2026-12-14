package com.easyconn.epsdk;

import android.content.Context;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class EPSDK {
    private static final String TAG = "epsdk";
    private static final EPSDK ourInstance = new EPSDK();
    private ParcelFileDescriptor mFileDescriptor;
    private boolean mInitialized = false;
    private UsbAccessory mUsbAccessory;

    static {
        System.loadLibrary("EPSDK");
    }

    private EPSDK() {
    }

    public static EPSDK getInstance() {
        return ourInstance;
    }

    private native int native_bindAOATransport(int i7);

    private native void native_clearClientPXCPermissionInfo();

    private native void native_clearRejectedClientInfo();

    private native int native_closeMirror();

    private native int native_initialize(EPTypes.EPSDKConfig ePSDKConfig, IEPCallBack iEPCallBack);

    private native int native_notifyClientPXCPermission(int i7);

    private native int native_notifyMirrorStatus(boolean z6);

    private native void native_registerScreenEventHandle(IEPScreenEventHandle iEPScreenEventHandle);

    private native void native_registerVideoSource(IEPVideoSource iEPVideoSource);

    private native void native_release();

    private native int native_requestEasyConnToBackground();

    private native int native_requestEasyConnToMainPage();

    private native int native_sendAudioData(byte[] bArr, int i7, int i8, EPTypes.EPAudioType ePAudioType);

    private native int native_sendAudioStart(EPTypes.EPAudioInfo ePAudioInfo, EPTypes.EPAudioType ePAudioType);

    private native int native_sendAudioStop(EPTypes.EPAudioType ePAudioType);

    private native int native_sendFileByEPFTP(String str);

    private native void native_setLogInfo(EPTypes.EPLogLevel ePLogLevel, int i7, boolean z6);

    private native int native_startAudioRecord(EPTypes.EPAudioInfo ePAudioInfo);

    private native int native_startECService();

    private native int native_startEPFTPService(String str);

    private native int native_startMIService();

    private native int native_stopAudioRecord();

    private native void native_stopECService();

    private native void native_stopEPFTPService();

    private native void native_stopFileTransferByEPFTP();

    private native void native_stopMIService();

    private native void native_unBindAOATransport();

    public void clearClientPXCPermissionInfo() {
        native_clearClientPXCPermissionInfo();
    }

    public void clearRejectedClientInfo() {
        native_clearRejectedClientInfo();
    }

    public void closeAccessory() {
        Log.d(TAG, "closeAccessory, this=" + this);
        try {
            this.mUsbAccessory = null;
            ParcelFileDescriptor parcelFileDescriptor = this.mFileDescriptor;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
                this.mFileDescriptor = null;
                native_unBindAOATransport();
            }
        } catch (Exception e7) {
            Log.e(TAG, e7.toString());
        }
        Log.d(TAG, "closeAccessory done");
    }

    public int closeMirror() {
        return native_closeMirror();
    }

    public int initialize(Context context, EPTypes.EPSDKConfig ePSDKConfig, IEPCallBack iEPCallBack) {
        if (iEPCallBack == null || ePSDKConfig == null) {
            return -2;
        }
        String str = ePSDKConfig.workSpace;
        if (str == null || str.isEmpty() || !new File(ePSDKConfig.workSpace).exists()) {
            ePSDKConfig.workSpace = context.getFilesDir().getAbsolutePath();
        }
        return native_initialize(ePSDKConfig, iEPCallBack);
    }

    public int notifyClientPXCPermission(int i7) {
        return native_notifyClientPXCPermission(i7);
    }

    public int notifyMirrorStatus(boolean z6) {
        return native_notifyMirrorStatus(z6);
    }

    public boolean openAccessory(Context context, UsbAccessory usbAccessory) {
        Log.d(TAG, "openAccessory: this=" + this + ", accessory=" + usbAccessory + ", mUsbAccessory=" + this.mUsbAccessory);
        if (this.mUsbAccessory != null || this.mFileDescriptor != null) {
            Log.d(TAG, "openAccessory: accessory is online, do not need to reopen it");
            return false;
        }
        ParcelFileDescriptor parcelFileDescriptorOpenAccessory = ((UsbManager) context.getSystemService("usb")).openAccessory(usbAccessory);
        if (parcelFileDescriptorOpenAccessory == null) {
            Log.e(TAG, "openAccessory: failed to open accessory=" + usbAccessory);
        } else {
            if (native_bindAOATransport(parcelFileDescriptorOpenAccessory.getFd()) == 0) {
                Log.d(TAG, "openAccessory ok");
                this.mUsbAccessory = usbAccessory;
                this.mFileDescriptor = parcelFileDescriptorOpenAccessory;
                return true;
            }
            Log.e(TAG, "bindAOATransport failed");
        }
        return false;
    }

    public void registerScreenEventHandle(IEPScreenEventHandle iEPScreenEventHandle) {
        if (iEPScreenEventHandle == null) {
            return;
        }
        native_registerScreenEventHandle(iEPScreenEventHandle);
    }

    public void registerVideoSource(IEPVideoSource iEPVideoSource) {
        if (iEPVideoSource == null) {
            return;
        }
        native_registerVideoSource(iEPVideoSource);
    }

    public void release() {
        native_release();
    }

    public int requestEasyConnToBackgroud() {
        return native_requestEasyConnToBackground();
    }

    public int requestEasyConnToBackground() {
        return native_requestEasyConnToBackground();
    }

    public int requestEasyConnToMainPage() {
        return native_requestEasyConnToMainPage();
    }

    public int sendAudioStart(EPTypes.EPAudioInfo ePAudioInfo, EPTypes.EPAudioType ePAudioType) {
        if (ePAudioInfo == null) {
            return -2;
        }
        Log.d(TAG, "sendAudioStart info = " + ePAudioInfo + " type = " + ePAudioType);
        return native_sendAudioStart(ePAudioInfo, ePAudioType);
    }

    public int sendAudioStop(EPTypes.EPAudioType ePAudioType) {
        Log.d(TAG, "sendAudioStop type = " + ePAudioType);
        return native_sendAudioStop(ePAudioType);
    }

    public int sendAudioeData(byte[] bArr, int i7, int i8, EPTypes.EPAudioType ePAudioType) {
        if (bArr == null) {
            return -2;
        }
        return native_sendAudioData(bArr, i7, i8, ePAudioType);
    }

    public int sendFileByEPFTP(String str) {
        return native_sendFileByEPFTP(str);
    }

    public void setLogInfo(EPTypes.EPLogLevel ePLogLevel, int i7, boolean z6) {
        native_setLogInfo(ePLogLevel, i7, z6);
    }

    public int startAudioRecord(EPTypes.EPAudioInfo ePAudioInfo) {
        if (ePAudioInfo == null) {
            return -2;
        }
        Log.d(TAG, "startAudioRecord info = " + ePAudioInfo);
        return native_startAudioRecord(ePAudioInfo);
    }

    public int startECService() {
        return native_startECService();
    }

    public int startEPFTPService(String str) {
        return native_startEPFTPService(str);
    }

    public int startMIService() {
        return native_startMIService();
    }

    public int stopAudioRecord() {
        return native_stopAudioRecord();
    }

    public void stopECService() {
        native_stopECService();
    }

    public void stopEPFTPService() {
        native_stopEPFTPService();
    }

    public void stopFileTransferByEPFTP() {
        native_stopFileTransferByEPFTP();
    }

    public void stopMIService() {
        native_stopMIService();
    }
}
