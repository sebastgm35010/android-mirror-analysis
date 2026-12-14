package com.easyconn.epsdk;

import androidx.core.view.MotionEventCompat;
import com.umeng.analytics.pro.q;

/* JADX INFO: loaded from: classes3.dex */
public class EPTypes {
    public static final int EP_ERR_APP_AUTH_FAIL = -6;
    public static final int EP_ERR_APP_AUTH_PENDING = -7;
    public static final int EP_ERR_APP_NOT_STARTED = -5;
    public static final int EP_ERR_AUTH_FAIL = -4;
    public static final int EP_ERR_INVAL_OP = -1;
    public static final int EP_ERR_INVAL_PARAM = -2;
    public static final int EP_ERR_OP_FAIL = -3;
    public static final int EP_ERR_PERMISSION_DENIED = -8;
    public static final int EP_OK = 0;

    public enum EPAudioFormatType {
        EC_AUDIO_FORMAT_U8(0),
        EC_AUDIO_FORMAT_S8(1),
        EC_AUDIO_FORMAT_U16_LE(2),
        EC_AUDIO_FORMAT_S16_LE(3),
        EC_AUDIO_FORMAT_U16_BE(4),
        EC_AUDIO_FORMAT_S16_BE(5),
        EC_AUDIO_FORMAT_U24_LE(6),
        EC_AUDIO_FORMAT_S24_LE(7),
        EC_AUDIO_FORMAT_U24_BE(8),
        EC_AUDIO_FORMAT_S24_BE(9),
        EC_AUDIO_FORMAT_U32_LE(10),
        EC_AUDIO_FORMAT_S32_LE(11),
        EC_AUDIO_FORMAT_U32_BE(12),
        EC_AUDIO_FORMAT_S32_BE(13),
        EC_AUDIO_FROMAT_F32(14);

        private int value;

        EPAudioFormatType(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static class EPAudioInfo {
        public int channel;
        public EPAudioFormatType format;
        public int sampleRate;

        public EPAudioInfo(int i7, int i8, EPAudioFormatType ePAudioFormatType) {
            this.sampleRate = i7;
            this.channel = i8;
            this.format = ePAudioFormatType;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("sampleRate=" + this.sampleRate);
            sb.append(",channel=" + this.channel);
            sb.append(",format=" + this.format);
            return sb.toString();
        }
    }

    public enum EPAudioType {
        EP_AUDIO_TYPE_TTS(1),
        EP_AUDIO_TYPE_VR(2),
        EP_AUDIO_TYPE_TALKIE(4),
        EP_AUDIO_TYPE_MUSIC(8);

        private int value;

        EPAudioType(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum EPBtnCode {
        EP_BTN_TALKIE(4112),
        EP_BTN_TALKIE_GROUP_MUTE(4113),
        EP_BTN_TALKIE_GROUP_CANCEL_MUTE(4114),
        EP_BTN_TALKIE_GROUP_SWITCH_MUTE(4115),
        EP_BTN_NAVIGATION(4128),
        EP_BTN_VOICE_ASSISTANT(4144),
        EP_BTN_MUSIC_PLAY(4160),
        EP_BTN_MUSIC_NEXT(4161),
        EP_BTN_MUSIC_PREVIOUS(4162),
        EP_BTN_MUSIC_PAUSE(4163),
        EP_BTN_MUSIC_STOP(4164),
        EP_BTN_MUSIC_PLAY_PAUSE(4167),
        EP_BTN_VOLUME_UP(4176),
        EP_BTN_VOLUME_DOWN(4177),
        EP_BTN_TOPLEFT(4192),
        EP_BTN_TOPRIGHT(4193),
        EP_BTN_BOTTOMLEFT(4194),
        EP_BTN_BOTTOMRIGHT(4195),
        EP_BTN_MODE(4208),
        EP_BTN_APP_BACK(4224),
        EP_BTN_ENFORCE_LANDSCAPE(4240),
        EP_BTN_CANCEL_LANDSCAPE(4241),
        EP_BTN_ENFORCE_OR_CANCEL_LANDSCAPE(4242),
        EP_BTN_FOCUS_BACKWARD(q.a.f46508l),
        EP_BTN_FOCUS_FORWARD(q.a.f46509m),
        EP_BTN_FOCUS_LEFT(q.a.f46510n),
        EP_BTN_FOCUS_RIGHT(q.a.f46511o),
        EP_BTN_FOCUS_UP(q.a.f46512p),
        EP_BTN_FOCUS_DOWN(q.a.f46513q),
        EP_BTN_FOCUS_ENTER(4359),
        EP_BTN_KEY_PARALLEL_WORLD_MENU(4608),
        EP_BTN_KEY_PARALLEL_WORLD_HOME(4609),
        EP_BTN_KEY_PARALLEL_WORLD_BACK(4610),
        EP_BTN_KEY_TELEPHONY_ANSWER(4864),
        EP_BTN_KEY_TELEPHONY_HANGUP(4865),
        EP_BTN_KEY_TELEPHONY_MUTE(4866);

        private int value;

        EPBtnCode(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum EPBtnEventType {
        EP_BTN_TYPE_UP(0),
        EP_BTN_TYPE_DOWN(1),
        EP_BTN_TYPE_CLICK(2),
        EP_BTN_TYPE_DOUBLE_CLICK(3),
        EP_BTN_TYPE_LONG_PRESS(4);

        private int value;

        EPBtnEventType(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static class EPClientInfo {
        public String ip;
        public String sdkVersion;
        public boolean supportBackDesktop;
        public boolean supportMic;
        public String wakeupWord;

        public EPClientInfo(String str, String str2, String str3, boolean z6, boolean z7) {
            this.ip = str;
            this.sdkVersion = str2;
            this.wakeupWord = str3;
            this.supportMic = z6;
            this.supportBackDesktop = z7;
        }

        public String toString() {
            return "EPClientInfo: ip=" + this.ip + ", sdkVersion=" + this.sdkVersion + ", wakeupWord=" + this.wakeupWord + ", supportMic=" + this.supportMic + ", supportBackDesktop=" + this.supportBackDesktop;
        }
    }

    public static class EPConnectType {
        public static final int EP_CONNECT_TYPE_AOA = 1;
        public static final int EP_CONNECT_TYPE_WIFI = 2;
    }

    public static class EPEasyConnConfig {
        public long flavor;
        public String packageName;

        public EPEasyConnConfig(String str, long j7) {
            this.packageName = str;
            this.flavor = j7;
        }
    }

    public static class EPFTPClientInfo {
        public int speed;
        public String typeFilter;

        public EPFTPClientInfo(int i7, String str) {
            this.speed = i7;
            this.typeFilter = str;
        }

        public String toString() {
            return "EPFTPClientInfo: speed=" + this.speed + ", typeFilter=" + this.typeFilter;
        }
    }

    public static class EPFTPTransportInfo {
        public String file;
        public long fileSize;
        public int progress;
        public int speed;
        public int status;

        public EPFTPTransportInfo(int i7, String str, long j7, int i8, int i9) {
            this.status = i7;
            this.file = str;
            this.fileSize = j7;
            this.progress = i8;
            this.speed = i9;
        }

        public String toString() {
            return "EPFTPTransportInfo: status=" + this.status + ", file=" + this.file + ", fileSize=" + this.fileSize + ", progress=" + this.progress + ", speed=" + this.speed;
        }
    }

    public enum EPFTPTransportStatus {
        EP_FTP_TRANSPORT_STATUS_SUCCESS(0),
        EP_FTP_TRANSPORT_STATUS_FILE_NO_EXSIT(1),
        EP_FTP_TRANSPORT_STATUS_FILE_EXISTS(2),
        EP_FTP_TRANSPORT_STATUS_SPACE_NOT_ENOUGH(3),
        EP_FTP_TRANSPORT_STATUS_PERMISSION_DENIED(4),
        EP_FTP_TRANSPORT_STATUS_TRANSPORT_BUSY(5),
        EP_FTP_TRANSPORT_STATUS_BREAKPOINT_CONTINUATION(6),
        EP_FTP_TRANSPORT_STATUS_FAILED(7),
        EP_FTP_TRANSPORT_STATUS_TRANSFERRING(MotionEventCompat.ACTION_POINTER_INDEX_MASK);

        private int value;

        EPFTPTransportStatus(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum EPLogLevel {
        EP_LOG_LEVEL_ALL(0),
        EP_LOG_LEVEL_DEBUG(1),
        EP_LOG_LEVEL_INFO(2),
        EP_LOG_LEVEL_WARN(3),
        EP_LOG_LEVEL_ERROR(4),
        EP_LOG_LEVEL_FATAL(5),
        EP_LOG_LEVEL_OFF(6);

        private int value;

        EPLogLevel(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static class EPLogModule {
        public static final int EP_LOG_MODULE_JADBD = 2;
        public static final int EP_LOG_MODULE_SDK = 1;
    }

    public static class EPMirrorConfig {
        public int displayId;
        public int height;
        public EPScreenDirection screenDirection;
        public double screenPhysicsHeight;
        public double screenPhysicsWidth;
        public EPVideoView viewConfig;
        public int width;

        public EPMirrorConfig(int i7, int i8, int i9, EPScreenDirection ePScreenDirection, double d7, double d8, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.displayId = i7;
            this.width = i8;
            this.height = i9;
            this.screenDirection = ePScreenDirection;
            EPVideoView ePVideoView = new EPVideoView();
            this.viewConfig = ePVideoView;
            this.screenPhysicsWidth = d7;
            this.screenPhysicsHeight = d8;
            if (i12 != 0 && i13 != 0) {
                EPVideoArea ePVideoArea = ePVideoView.viewArea;
                ePVideoArea.present = true;
                ePVideoArea.originXPixels = i10;
                ePVideoArea.originYPixels = i11;
                ePVideoArea.widthPixels = i12;
                ePVideoArea.heightPixels = i13;
            }
            if (i16 == 0 || i17 == 0) {
                return;
            }
            EPVideoArea ePVideoArea2 = ePVideoView.safeArea;
            ePVideoArea2.present = true;
            ePVideoArea2.originXPixels = i14;
            ePVideoArea2.originYPixels = i15;
            ePVideoArea2.widthPixels = i16;
            ePVideoArea2.heightPixels = i17;
        }

        public String toString() {
            return "displayId=" + this.displayId + " width=" + this.width + ", height=" + this.height + ", screenDirection=" + this.screenDirection + ", viewConfig=" + this.viewConfig + ", screenPhysicsWidth=" + this.screenPhysicsWidth + ", screenPhysicsHeight=" + this.screenPhysicsHeight;
        }
    }

    public static class EPProductType {
        public static final int EP_PRODUCT_TYPE_DEFAULT = 0;
        public static final int EP_PRODUCT_TYPE_REVERSE_ANDROID_AUTO = 2;
        public static final int EP_PRODUCT_TYPE_REVERSE_ANDROID_SYSTEM = 4;
        public static final int EP_PRODUCT_TYPE_REVERSE_CARPLAY = 1;
    }

    public static class EPSDKConfig {
        public String workSpace;
        public int i2cSerialNumber = 0;
        public boolean mdnsServer = false;
        public int productType = 0;
        public String systemName = "";
        public String systemModel = "";
        public String systemVersion = "";
        public String systemBrand = "";
        public long supportConnectType = 0;
        public EPEasyConnConfig easyConnConfig = new EPEasyConnConfig("", 0);
    }

    public enum EPScreenDirection {
        EP_SCREEN_DIRECTION_UNKNOWN(0),
        EP_SCREEN_DIRECTION_HORIZONTAL(1),
        EP_SCREEN_DIRECTION_VERTICAL(2);

        private int value;

        EPScreenDirection(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static class EPTouchEventData {
        public int pointX;
        public int pointY;
        public int slot = 0;
        public int type;

        public EPTouchEventData(int i7, int i8, int i9) {
            this.type = i7;
            this.pointX = i8;
            this.pointY = i9;
        }

        public String toString() {
            return "type=" + this.type + " x=" + this.pointX + ", y=" + this.pointY;
        }
    }

    public enum EPTouchEventType {
        EP_TOUCH_TYPE_UP(0),
        EP_TOUCH_TYPE_DOWN(1),
        EP_TOUCH_TYPE_MOVE(2);

        private int value;

        EPTouchEventType(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static class EPVideoView {
        public EPVideoArea viewArea = new EPVideoArea();
        public EPVideoArea safeArea = new EPVideoArea();

        public String toString() {
            return "viewArea=" + this.viewArea + ", safeArea=" + this.safeArea;
        }
    }

    public static class EPVideoArea {
        public int heightPixels;
        public int originXPixels;
        public int originYPixels;
        public boolean present;
        public int widthPixels;

        public EPVideoArea() {
            this.present = false;
            this.originXPixels = 0;
            this.originYPixels = 0;
            this.widthPixels = 0;
            this.heightPixels = 0;
        }

        public String toString() {
            return "present=" + this.present + ", originXPixels=" + this.originXPixels + ", originYPixels=" + this.originYPixels + ", widthPixels=" + this.widthPixels + ", heightPixels=" + this.heightPixels;
        }

        public EPVideoArea(int i7, int i8, int i9, int i10) {
            this.present = true;
            this.originXPixels = i7;
            this.originYPixels = i8;
            this.widthPixels = i9;
            this.heightPixels = i10;
        }
    }
}
