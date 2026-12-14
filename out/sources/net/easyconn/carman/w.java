package net.easyconn.carman;

import android.app.Application;
import android.graphics.Point;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.common.Scopes;
import com.google.maps.android.BuildConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.CodecTypeUtil;
import net.easyconn.carman.utils.HardCodecUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f58401j = "HardCodec";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HashMap f58402k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f58403l = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f58408e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f58410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f58411h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f58404a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58405b = 36;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f58406c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Point f58409f = new Point();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f58412i = new AtomicInteger(0);

    private int F(String str, String str2, int i7, int i8, int i9, int i10, int i11, boolean z6, Map map) {
        String str3;
        long j7;
        MediaFormat mediaFormatCreateVideoFormat;
        String str4 = ",inited:";
        long jCurrentTimeMillis = System.currentTimeMillis();
        Point point = this.f58409f;
        point.x = i9;
        point.y = i10;
        this.f58405b = i7;
        this.f58410g = 1000 / i7;
        if (MimeTypes.VIDEO_H264.equalsIgnoreCase(str2)) {
            mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str2, i9, i10);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str5 = str4;
                    String str6 = (String) entry.getKey();
                    long j8 = jCurrentTimeMillis;
                    Object value = entry.getValue();
                    if (str6 != null && value != null && !"frame-rate".equals(str6)) {
                        if (value instanceof Integer) {
                            mediaFormatCreateVideoFormat.setInteger(str6, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            mediaFormatCreateVideoFormat.setLong(str6, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            mediaFormatCreateVideoFormat.setFloat(str6, ((Float) value).floatValue());
                        } else if (value instanceof ByteBuffer) {
                            mediaFormatCreateVideoFormat.setByteBuffer(str6, (ByteBuffer) value);
                        } else if (value instanceof String) {
                            mediaFormatCreateVideoFormat.setString(str6, (String) value);
                        }
                    }
                    str4 = str5;
                    jCurrentTimeMillis = j8;
                }
                str3 = str4;
                j7 = jCurrentTimeMillis;
            } else {
                str3 = ",inited:";
                j7 = jCurrentTimeMillis;
                if (str.equalsIgnoreCase("OMX.qcom.video.encoder.avc")) {
                    mediaFormatCreateVideoFormat.setLong("repeat-previous-frame-after", 100000L);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-low-latency.enable", 1);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-i-enable", 1);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-p-enable", 1);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-b-enable", 0);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-i", 18);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-p", 18);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-i-min", 18);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-i-max", 22);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-p-min", 18);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-p-max", 22);
                }
                t(mediaFormatCreateVideoFormat);
            }
            if (!mediaFormatCreateVideoFormat.containsKey("bitrate")) {
                mediaFormatCreateVideoFormat.setInteger("bitrate", i11);
            }
            if ((ChannelUtil.isGWM05Channel() || z6 || CodecTypeUtil.useFixBitrate()) && !mediaFormatCreateVideoFormat.containsKey("bitrate-mode")) {
                mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
            }
            mediaFormatCreateVideoFormat.setFloat("frame-rate", i7);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 3);
            mediaFormatCreateVideoFormat.setInteger("color-format", i8);
        } else {
            str3 = ",inited:";
            j7 = jCurrentTimeMillis;
            if (!MimeTypes.VIDEO_MP4V.equalsIgnoreCase(str2)) {
                return -2;
            }
            mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str2, i9, i10);
            mediaFormatCreateVideoFormat.setInteger("color-format", i8);
        }
        try {
            String str7 = f58401j;
            L.d(str7, "ro.hardware:" + Build.HARDWARE + ", inputFormat:" + mediaFormatCreateVideoFormat + ", targetEncoderName:" + f58403l);
            String str8 = f58403l;
            if (str8 != null) {
                this.f58404a = MediaCodec.createByCodecName(str8);
            } else {
                this.f58404a = MediaCodec.createEncoderByType(str2);
            }
            this.f58404a.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.f58404a.start();
            this.f58406c = true;
            L.d(str7, "init codec (" + i9 + "," + i10 + ") ,colorFormat: " + i8 + " cost:" + (System.currentTimeMillis() - j7) + str3 + this.f58406c + ",id:" + this.f58411h);
            return 0;
        } catch (Throwable th) {
            String str9 = str3;
            try {
                k.a(th);
                L.e(f58401j, th, "Using color format " + i8);
                return -3;
            } finally {
                L.d(f58401j, "init codec (" + i9 + "," + i10 + ") ,colorFormat: " + i8 + " cost:" + (System.currentTimeMillis() - j7) + str9 + this.f58406c + ",id:" + this.f58411h);
            }
        }
    }

    private static Integer a(int[] iArr, int i7) {
        for (int i8 : iArr) {
            if (i8 == i7) {
                return Integer.valueOf(i8);
            }
        }
        return null;
    }

    private static int c(int i7) {
        if (i7 == 19) {
            return 3;
        }
        if (i7 != 21) {
            return i7 != 2135033992 ? 0 : 2135033992;
        }
        return 4;
    }

    private int g(MediaCodecInfo mediaCodecInfo, String str) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
        String str2 = f58401j;
        L.d(str2, String.format("bitrateRange:%s, supportedWidths:%s, supportedHeights:%s, widthAlignment:%s, heightAlignment:%s, supportedFrameRates:%s", videoCapabilities.getBitrateRange(), videoCapabilities.getSupportedWidths(), videoCapabilities.getSupportedHeights(), Integer.valueOf(videoCapabilities.getWidthAlignment()), Integer.valueOf(videoCapabilities.getHeightAlignment()), videoCapabilities.getSupportedFrameRates()));
        L.d(str2, "colorFormats:" + Arrays.toString(capabilitiesForType.colorFormats));
        Integer numA = a(capabilitiesForType.colorFormats, 2135033992);
        Integer numA2 = a(capabilitiesForType.colorFormats, 21);
        Integer numA3 = a(capabilitiesForType.colorFormats, 19);
        StringBuilder sb = new StringBuilder();
        sb.append("flexible:");
        sb.append(numA);
        sb.append(", semiPlanar:");
        sb.append(numA2);
        sb.append(", planar:");
        sb.append(numA3);
        sb.append(", sdkInt:");
        int i7 = Build.VERSION.SDK_INT;
        sb.append(i7);
        L.d(str2, sb.toString());
        if (numA != null && i7 >= 28 && !"c2.mtk.avc.encoder".equals(mediaCodecInfo.getName())) {
            return numA.intValue();
        }
        if (numA2 != null) {
            return numA2.intValue();
        }
        if (numA3 != null) {
            return numA3.intValue();
        }
        return -1;
    }

    public static Point k(String str, int i7, int i8) {
        MediaCodecInfo mediaCodecInfoO;
        boolean zIsProjectQualityHigh = SpUtil.isProjectQualityHigh();
        L.d(f58401j, "qualityHigh = " + zIsProjectQualityHigh);
        if (!zIsProjectQualityHigh || (mediaCodecInfoO = o(str)) == null) {
            return new Point(i7, i8);
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfoO.getCapabilitiesForType(str).getVideoCapabilities();
        return new Point(((Integer) videoCapabilities.getSupportedWidths().getUpper()).intValue(), ((Integer) videoCapabilities.getSupportedHeights().getUpper()).intValue());
    }

    public static synchronized w n(int i7) {
        w wVar;
        HashMap map = f58402k;
        wVar = (w) map.get(Integer.valueOf(i7));
        if (wVar == null) {
            wVar = new w();
            wVar.f58411h = i7;
            map.put(Integer.valueOf(i7), wVar);
            L.d(f58401j, "new instance with displayId:" + i7);
        }
        return wVar;
    }

    public static MediaCodecInfo o(String str) {
        return p(str, f58403l);
    }

    public static MediaCodecInfo p(String str, String str2) {
        MediaCodecInfo mediaCodecInfo;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo2 : codecInfos) {
            if (mediaCodecInfo2.isEncoder()) {
                for (String str3 : mediaCodecInfo2.getSupportedTypes()) {
                    if (str3.equals(str)) {
                        arrayList.add(mediaCodecInfo2);
                    }
                }
            }
        }
        MediaCodecInfo mediaCodecInfo3 = null;
        if (str2 == null || str2.length() <= 0) {
            mediaCodecInfo = null;
            break;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                mediaCodecInfo = null;
                break;
            }
            mediaCodecInfo = (MediaCodecInfo) it.next();
        } while (!mediaCodecInfo.getName().equals(str2));
        if (mediaCodecInfo != null) {
            mediaCodecInfo3 = mediaCodecInfo;
        } else if (arrayList.size() > 0) {
            mediaCodecInfo3 = (MediaCodecInfo) arrayList.get(0);
        }
        String str4 = f58401j;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" found Encoder:");
        sb.append(mediaCodecInfo3 != null ? mediaCodecInfo3.getName() : BuildConfig.TRAVIS);
        L.d(str4, sb.toString());
        return mediaCodecInfo3;
    }

    private void t(MediaFormat mediaFormat) {
        int i7;
        Application applicationA = net.easyconn.carman.common.base.x.a();
        boolean z6 = SpUtil.getBoolean(applicationA, "userCodec", false);
        String string = SpUtil.getString(applicationA, "codecProfile", "");
        String string2 = SpUtil.getString(applicationA, "codecProfileLevel", "");
        if (!z6 || TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return;
        }
        int i8 = 1;
        try {
            i7 = Integer.parseInt(string);
        } catch (NumberFormatException e7) {
            L.e("HardCodec", e7);
            i7 = 1;
        }
        try {
            i8 = Integer.parseInt(string2);
        } catch (NumberFormatException e8) {
            L.e("HardCodec", e8);
        }
        mediaFormat.setInteger(Scopes.PROFILE, i7);
        mediaFormat.setInteger(HttpConstants.LEVEL, i8);
        L.d("HardCodec", "user hardCodec: profile = " + i7 + ", profileLevel = " + i8);
    }

    private static void z(String str) {
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            if (mediaCodecInfo.isEncoder()) {
                for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                    if (str2.equals(str)) {
                        L.d(f58401j, "codecName:" + str + ", info:" + mediaCodecInfo.getName());
                    }
                }
            }
        }
    }

    public void A(int i7, int i8, int i9, long j7, int i10) {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return;
        }
        mediaCodec.queueInputBuffer(i7, i8, i9, j7, i10);
    }

    public synchronized void B() {
        this.f58406c = false;
        if (this.f58404a != null) {
            while (this.f58412i.get() > 0) {
                try {
                    String str = f58401j;
                    L.e(str, "wait mUsingCount " + this.f58412i.get());
                    synchronized (str) {
                        try {
                            if (this.f58412i.get() > 0) {
                                str.wait(100L);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
            }
            String str2 = f58401j;
            L.d(str2, "start codec release ");
            try {
                this.f58404a.release();
                L.d(str2, "codec release ,id:" + this.f58411h);
            } catch (Throwable unused) {
            }
            this.f58404a = null;
        }
        Point point = this.f58409f;
        point.y = 0;
        point.x = 0;
    }

    public void C(int i7, boolean z6) {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return;
        }
        mediaCodec.releaseOutputBuffer(i7, z6);
    }

    public void D(int i7) {
        this.f58407d = i7;
    }

    public int E(boolean z6) {
        int iG;
        int iC;
        if (z6 || this.f58406c) {
            return this.f58407d;
        }
        MediaCodecInfo mediaCodecInfoO = o(MimeTypes.VIDEO_H264);
        if (mediaCodecInfoO != null) {
            iG = g(mediaCodecInfoO, MimeTypes.VIDEO_H264);
            iC = c(iG);
        } else {
            iG = 0;
            iC = 0;
        }
        L.d(f58401j, "tryGetColorIndex() colorFormat:" + iG + ", colorIndex:" + iC);
        return iC;
    }

    public void G() {
        if (this.f58412i.get() > 0) {
            this.f58412i.decrementAndGet();
            String str = f58401j;
            synchronized (str) {
                str.notifyAll();
            }
        }
    }

    public void H() {
        int i7 = this.f58412i.get();
        if (i7 > 0) {
            this.f58412i.set(0);
            String str = f58401j;
            L.e(str, "unlockCodecIfLock() count:" + i7);
            synchronized (str) {
                str.notifyAll();
            }
        }
    }

    public void b(net.easyconn.carman.common.base.j1 j1Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j7 = jCurrentTimeMillis - j1Var.f54286b;
        if (j7 > 0) {
            long j8 = this.f58410g;
            if (j7 < j8) {
                long j9 = j8 - j7;
                if (j9 > 0) {
                    try {
                        Thread.sleep(j9);
                    } catch (InterruptedException unused) {
                    }
                }
                j1Var.f54305u = j9;
                j1Var.f54306v = System.currentTimeMillis() - jCurrentTimeMillis;
            }
        }
    }

    public int d(int i7) {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return -1;
        }
        return mediaCodec.dequeueInputBuffer(i7);
    }

    public int e(MediaCodec.BufferInfo bufferInfo, int i7) {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return -1;
        }
        return mediaCodec.dequeueOutputBuffer(bufferInfo, i7);
    }

    public Point f() {
        return this.f58409f;
    }

    public int h() {
        return this.f58407d;
    }

    public w i() {
        if (this.f58406c) {
            return this;
        }
        return null;
    }

    public int j() {
        return this.f58405b;
    }

    public ByteBuffer l(int i7) {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return null;
        }
        return mediaCodec.getInputBuffer(i7);
    }

    public Image m(int i7) {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return null;
        }
        return mediaCodec.getInputImage(i7);
    }

    public ByteBuffer q(int i7) {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return null;
        }
        return mediaCodec.getOutputBuffer(i7);
    }

    public MediaFormat r() {
        MediaCodec mediaCodec;
        if (!this.f58406c || (mediaCodec = this.f58404a) == null) {
            return null;
        }
        return mediaCodec.getOutputFormat();
    }

    public synchronized int s(String str, int i7, int i8, int i9, int i10, boolean z6, net.easyconn.carman.common.base.j jVar) {
        Map<String, Object> mapN;
        try {
            if (this.f58406c) {
                B();
            }
            z(str);
            u(jVar);
            String str2 = f58401j;
            L.d(str2, "initCodec(" + str + ") " + i7 + "x" + i8 + "@" + i10 + "fps@" + i9 + "kbpsuseFixBitrate:" + z6 + " targetEncoderName:" + f58403l);
            MediaCodecInfo mediaCodecInfoO = o(str);
            if (mediaCodecInfoO != null) {
                if (jVar != null) {
                    mapN = jVar.n(mediaCodecInfoO);
                    if (mapN != null) {
                        L.d(str2, "outParams from outer: " + mapN);
                        Object obj = mapN.get(HttpConstants.LEVEL);
                        if (obj instanceof Integer) {
                            HardCodecUtil.setOutLevel(((Integer) obj).intValue());
                        }
                    } else if (HardCodecUtil.getCodecParams() != null) {
                        mapN = HardCodecUtil.getCodecParams();
                        L.d(str2, "outParams from HardCodecUtil: " + mapN);
                    }
                } else {
                    mapN = null;
                }
                Map<String, Object> map = mapN;
                this.f58408e = g(mediaCodecInfoO, str);
                int iF = F(mediaCodecInfoO.getName(), str, i10, this.f58408e, i7, i8, i9, z6, map);
                if (iF != 0) {
                    this.f58408e = 2135033992;
                    iF = F(mediaCodecInfoO.getName(), str, i10, this.f58408e, i7, i8, i9, z6, map);
                }
                if (iF == 0) {
                    this.f58407d = c(this.f58408e);
                } else {
                    this.f58407d = iF;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f58407d;
    }

    public void u(net.easyconn.carman.common.base.j jVar) {
        if (jVar != null) {
            f58403l = jVar.w();
        } else {
            f58403l = null;
        }
    }

    public void v(int i7) {
        this.f58405b = i7;
        this.f58410g = 1000 / i7;
        L.d(f58401j, "intFps:" + i7 + ", FRAME_INTERVAL_MILLIS_TIME:" + this.f58410g);
    }

    public boolean w() {
        return !this.f58406c;
    }

    public boolean x() {
        return this.f58408e == 2135033992;
    }

    public boolean y(String str) {
        if (!this.f58406c) {
            L.e(f58401j, "codec was released");
            return false;
        }
        synchronized (this) {
            this.f58412i.incrementAndGet();
        }
        return true;
    }
}
