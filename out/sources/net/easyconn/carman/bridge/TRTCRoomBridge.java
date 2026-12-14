package net.easyconn.carman.bridge;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class TRTCRoomBridge implements TRTCRoomBridgeInterface {
    private static final String TAG = "TRTCRoomBridge";
    private static TRTCRoomBridgeInterface sInstance;
    private TRTCRoomBridgeInterface mImpl;

    private TRTCRoomBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (TRTCRoomBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static TRTCRoomBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (TRTCRoomBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new TRTCRoomBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public boolean isInTRTCRoom() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            return tRTCRoomBridgeInterface.isInTRTCRoom();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public boolean isSpeaking() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            return tRTCRoomBridgeInterface.isSpeaking();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public boolean isStartMic() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            return tRTCRoomBridgeInterface.isStartMic();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void joinTRTCRoom(String str, String str2) {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.joinTRTCRoom(str, str2);
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void leaveTRTCRoom() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.leaveTRTCRoom();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void muteAllUserAudio(boolean z6) {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.muteAllUserAudio(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void muteMic(boolean z6) {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.muteMic(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void onExitGroup() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.onExitGroup();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void onRecoveryGroup() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.onRecoveryGroup();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void onSpeaking() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.onSpeaking();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void onStartMic() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.onStartMic();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void onStopMic() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.onStopMic();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void onStopSpeaking() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.onStopSpeaking();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void onTalkieEvent() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.onTalkieEvent();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public boolean preStartMic() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            return tRTCRoomBridgeInterface.preStartMic();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void setVolumeDown() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.setVolumeDown();
        }
    }

    @Override // net.easyconn.carman.bridge.TRTCRoomBridgeInterface
    public void setVolumeRecovery() {
        TRTCRoomBridgeInterface tRTCRoomBridgeInterface = this.mImpl;
        if (tRTCRoomBridgeInterface != null) {
            tRTCRoomBridgeInterface.setVolumeRecovery();
        }
    }
}
