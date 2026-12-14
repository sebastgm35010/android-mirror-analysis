package net.easyconn.carman.utils;

import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.logging.type.LogSeverity;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class Protocol {
    public static final int BLANK_SCREEN_CLIENT_TYPE = 1;
    public static final int BYTE_SIZE = 1;
    public static final byte CSM_CODEC_USE_FIX_RATE = 8;
    public static final byte CSM_CODEC_WITH_CPU = 4;
    public static final byte CSM_DEFAULT = 0;
    public static final byte CSM_DISABLE_MULTI_THREAD_CODEC = 2;
    public static final byte CSM_HORIZONTAL_STRETCH_TO_FULL_SCREEN = 1;
    public static final int DEFAULT_DISPLAY_ID = 0;
    public static final String DEFAULT_HOST = "127.0.0.1";
    public static final short H264_CODEC = 2;
    public static final int INT_SIZE = 4;
    public static final byte[] INT_ZERO = new byte[4];
    public static final short JPEG_CODEC = 1;
    public static final short KEYCODE_BACK = 1044;
    public static final short KEYCODE_HOME = 1042;
    public static final short KEYCODE_MENU = 1043;
    public static final int MIRROR_SUPPORT_FUNCTION_MOVIE_MODE = 1;
    public static final short MP4_CODEC = 4;
    public static final short REQ_CONFIGCAPTUREREXTEND = 96;
    public static final short REQ_DISPLAY_SIZE = 768;
    public static final short REQ_EXECUTE_SHELL = 272;
    public static final short REQ_GET_VERSION = 48;
    public static final short REQ_H264_DATA = 130;
    public static final short REQ_HEARTBEAT = 64;
    public static final short REQ_MP4_DATA = 146;
    public static final short REQ_OPERATE_SCREEN = 80;
    public static final short REQ_RV_CONFIG_CAPTURE = 16;
    public static final short REQ_RV_DATA_NEXT = 114;
    public static final short REQ_RV_DATA_START = 112;
    public static final short REQ_SCREEN_EVENT = 32;
    public static final short REQ_START_H264 = 128;
    public static final short REQ_START_MP4 = 144;
    public static final int RET_ERROR = -1;
    public static final short RLY_CANCEL = 32518;
    public static final short RLY_CONFIGCAPTUREREXTEND = 97;
    public static final short RLY_DISPLAY_SIZE = 769;
    public static final short RLY_ERROR_CMD = 32513;
    public static final short RLY_EXECUTE_SHELL = 273;
    public static final int RLY_EXTEND_CONFIG_STATE_NO_SUPPORT = -2;
    public static final int RLY_EXTEND_CONFIG_STATE_OK = 0;
    public static final int RLY_EXTEND_CONFIG_STATE_UNKNOW = -1;
    public static final short RLY_GET_VERSION = 49;
    public static final short RLY_HEARTBEAT = 65;
    public static final short RLY_INIT_FAILED = 32517;
    public static final short RLY_INVALID_CFG = 32516;
    public static final short RLY_OPERATE_SCREEN = 81;
    public static final short RLY_RV_CONFIG_CAPTURE = 17;
    public static final short RLY_RV_DATA_START = 113;
    public static final int RLY_RV_ERROR = -1;
    public static final short RLY_START_H264 = 129;
    public static final short RLY_START_MP4 = 145;
    public static final short RLY_UN_AUTH = 32515;
    public static final short RLY_UN_SUPPORT = 32514;
    public static final int RV_CTRL_PORT = 10711;
    public static final int RV_DATA_PORT = 10710;
    public static final int RV_STATUS_RUNNING = 1;
    public static final int RV_STATUS_STOPPED = 0;
    public static final int RV_STATUS_UPGRADE = 2;
    public static final int SCREEN_ORIENTATION_DEFAULT = 0;
    public static final int SCREEN_ORIENTATION_HORIZONTAL = 1;
    public static final int SCREEN_ORIENTATION_HORIZONTAL_ROUND = 3;
    public static final int SCREEN_ORIENTATION_VERTICAL = 2;
    public static final int SCREEN_ORIENTATION_VERTICAL_ROUND = 4;
    public static final int SHORT_SIZE = 2;
    public static String TAG = "Protocol";
    public static final int TOKEN = 2015;
    public static final int TYPE_JPEG = 0;
    public static final int TYPE_STREAM = 1;
    public static final int TYPE_STREAM_SOFT = 2;
    public static final int VERSION = 2017;

    public static class EIPT {
        public static final short IPT_DOWN = 2;
        public static final short IPT_KEY = 4;
        public static final short IPT_MOVE = 3;
        public static final short IPT_UP = 1;
    }

    public static class RecvWrap {
        public short cmdType = -1;

        @Nullable
        public byte[] data = null;
        public short dataLength;
        public int token;
    }

    public static class ReqConfigCapture {
        private static Map<Byte, Point> mCacheVideoSize = new HashMap();
        private int bitRate;
        private byte capScreenMode;
        private short deviceHeight;
        private short deviceWidth;
        private byte displayId;
        private String encryptedHUID;
        private short maxQuality;
        private short minQuality;
        private byte orientation;
        private short realDeviceHeight;
        private short realDeviceWidth;
        private final float rvScaleRatio;
        private int supportCodec;
        private byte supportExtendProtocol;
        private byte touchMode;
        private byte videoType;
        private int wantEncoder;
        private int wantFps;

        @NonNull
        private final byte[] reserved = new byte[2];
        private int screenShape = 1;

        public ReqConfigCapture(byte[] bArr, net.easyconn.carman.common.base.j jVar) {
            mCacheVideoSize = new HashMap();
            this.rvScaleRatio = f2.b.e().i();
            byteArrayToFields(bArr, jVar);
        }

        private void getCarDisplay(int i7, int i8) {
            float f7 = this.rvScaleRatio;
            short s6 = (short) (i7 * f7);
            this.realDeviceWidth = s6;
            short s7 = (short) (i8 * f7);
            this.realDeviceHeight = s7;
            int i9 = s6 & (-16);
            int i10 = s7 & (-16);
            L.d(Protocol.TAG, String.format("deviceSize(%s,%s) sixteenBitSize(%s,%s)", Short.valueOf(this.deviceWidth), Short.valueOf(this.deviceHeight), Integer.valueOf(i9), Integer.valueOf(i10)));
            short s8 = this.realDeviceWidth;
            if (s8 - i9 > 8) {
                this.realDeviceWidth = (short) (s8 + 15);
            }
            short s9 = this.realDeviceHeight;
            if (s9 - i10 > 8) {
                this.realDeviceHeight = (short) (s9 + 15);
            }
        }

        private void getDisplayRealByScale(net.easyconn.carman.common.base.j jVar, short s6, short s7) {
            if (jVar != null) {
                float fA = jVar.a(s6, s7);
                if (fA != 1.0f) {
                    this.deviceWidth = (short) (s6 * fA);
                    this.deviceHeight = (short) (s7 * fA);
                    L.d(Protocol.TAG, "RV outRvScaleRatio: " + fA + " w: " + ((int) s6) + " h: " + ((int) s7) + " deviceWidth: " + ((int) this.deviceWidth) + " deviceHeight: " + ((int) this.deviceHeight));
                    return;
                }
            }
            this.deviceWidth = s6;
            this.deviceHeight = s7;
        }

        public static int size() {
            return 32;
        }

        @NonNull
        public static Point useAreaCalculate(byte b7, int i7, int i8, boolean z6) {
            Point point;
            double d7 = ((double) i7) / ((double) i8);
            EncodeQuality encodeQualityW = net.easyconn.carman.common.base.o0.z().w();
            if (encodeQualityW == EncodeQuality.HIGH) {
                Point pointK = net.easyconn.carman.w.k(MimeTypes.VIDEO_H264, 1920, 1080);
                if (pointK == null) {
                    pointK = new Point(1920, 1080);
                }
                point = pointK;
            } else {
                point = new Point(encodeQualityW.width(), encodeQualityW.height());
            }
            Point phoneDisplaySize = DisplayMetricsUtil.getPhoneDisplaySize(net.easyconn.carman.common.base.x.a());
            int iMax = Math.max(phoneDisplaySize.x, LogSeverity.EMERGENCY_VALUE);
            int iMax2 = Math.max(phoneDisplaySize.y, 480);
            int iMin = Math.min(point.x, iMax);
            int iMin2 = Math.min(point.y, iMax2);
            int i9 = iMin * iMin2;
            L.d(Protocol.TAG, String.format("useAreaCalculate() videoSize(%s, %s), supportMaxSize:%s, videoMaxSize:(%s, %s), videoRate:%s, phoneSize:%s", Integer.valueOf(i7), Integer.valueOf(i8), point, Integer.valueOf(iMin), Integer.valueOf(iMin2), Double.valueOf(d7), phoneDisplaySize));
            Point point2 = new Point(i7 & (-16), i8 & (-16));
            if (point2.x * point2.y > i9) {
                Point pointK2 = net.easyconn.carman.w.k(MimeTypes.VIDEO_H264, 1920, 1080);
                iMin = pointK2.x;
                iMin2 = pointK2.y;
                int i10 = iMin * iMin2;
                L.d(Protocol.TAG, String.format("useAreaCalculate() supportMaxSize:%s videoMaxSize:(%s, %s)", pointK2, Integer.valueOf(iMin), Integer.valueOf(iMin2)));
                while (true) {
                    int i11 = point2.x;
                    int i12 = point2.y;
                    if (i11 * i12 <= i10) {
                        break;
                    }
                    if (i11 > i12) {
                        int i13 = i11 - 16;
                        point2.x = i13;
                        point2.y = ((int) (((double) i13) / d7)) & (-16);
                    } else {
                        int i14 = i12 - 16;
                        point2.y = i14;
                        point2.x = ((int) (((double) i14) * d7)) & (-16);
                    }
                }
            }
            if (z6) {
                mCacheVideoSize.put(Byte.valueOf(b7), point2);
            }
            L.d(Protocol.TAG, String.format("useAreaCalculate() maxSize(%s,%s) finalSize(%s,%s)", Integer.valueOf(iMin), Integer.valueOf(iMin2), Integer.valueOf(point2.x), Integer.valueOf(point2.y)));
            return point2;
        }

        @NonNull
        private Point useMaxCalculate() {
            short s6 = this.deviceWidth;
            short s7 = this.deviceHeight;
            double d7 = ((double) s6) / ((double) s7);
            Point phoneDisplaySize = DisplayMetricsUtil.getPhoneDisplaySize(net.easyconn.carman.common.base.x.a());
            int iMin = Math.min(1920, phoneDisplaySize.x);
            int iMin2 = Math.min(1080, phoneDisplaySize.y);
            Math.max(iMin, iMin2);
            L.d(Protocol.TAG, String.format("useMaxCalculate() videoSize:(%s, %s), videoMaxSize:(%s, %s), videoRate:%s, phoneSize:%s", Integer.valueOf(s6), Integer.valueOf(s7), Integer.valueOf(iMin), Integer.valueOf(iMin2), Double.valueOf(d7), phoneDisplaySize));
            Point pointK = net.easyconn.carman.w.k(MimeTypes.VIDEO_H264, 1920, 1080);
            int i7 = pointK.x;
            int i8 = pointK.y;
            int iMax = Math.max(i7, i8);
            L.d(Protocol.TAG, String.format("useMaxCalculate() supportMaxSize:%s videoMaxSize:(%s, %s)", pointK, Integer.valueOf(i7), Integer.valueOf(i8)));
            Point point = new Point(s6 & (-16), s7 & (-16));
            int i9 = point.x;
            int i10 = point.y;
            boolean z6 = i9 > i10;
            int iMax2 = Math.max(i9, i10);
            int iMin3 = Math.min(point.x, point.y);
            if (iMax2 > iMax) {
                while (iMax2 > iMax) {
                    iMax2 -= 16;
                }
                double d8 = iMax2;
                iMin3 = ((int) (z6 ? d8 / d7 : d8 * d7)) & (-16);
            }
            Point point2 = z6 ? new Point(iMax2, iMin3) : new Point(iMin3, iMax2);
            mCacheVideoSize.put(Byte.valueOf(this.displayId), point2);
            L.d(Protocol.TAG, String.format("useMaxCalculate() maxSize(%s, %s) finalSize:%s", Integer.valueOf(i7), Integer.valueOf(i8), point2));
            return point2;
        }

        public void byteArrayToFields(byte[] bArr, net.easyconn.carman.common.base.j jVar) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            getCarDisplay(byteBufferOrder.getShort(), byteBufferOrder.getShort());
            getDisplayRealByScale(jVar, this.realDeviceWidth, this.realDeviceHeight);
            net.easyconn.carman.common.base.a2 a2VarA = net.easyconn.carman.common.base.z1.A();
            if (a2VarA instanceof net.easyconn.carman.common.base.z1) {
                ((net.easyconn.carman.common.base.z1) a2VarA).L(this.deviceWidth, this.deviceHeight);
            }
            this.wantFps = byteBufferOrder.getInt();
            int i7 = byteBufferOrder.getInt();
            this.wantEncoder = i7;
            if (i7 == 0) {
                this.wantEncoder = 1;
            }
            this.supportCodec = byteBufferOrder.getInt();
            this.minQuality = byteBufferOrder.getShort();
            this.maxQuality = byteBufferOrder.getShort();
            this.bitRate = byteBufferOrder.getInt();
            if (byteBufferOrder.remaining() >= 8) {
                this.capScreenMode = byteBufferOrder.get();
                this.touchMode = byteBufferOrder.get();
                byte b7 = byteBufferOrder.get();
                this.orientation = b7;
                if (b7 == 3) {
                    this.orientation = (byte) 1;
                    this.screenShape = 2;
                } else if (b7 == 4) {
                    this.orientation = (byte) 2;
                    this.screenShape = 2;
                } else {
                    this.screenShape = 1;
                }
                this.displayId = byteBufferOrder.get();
                this.videoType = byteBufferOrder.get();
                this.supportExtendProtocol = byteBufferOrder.get();
                byteBufferOrder.get(this.reserved);
            }
            if (byteBufferOrder.limit() <= 32) {
                this.encryptedHUID = "";
                return;
            }
            byte[] bArr2 = new byte[byteBufferOrder.limit() - 32];
            byteBufferOrder.get(bArr2);
            this.encryptedHUID = new String(bArr2, StandardCharsets.UTF_8);
        }

        public int capScreenMode() {
            return this.capScreenMode;
        }

        public boolean disableMultiThreadEncode() {
            return (this.capScreenMode & 2) == 2;
        }

        public boolean forceSoftEncode() {
            return (this.capScreenMode & 4) == 4;
        }

        public int getBitRate() {
            int i7 = this.bitRate;
            if (i7 == 0) {
                return 3000000;
            }
            return i7;
        }

        public Point getCacheVideoSize() {
            Point point = mCacheVideoSize.get(Byte.valueOf(this.displayId));
            return (point == null || point.x <= 0 || point.y <= 0) ? getDeviceVideoSize() : point;
        }

        public short getDeviceHeight() {
            return this.deviceHeight;
        }

        @RequiresApi(api = 21)
        public Point getDeviceVideoSize() {
            return "com.oplus.ocar".equals(net.easyconn.carman.common.base.x.a().getPackageName()) ? useMaxCalculate() : useAreaCalculate(this.displayId, this.deviceWidth, this.deviceHeight, true);
        }

        public short getDeviceWidth() {
            return this.deviceWidth;
        }

        public int getDisplayId() {
            return this.displayId;
        }

        public int getEncodeThreadCnt() {
            return disableMultiThreadEncode() ? 1 : 0;
        }

        public String getEncryptedHUID() {
            return this.encryptedHUID;
        }

        public short getMaxQuality() {
            return this.maxQuality;
        }

        public int getOrientation() {
            return this.orientation;
        }

        public int getScreenShape() {
            return this.screenShape;
        }

        public int getSupportCodec() {
            return this.supportCodec;
        }

        public byte getSupportExtendProtocol() {
            return this.supportExtendProtocol;
        }

        @Deprecated(message = "VIDEO_TYPE_")
        public int getVideoType() {
            return this.videoType;
        }

        public int getWantEncoder() {
            return this.wantEncoder;
        }

        public int getWantFps() {
            return this.wantFps;
        }

        public boolean isSupportMiltPoint() {
            return (this.touchMode & 1) == 1;
        }

        @NonNull
        public String toString() {
            return String.format(Locale.ENGLISH, "rvScaleRatio:%s, deviceWidth:%d,deviceHeight:%d,wantFps:%d,wantEncoder:%d,supportCodec:%d,minQuality:%d,maxQuality:%d,bitRate:%d,capScreenMode:%d,getEncryptedHUID:%s,touchMode:%d,orientation:%d,displayId:%d,videoType:%d,supportExtendProtocol:%d", Float.valueOf(this.rvScaleRatio), Short.valueOf(this.deviceWidth), Short.valueOf(this.deviceHeight), Integer.valueOf(this.wantFps), Integer.valueOf(this.wantEncoder), Integer.valueOf(this.supportCodec), Short.valueOf(this.minQuality), Short.valueOf(this.maxQuality), Integer.valueOf(this.bitRate), Byte.valueOf(this.capScreenMode), this.encryptedHUID, Byte.valueOf(this.touchMode), Byte.valueOf(this.orientation), Byte.valueOf(this.displayId), Byte.valueOf(this.videoType), Byte.valueOf(this.supportExtendProtocol));
        }

        public boolean useFixBitrate() {
            return (this.capScreenMode & 8) == 8;
        }
    }

    public static class ReqConfigCaptureExtend {
        private int supportFunction;

        @Nullable
        private ViewAreaConfig viewAreaConfig;

        public ReqConfigCaptureExtend(@NonNull byte[] bArr) {
            this.supportFunction = 0;
            try {
                String str = new String(bArr, 0, bArr.length, StandardCharsets.UTF_8);
                L.d(Protocol.TAG, "ReqConfigCaptureExtend str:" + str);
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("viewAreaConfig");
                if (jSONObjectOptJSONObject != null) {
                    ViewAreaConfig viewAreaConfig = new ViewAreaConfig();
                    this.viewAreaConfig = viewAreaConfig;
                    viewAreaConfig.initArea = jSONObjectOptJSONObject.optInt("initArea");
                    this.viewAreaConfig.viewCount = jSONObjectOptJSONObject.optInt("viewCount");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("viewAreas");
                    if (jSONArrayOptJSONArray != null) {
                        this.viewAreaConfig.viewAreas = new ArrayList(jSONArrayOptJSONArray.length());
                        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i7);
                            if (jSONObjectOptJSONObject2 != null) {
                                this.viewAreaConfig.viewAreas.add(ViewArea.convert(jSONObjectOptJSONObject2));
                            }
                        }
                    }
                    this.viewAreaConfig.setScreenPhysicsSize(ViewArea.convertPhysicSize(jSONObject.optJSONObject("screenPhysicsSize")));
                    this.viewAreaConfig.initDisplayArea();
                }
                this.supportFunction = jSONObject.optInt("supportFunction");
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }

        public int getSupportFunction() {
            return this.supportFunction;
        }

        @Nullable
        public ViewAreaConfig getViewAreaConfig() {
            return this.viewAreaConfig;
        }

        public String toString() {
            return "ReqConfigCaptureExtend{viewAreaConfig=" + this.viewAreaConfig + ", supportFunction=" + this.supportFunction + '}';
        }
    }

    public static class ReqScreenEvent {
        public short eventType;
        public short keyValue;
        public short pointX;
        public short pointY;
        public short slot;
        public long timeSpan;

        public ReqScreenEvent() {
        }

        public static int size() {
            return 10;
        }

        @NonNull
        public byte[] toByteArray() {
            byte[] bArr = new byte[size()];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.putShort(this.eventType);
            byteBufferOrder.putShort(this.pointX);
            byteBufferOrder.putShort(this.pointY);
            byteBufferOrder.putShort(this.slot);
            byteBufferOrder.putShort(this.keyValue);
            return bArr;
        }

        @NonNull
        public String toString() {
            return String.format("{type:%s (x:%s,y:%s) slot:%s value:0x%04X,timespan:%s}", Short.valueOf(this.eventType), Short.valueOf(this.pointX), Short.valueOf(this.pointY), Short.valueOf(this.slot), Short.valueOf(this.keyValue), Long.valueOf(this.timeSpan));
        }

        public ReqScreenEvent(@Nullable byte[] bArr, int i7) {
            if (bArr == null || bArr.length - i7 < size()) {
                L.e(Protocol.TAG, "error !! size not enough!");
                return;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i7, bArr.length - i7);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            this.eventType = byteBufferWrap.getShort();
            this.pointX = byteBufferWrap.getShort();
            this.pointY = byteBufferWrap.getShort();
            this.slot = byteBufferWrap.getShort();
            this.keyValue = byteBufferWrap.getShort();
            if (byteBufferWrap.remaining() >= 8) {
                this.timeSpan = byteBufferWrap.getLong();
            }
        }
    }

    public static class RlyConfigCapture {
        private int mEncoder = 0;
        private short captureWidth = 0;
        private short captureHeight = 0;
        private byte supportExtendProtocol = 0;

        private int size() {
            return this.supportExtendProtocol != 0 ? 9 : 8;
        }

        public void setCaptureHeight(short s6) {
            this.captureHeight = s6;
        }

        public void setCaptureWidth(short s6) {
            this.captureWidth = s6;
        }

        public void setEncoder(int i7) {
            this.mEncoder = i7;
        }

        public void setSupportExtendProtocol(byte b7) {
            this.supportExtendProtocol = b7;
        }

        @NonNull
        public byte[] toByteArray() {
            byte[] bArr = new byte[size()];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferWrap.putInt(this.mEncoder);
            byteBufferWrap.putShort(this.captureWidth);
            byteBufferWrap.putShort(this.captureHeight);
            byte b7 = this.supportExtendProtocol;
            if (b7 != 0) {
                byteBufferWrap.put(b7);
            }
            return bArr;
        }

        public String toString() {
            return String.format(Locale.ENGLISH, "width:%d,height,%d,encoder:%d,supportExtendProtocol:%d", Short.valueOf(this.captureWidth), Short.valueOf(this.captureHeight), Integer.valueOf(this.mEncoder), Byte.valueOf(this.supportExtendProtocol));
        }
    }

    public static class ScreenPhysicsSize {
        private float physHeight;
        private float physWidth;

        public float getPhysHeight() {
            return this.physHeight;
        }

        public float getPhysWidth() {
            return this.physWidth;
        }

        public void setPhysHeight(float f7) {
            this.physHeight = f7;
        }

        public void setPhysWidth(float f7) {
            this.physWidth = f7;
        }

        @NonNull
        public String toString() {
            return "ScreenPhysicsSize{physWidth=" + this.physWidth + ", physHeight=" + this.physHeight + '}';
        }
    }

    public static class Version {
        private int version = 0;

        public int getVersion() {
            return this.version;
        }

        public static int getVersion(byte[] bArr) {
            return ByteUtils.getInt(bArr);
        }
    }

    public static class ViewArea {
        private int height;
        private int index;
        private int originX;
        private int originY;
        private ViewArea safeArea;
        private int width;

        @NonNull
        static ViewArea convert(@NonNull JSONObject jSONObject) {
            ViewArea viewArea = new ViewArea();
            viewArea.index = jSONObject.optInt("index");
            viewArea.originX = jSONObject.optInt("originX");
            viewArea.originY = jSONObject.optInt("originY");
            viewArea.width = jSONObject.optInt("width");
            viewArea.height = jSONObject.optInt("height");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("safeArea");
            if (jSONObjectOptJSONObject != null) {
                viewArea.safeArea = convert(jSONObjectOptJSONObject);
            }
            return viewArea;
        }

        static ScreenPhysicsSize convertPhysicSize(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            ScreenPhysicsSize screenPhysicsSize = new ScreenPhysicsSize();
            String strOptString = jSONObject.optString("physWidth");
            String strOptString2 = jSONObject.optString("physHeight");
            screenPhysicsSize.physWidth = TextUtils.isEmpty(strOptString) ? Float.NaN : Float.parseFloat(strOptString);
            screenPhysicsSize.physHeight = TextUtils.isEmpty(strOptString2) ? Float.NaN : Float.parseFloat(strOptString2);
            return screenPhysicsSize;
        }

        public int getHeight() {
            return this.height;
        }

        public int getIndex() {
            return this.index;
        }

        public int getOriginX() {
            return this.originX;
        }

        public int getOriginY() {
            return this.originY;
        }

        public ViewArea getSafeArea() {
            return this.safeArea;
        }

        public int getWidth() {
            return this.width;
        }

        public void setHeight(int i7) {
            this.height = i7;
        }

        public void setIndex(int i7) {
            this.index = i7;
        }

        public void setOriginX(int i7) {
            this.originX = i7;
        }

        public void setOriginY(int i7) {
            this.originY = i7;
        }

        public void setSafeArea(ViewArea viewArea) {
            this.safeArea = viewArea;
        }

        public void setWidth(int i7) {
            this.width = i7;
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("ViewArea{index=");
            sb.append(this.index);
            sb.append(", originX=");
            sb.append(this.originX);
            sb.append(", originY=");
            sb.append(this.originY);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", safeArea=");
            ViewArea viewArea = this.safeArea;
            sb.append(viewArea == null ? com.google.maps.android.BuildConfig.TRAVIS : viewArea.toString());
            sb.append('}');
            return sb.toString();
        }
    }

    public static class ViewAreaConfig {
        private int circleShowHudWidth;
        private int circleTopHudMargin;
        private int commonCrossEnlargeHeight;
        private int commonHudHeight;
        private int commonHudWidth;
        private int commonMarginBottom;
        private int commonMarginENd;
        private int commonMarginStart;
        private int commonMarginTop;
        private int commonRoadNameMaxWidth;
        private int commonServerAreaHeight;
        private int disPlayHeight;
        private int disPlayWidth;

        @Nullable
        private Rect displayRect;
        private int initArea;
        private int mirrorFeature = 0;
        private ViewArea safeArea;
        private ScreenPhysicsSize screenPhysicsSize;
        private List<ViewArea> viewAreas;
        private int viewCount;

        /* JADX INFO: Access modifiers changed from: private */
        public void initDisplayArea() {
            List<ViewArea> list = this.viewAreas;
            if (list == null || list.size() <= 0) {
                return;
            }
            ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
            ViewArea viewArea = this.viewAreas.get(0);
            if (viewArea != null) {
                Rect rect = new Rect();
                this.displayRect = rect;
                rect.left = viewArea.originX;
                this.displayRect.top = viewArea.originY;
                int i7 = viewArea.width;
                int i8 = viewArea.height;
                if (reqConfigCaptureA != null) {
                    i7 = viewArea.width > reqConfigCaptureA.deviceWidth ? reqConfigCaptureA.deviceWidth : viewArea.width;
                    i8 = viewArea.height > reqConfigCaptureA.deviceHeight ? reqConfigCaptureA.deviceHeight : viewArea.height;
                }
                this.displayRect.right = viewArea.originX + i7;
                this.displayRect.bottom = viewArea.originY + i8;
                L.d(Protocol.TAG, "viewArea = " + GsonUtils.toJson(viewArea));
                float f7 = (((float) viewArea.width) * 1.0f) / ((float) viewArea.height);
                this.disPlayWidth = viewArea.width;
                this.disPlayHeight = viewArea.height;
                this.safeArea = viewArea.safeArea;
                if (OrientationManager.isScreenCircle() || !calShowNorMode(this.screenPhysicsSize, this.mirrorFeature, this.safeArea)) {
                    L.d(Protocol.TAG, "initDisplayArea: isScreenCircle");
                    setSimpleParams(viewArea, f7, this.screenPhysicsSize);
                } else {
                    ViewArea viewArea2 = this.safeArea;
                    if (viewArea2 == null) {
                        L.d(Protocol.TAG, "initDisplayArea: safeArea == null");
                        int i9 = viewArea.height;
                        float f8 = i9;
                        this.commonHudHeight = (int) (0.4f * f8);
                        int iDp2PixelSize = DimenUtil.dp2PixelSize(net.easyconn.carman.common.base.x.a(), 5.0f);
                        int i10 = this.commonHudHeight;
                        this.commonCrossEnlargeHeight = i10;
                        int i11 = iDp2PixelSize * 2;
                        if ((i10 * 2) + i11 > i9) {
                            this.commonCrossEnlargeHeight = (i9 - i10) - i11;
                        }
                        int i12 = (int) (f8 * 0.3f);
                        this.commonServerAreaHeight = i12;
                        if ((i12 * 2) + i11 > i9) {
                            this.commonServerAreaHeight = (i9 - i12) - i11;
                            return;
                        }
                        return;
                    }
                    this.commonHudHeight = (int) (viewArea2.height * 0.4f);
                    this.commonMarginTop = this.safeArea.originY;
                    this.commonMarginENd = (viewArea.width - this.safeArea.width) - this.safeArea.originX;
                    this.commonMarginStart = this.safeArea.originX;
                    this.commonMarginBottom = (viewArea.height - this.safeArea.height) - this.safeArea.originY;
                    int iDp2PixelSize2 = DimenUtil.dp2PixelSize(net.easyconn.carman.common.base.x.a(), 5.0f);
                    int i13 = this.commonHudHeight;
                    this.commonCrossEnlargeHeight = i13;
                    int i14 = iDp2PixelSize2 * 2;
                    if ((i13 * 2) + i14 > this.safeArea.height) {
                        this.commonCrossEnlargeHeight = (this.safeArea.height - this.commonHudHeight) - i14;
                    }
                    int i15 = (int) (this.safeArea.height * 0.3f);
                    this.commonServerAreaHeight = i15;
                    if ((i15 * 2) + i14 > this.safeArea.height) {
                        this.commonServerAreaHeight = (this.safeArea.height - this.commonServerAreaHeight) - i14;
                    }
                }
                L.d(Protocol.TAG, "initDisplayArea disPlayWidth = " + this.disPlayWidth + ", constraintLayoutWith = " + this.circleShowHudWidth + ", marginTop = " + this.circleTopHudMargin + ", ratio = " + f7);
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0095  */
        private void setSimpleParams(ViewArea viewArea, float f7, ScreenPhysicsSize screenPhysicsSize) {
            int i7;
            int i8;
            float f8;
            L.ps(Protocol.TAG, "setSimpleParams: ");
            if (viewArea == null) {
                L.e(Protocol.TAG, "setSimpleParams: viewArea = null");
                return;
            }
            ViewArea viewArea2 = viewArea.safeArea;
            this.safeArea = viewArea2;
            if (viewArea2 == null) {
                i7 = (int) (viewArea.width * 0.8f);
                i8 = viewArea.height;
            } else {
                i7 = viewArea2.width;
                int i9 = this.safeArea.height;
                this.commonMarginTop = this.safeArea.originY;
                this.commonMarginENd = (viewArea.width - this.safeArea.width) - this.safeArea.originX;
                this.commonMarginStart = this.safeArea.originX;
                this.commonMarginBottom = (viewArea.height - this.safeArea.height) - this.safeArea.originY;
                i8 = i9;
            }
            if (screenPhysicsSize == null || screenPhysicsSize.physWidth <= 0.0f) {
                f8 = 0.95f;
            } else {
                float f9 = this.disPlayWidth / screenPhysicsSize.physWidth;
                float f10 = i7;
                float f11 = (f9 * 8.0f) / 160.0f;
                if (0.025f * f10 < f11) {
                    f8 = 1.0f - ((f11 * 2.0f) / f10);
                } else {
                    f8 = 0.95f;
                }
            }
            this.circleShowHudWidth = (int) (i7 * f8);
            int i10 = (int) (i8 * 0.03f);
            this.circleTopHudMargin = i10;
            ViewArea viewArea3 = this.safeArea;
            if (viewArea3 != null) {
                this.circleTopHudMargin = i10 + viewArea3.originY;
            }
        }

        public boolean calShowNorMode(ScreenPhysicsSize screenPhysicsSize, int i7, ViewArea viewArea) {
            String str = Protocol.TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("calShowNorMode: screenPhysicsSize = ");
            sb.append(screenPhysicsSize != null ? screenPhysicsSize.toString() : null);
            sb.append(" mirrorFeature = ");
            sb.append(i7);
            sb.append(" safeArea = ");
            sb.append(viewArea);
            L.d(str, sb.toString());
            if (screenPhysicsSize == null) {
                L.d(Protocol.TAG, "calShowNorMode: 没有屏幕尺寸参数 默认普通布局  screenPhysicsSize == null");
                return true;
            }
            if (viewArea == null) {
                L.d(Protocol.TAG, "calShowNorMode: 没有安全区域 默认普通布局 safeArea == null");
                return true;
            }
            if (screenPhysicsSize.physWidth == 0.0f || screenPhysicsSize.physHeight == 0.0f) {
                L.d(Protocol.TAG, "calShowNorMode:没有屏幕screenPhysicsSize 当作普通布局 screenPhysicsSize.physWidth == 0 || screenPhysicsSize.physHeight == 0");
                return true;
            }
            if (i7 == 2) {
                L.d(Protocol.TAG, "calShowNorMode: 仪表配置简易模式  mirrorFeature == MIRROR_FEATURE_HUD_ELEMENT_SIMPLE");
                return false;
            }
            if (i7 == 1) {
                L.d(Protocol.TAG, "calShowNorMode: 仪表配置普通模式  mirrorFeature == MIRROR_FEATURE_HUD_ELEMENT_NORMAL");
                return true;
            }
            double dSqrt = Math.sqrt(Math.pow(viewArea.width, 2.0d) + Math.pow(viewArea.height, 2.0d)) / ((double) (this.disPlayWidth / screenPhysicsSize.physWidth));
            L.d(Protocol.TAG, "calShowNorMode: 计算仪表尺寸 safeAreaSize  = " + dSqrt + "  大于4.5是普通模式");
            return dSqrt > 4.5d;
        }

        public int getCommonCrossEnlargeHeight() {
            return this.commonCrossEnlargeHeight;
        }

        public int getCommonHudHeight() {
            return this.commonHudHeight;
        }

        public int getCommonHudWidth() {
            return this.commonHudWidth;
        }

        public int getCommonMarginBottom() {
            return this.commonMarginBottom;
        }

        public int getCommonMarginENd() {
            return this.commonMarginENd;
        }

        public int getCommonMarginStart() {
            return this.commonMarginStart;
        }

        public int getCommonMarginTop() {
            return this.commonMarginTop;
        }

        public int getCommonRoadNameMaxWidth() {
            return this.commonRoadNameMaxWidth;
        }

        public int getCommonServerAreaHeight() {
            return this.commonServerAreaHeight;
        }

        public int getDisPlayHeight() {
            return this.disPlayHeight;
        }

        public int getDisPlayWidth() {
            return this.disPlayWidth;
        }

        @Nullable
        public Rect getDisplayRect() {
            return this.displayRect;
        }

        public int getInitArea() {
            return this.initArea;
        }

        public int getMirrorFeature() {
            return this.mirrorFeature;
        }

        public ViewArea getSafeArea() {
            return this.safeArea;
        }

        public ScreenPhysicsSize getScreenPhysicsSize() {
            return this.screenPhysicsSize;
        }

        public int getShowHudWidth() {
            return this.circleShowHudWidth;
        }

        public int getTopHudMargin() {
            return this.circleTopHudMargin;
        }

        public List<ViewArea> getViewAreas() {
            return this.viewAreas;
        }

        public int getViewCount() {
            return this.viewCount;
        }

        public void setInitArea(int i7) {
            this.initArea = i7;
        }

        public void setMirrorFeature(int i7) {
            this.mirrorFeature = i7;
        }

        public void setScreenPhysicsSize(ScreenPhysicsSize screenPhysicsSize) {
            this.screenPhysicsSize = screenPhysicsSize;
        }

        public void setViewAreas(List<ViewArea> list) {
            this.viewAreas = list;
        }

        public void setViewCount(int i7) {
            this.viewCount = i7;
        }
    }

    public static class ReqBase {
        private final ByteBuffer mByteBuffer;
        private byte[] mExtData;
        private final byte[] mRealByteBuffer;

        public ReqBase() {
            byte[] bArr = new byte[8];
            this.mRealByteBuffer = bArr;
            this.mByteBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        }

        public static int size() {
            return 8;
        }

        public void byteArrayToFields(@NonNull byte[] bArr) {
            if (bArr.length == 8) {
                System.arraycopy(bArr, 0, this.mRealByteBuffer, 0, 8);
            }
        }

        public int getAckFrames() {
            byte[] bArr = this.mExtData;
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            return bArr[1];
        }

        public short getCmdLength() {
            return this.mByteBuffer.getShort(2);
        }

        public int getCmdToken() {
            return this.mByteBuffer.getInt(4);
        }

        public short getCmdType() {
            return this.mByteBuffer.getShort(0);
        }

        public int getDisplayId() {
            byte[] bArr = this.mExtData;
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            return bArr[0];
        }

        public byte[] getExtData() {
            return this.mExtData;
        }

        public void setCmdLength(short s6) {
            this.mByteBuffer.putShort(2, s6);
        }

        public void setCmdToken(int i7) {
            this.mByteBuffer.putInt(4, i7);
        }

        public void setCmdType(short s6) {
            this.mByteBuffer.putShort(0, s6);
        }

        public void setExtData(byte[] bArr) {
            this.mExtData = bArr;
        }

        @NonNull
        public byte[] toByteArray() {
            return this.mRealByteBuffer;
        }

        public ReqBase(@NonNull byte[] bArr) {
            byte[] bArr2 = new byte[8];
            this.mRealByteBuffer = bArr2;
            this.mByteBuffer = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
            byteArrayToFields(bArr);
        }
    }
}
