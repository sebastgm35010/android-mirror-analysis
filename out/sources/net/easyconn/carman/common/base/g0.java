package net.easyconn.carman.common.base;

import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.WindowManager;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.search.result.SearchAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.JNICodec;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.CodecTypeUtil;
import net.easyconn.carman.utils.DisplayMetricsUtil;
import net.easyconn.carman.utils.EcFps;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.RSAUtil;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class g0 extends Thread {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static boolean f54263r0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b f54265b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final AtomicBoolean f54266f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private i f54267g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Protocol.ReqConfigCapture f54268h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Protocol.ReqConfigCaptureExtend f54269i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.f0 f54270j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b0 f54271k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Protocol.ReqBase f54272l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f54273m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f54274n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    final AtomicBoolean f54275o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f54276p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final o0 f54262q0 = o0.z();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Executor f54264s0 = Executors.newSingleThreadExecutor();

    g0(net.easyconn.carman.sdk_communication.b bVar) {
        super("RV-Ctrl");
        this.f54266f0 = new AtomicBoolean(false);
        this.f54275o0 = new AtomicBoolean(false);
        this.f54276p0 = 0;
        this.f54265b = bVar;
        if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().M() == null) {
            bVar.r(11000);
        }
        this.f54271k0 = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();
        this.f54270j0 = net.easyconn.carman.sdk_communication.h0.k(x.a()).o();
    }

    private static int d(int i7, int i8) {
        boolean zU0 = net.easyconn.carman.sdk_communication.h0.k(x.a()).m().u0();
        if (!net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
            return 25;
        }
        if (zU0 && !o0.z().M() && i8 > 0) {
            return i8;
        }
        if (i7 == 0) {
            return i8 > 0 ? i8 : o0.z().v().value();
        }
        return i7;
    }

    private boolean k(Protocol.ReqBase reqBase) {
        int cmdLength = reqBase.getCmdLength();
        byte[] bArr = new byte[cmdLength];
        int iN = this.f54265b.n(bArr, 0, cmdLength);
        if (iN != 0) {
            L.d("MediaCtrlExecute", "read reqConfigCaptureBytes error:" + iN);
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_ERROR_CMD, null);
            return false;
        }
        this.f54269i0 = null;
        o0 o0Var = f54262q0;
        o0Var.A0(false);
        Protocol.ReqConfigCapture reqConfigCapture = new Protocol.ReqConfigCapture(bArr, o0Var.f54567l);
        L.cd("MediaCtrlExecute", "ServerCrtlExecuteThread:cmd " + String.format("0x%04X", Short.valueOf(reqBase.getCmdType())) + " length:0x" + Integer.toHexString(reqBase.getCmdLength()) + " config:" + reqConfigCapture + ",pxc connecting:" + this.f54271k0.n());
        if (TextUtils.isEmpty(reqConfigCapture.getEncryptedHUID()) && !this.f54271k0.n() && BuildConfigBridge.getImpl().support5_0EC()) {
            this.f54271k0.W();
            try {
                o0.z().a0();
                Thread.sleep(300L);
            } catch (InterruptedException unused2) {
            }
            Point deviceVideoSize = reqConfigCapture.getDeviceVideoSize();
            if (deviceVideoSize != null) {
                if (this.f54271k0.y0(OrientationManager.calculateMirrorOrientation(deviceVideoSize.x, deviceVideoSize.y, reqConfigCapture.getDisplayId()), "handleConfigCapture()")) {
                    this.f54265b.p("MediaCtrlExecute", Protocol.RLY_UN_AUTH, "NeedChangeOrientation".getBytes(StandardCharsets.UTF_8));
                    L.d("MediaCtrlExecute", "response NeedChangeOrientation");
                    return true;
                }
            }
            if (SpUtil.getBoolean(x.a(), SPConstant.CLIENT_SETTINGS_SWITCH_INNER_PROJECT_VERIFY, false)) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused3) {
                }
                this.f54265b.p("MediaCtrlExecute", Protocol.RLY_UN_AUTH, "VerifyFail".getBytes(StandardCharsets.UTF_8));
                L.d("MediaCtrlExecute", "response VerifyFail--Empty HUID");
                return true;
            }
            L.e("MediaCtrlExecute", "run with empty HUID!!");
        } else if (!ChannelUtil.isGWM05Channel()) {
            String strDecryptHuid = RSAUtil.decryptHuid(x.a(), reqConfigCapture.getEncryptedHUID());
            int iCheckHUID = ClientVerify.checkHUID(x.a(), strDecryptHuid, strDecryptHuid, "");
            L.d("MediaCtrlExecute", "authPass is:" + iCheckHUID);
            if (iCheckHUID != 1) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused4) {
                }
                this.f54265b.p("MediaCtrlExecute", Protocol.RLY_UN_AUTH, "VerifyFail".getBytes(StandardCharsets.UTF_8));
                return true;
            }
        }
        Protocol.RlyConfigCapture rlyConfigCapture = new Protocol.RlyConfigCapture();
        rlyConfigCapture.setSupportExtendProtocol(reqConfigCapture.getSupportExtendProtocol());
        j jVar = o0.z().f54567l;
        if (jVar != null) {
            net.easyconn.carman.w.n(reqConfigCapture.getDisplayId()).u(jVar);
        }
        Point deviceVideoSize2 = reqConfigCapture.getDeviceVideoSize();
        int i7 = deviceVideoSize2.x;
        int i8 = deviceVideoSize2.y;
        rlyConfigCapture.setCaptureWidth((short) (i7 & (-16)));
        rlyConfigCapture.setCaptureHeight((short) (i8 & (-16)));
        if (reqConfigCapture.getWantEncoder() == 1) {
            rlyConfigCapture.setEncoder(1);
        } else if (reqConfigCapture.getWantEncoder() == 2) {
            rlyConfigCapture.setEncoder(2);
        } else if (reqConfigCapture.getWantEncoder() == 4) {
            rlyConfigCapture.setEncoder(4);
            f54262q0.E0(true);
            CodecTypeUtil.setHardCoded(x.a(), false);
        }
        int codecMode = CodecTypeUtil.getCodecMode(x.a());
        if (codecMode != -1) {
            f54262q0.E0(codecMode == 2);
        } else if ((reqConfigCapture.capScreenMode() & 4) == 4) {
            f54262q0.E0(true);
            CodecTypeUtil.setHardCoded(x.a(), false);
        } else {
            f54262q0.E0(!CodecTypeUtil.isHardCoded(x.a()));
        }
        EcFps ecFps = SpUtil.getEcFps();
        o0 o0Var2 = f54262q0;
        o0Var2.v0(ecFps);
        L.d("MediaCtrlExecute", "settingCodecMode:" + codecMode + ", isUseSoftEncode: " + o0Var2.U() + ", ecFps:" + ecFps);
        int displayId = reqConfigCapture.getDisplayId();
        Integer numP = f1.o(displayId).p();
        int orientation = reqConfigCapture.getOrientation();
        if (numP != null) {
            L.d("MediaCtrlExecute", "oldOrientation: " + numP + ", newOrientation: " + orientation);
            if (numP.intValue() == 0 && orientation == 0) {
                Point pointQ = f1.o(displayId).q();
                boolean z6 = reqConfigCapture.getDeviceWidth() > reqConfigCapture.getDeviceHeight();
                L.d("MediaCtrlExecute", "oldIsLand: " + f54263r0 + ", newIsLand: " + z6);
                L.d("MediaCtrlExecute", "oldSize: " + pointQ + ", newSize: " + deviceVideoSize2);
                if (f54263r0 != z6 || !Objects.equals(pointQ, deviceVideoSize2)) {
                    f1.o(displayId).u(true, true);
                    c0.p(displayId).x(true);
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException unused5) {
                    }
                }
            } else if (numP.intValue() != orientation) {
                f1.o(displayId).u(true, true);
                c0.p(displayId).x(true);
            }
        }
        this.f54268h0 = reqConfigCapture;
        f54262q0.j(reqConfigCapture.getDisplayId(), this);
        L.d("MediaCtrlExecute", "response:" + rlyConfigCapture);
        this.f54265b.p("MediaCtrlExecute", (short) 17, rlyConfigCapture.toByteArray());
        f54263r0 = i7 > i8;
        return true;
    }

    private void l(Protocol.ReqBase reqBase) {
        int cmdLength = reqBase.getCmdLength();
        byte[] bArr = new byte[cmdLength];
        int iN = this.f54265b.n(bArr, 0, cmdLength);
        if (iN != 0) {
            L.d("MediaCtrlExecute", "read reqConfigCaptureBytes error:" + iN);
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_ERROR_CMD, null);
            return;
        }
        this.f54269i0 = new Protocol.ReqConfigCaptureExtend(bArr);
        L.v("MediaCtrlExecute", "ServerCrtlExecuteThread:cmd 0x" + Integer.toHexString(reqBase.getCmdType()) + " length:" + Integer.toHexString(reqBase.getCmdLength()) + " configCaptureExtend:" + this.f54269i0 + ",pxc connecting:" + this.f54271k0.n());
        JSONObject jSONObject = new JSONObject();
        if (this.f54269i0.getViewAreaConfig() != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("state", 0);
                jSONObject.put("viewAreaConfig", jSONObject2);
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }
        try {
            int supportFunction = this.f54269i0.getSupportFunction();
            jSONObject.put("supportFunction", supportFunction);
            f54262q0.A0((supportFunction & 1) == 1);
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        L.d("MediaCtrlExecute", "response: " + jSONObject);
        this.f54265b.p("MediaCtrlExecute", (short) 97, jSONObject.toString().getBytes(StandardCharsets.UTF_8));
    }

    private void m(Protocol.ReqBase reqBase) {
        String str;
        byte[] bArr = new byte[4096];
        if (reqBase.getCmdLength() > 0) {
            this.f54265b.n(bArr, 0, reqBase.getCmdLength());
        }
        String str2 = new String(bArr, 0, (int) reqBase.getCmdLength());
        L.v("MediaCtrlExecute", "ServerCrtlExecuteThread:cmd 0x" + Integer.toHexString(reqBase.getCmdType()) + " length:0x" + Integer.toHexString(reqBase.getCmdLength()) + " cmd=" + str2);
        if ("getprop ro.build.version.release".equalsIgnoreCase(str2)) {
            str = Build.VERSION.SDK_INT + "\u0000";
        } else if ("getprop ro.product.model".equalsIgnoreCase(str2)) {
            str = Build.MODEL + "\u0000";
        } else {
            str = "OK\u0000";
        }
        this.f54265b.p("MediaCtrlExecute", Protocol.RLY_EXECUTE_SHELL, str.getBytes());
    }

    private void n(Protocol.ReqBase reqBase, Protocol.ReqConfigCapture reqConfigCapture) {
        int i7;
        int i8;
        int cmdLength = reqBase.getCmdLength();
        byte[] bArr = new byte[cmdLength];
        int mirrorOrientation = OrientationManager.get().getMirrorOrientation();
        o0 o0Var = f54262q0;
        int iR = o0Var.r();
        if (this.f54271k0.w0()) {
            iR = -1;
        }
        Protocol.ReqConfigCapture reqConfigCapture2 = this.f54268h0;
        if (reqConfigCapture2 != null) {
            int displayId = reqConfigCapture2.getDisplayId();
            if (this.f54271k0.P(displayId) == 3) {
                i8 = displayId;
                i7 = -1;
            } else {
                i8 = displayId;
                i7 = iR;
            }
        } else {
            i7 = iR;
            i8 = 0;
        }
        if (this.f54265b.n(bArr, 0, cmdLength) != 0) {
            L.e("MediaCtrlExecute", "receiveData fail!");
            return;
        }
        p0 p0VarX = o0Var.x(i8);
        if (p0VarX != null) {
            p0VarX.k();
        }
        Protocol.ReqScreenEvent reqScreenEvent = new Protocol.ReqScreenEvent(bArr, 0);
        L.v("MediaCtrlExecute", "handleScreenEvent: controlType:" + i7 + ", mirrorOrientation:" + OrientationManager.formatMirrorOrientation(mirrorOrientation) + ", screenEvent=" + reqScreenEvent);
        if (i7 == 0) {
            if (reqConfigCapture == null) {
                L.e("MediaCtrlExecute", "3.ReqConfigCapture is null!");
                return;
            } else if (!o0Var.k() || o0Var.T()) {
                o0Var.c0(reqConfigCapture, reqScreenEvent, DisplayMetricsUtil.getPhoneDisplaySize(x.a()), mirrorOrientation, i7, i8);
                return;
            } else {
                o0Var.c0(reqConfigCapture, reqScreenEvent, o0Var.E(i8), mirrorOrientation, i7, i8);
                return;
            }
        }
        if (i7 == 1 || i7 == 3) {
            if (this.f54270j0.H() || o0Var.t() != 0) {
                L.d("MediaCtrlExecute", "rv image coving");
                return;
            }
            int rotation = ((WindowManager) x.a().getSystemService("window")).getDefaultDisplay().getRotation();
            int i9 = (rotation == 1 || rotation == 3) ? 1 : 2;
            if (reqConfigCapture != null) {
                o0Var.c0(reqConfigCapture, reqScreenEvent, DisplayMetricsUtil.getPhoneDisplaySize(x.a()), i9, i7, i8);
                return;
            } else {
                L.e("MediaCtrlExecute", "4.ReqConfigCapture is null!");
                return;
            }
        }
        if (i7 == -1) {
            int iR2 = c0.p(i8).r();
            if (iR2 <= 0 || this.f54267g0 == null || !o0Var.P()) {
                return;
            }
            L.d("MediaCtrlExecute", "click bottom tip");
            if (reqScreenEvent.pointY > iR2) {
                o0Var.n();
                return;
            }
            return;
        }
        if (i7 != 2) {
            L.e("MediaCtrlExecute", "controlType:" + i7);
            return;
        }
        if (o0Var.f54567l != null) {
            L.d("MediaCtrlExecute", "inner image coving ," + o0Var.f54567l.y() + "," + o0Var.f54567l.E() + "," + o0Var.t());
        }
    }

    private synchronized int p(boolean z6, Protocol.ReqConfigCapture reqConfigCapture) {
        int i7;
        int orientation;
        int i8;
        int displayId;
        try {
            f54262q0.D0(z6);
            L.d("MediaCtrlExecute", "initImageReader() trueMirror:" + z6 + ", mImageListener:" + this.f54267g0);
            if (z6) {
                if (!(this.f54267g0 instanceof c0)) {
                    z();
                }
            } else if (!BuildConfigBridge.getImpl().isVivo()) {
                i iVar = this.f54267g0;
                if (iVar instanceof f1) {
                    return 113;
                }
                if (iVar != null) {
                    z();
                }
            } else {
                if (this.f54267g0 instanceof p1) {
                    return 113;
                }
                z();
            }
            if (reqConfigCapture != null) {
                Point deviceVideoSize = reqConfigCapture.getDeviceVideoSize();
                i7 = deviceVideoSize.x;
                i8 = deviceVideoSize.y;
                displayId = reqConfigCapture.getDisplayId();
                orientation = reqConfigCapture.getOrientation();
            } else {
                i7 = 0;
                orientation = 0;
                i8 = 0;
                displayId = 0;
            }
            if (i8 != 0 && i7 != 0) {
                L.d("MediaCtrlExecute", "trueMirror: " + z6 + " mImageListener: " + this.f54267g0);
                if (this.f54267g0 == null) {
                    if (z6) {
                        this.f54267g0 = c0.p(displayId);
                    } else if (BuildConfigBridge.getImpl().isVivo()) {
                        this.f54267g0 = p1.i();
                    } else {
                        this.f54267g0 = f1.o(displayId);
                    }
                    this.f54267g0.e(Integer.valueOf(orientation));
                    this.f54267g0.a(new Point(i7, i8));
                    L.d("MediaCtrlExecute", "create new image reader:" + this.f54267g0 + SearchAddress.SEPARATOR + displayId);
                }
                i.a aVarD = this.f54267g0.d();
                L.d("MediaCtrlExecute", "mImageListener:" + this.f54267g0 + ", permission:" + aVarD);
                if (aVarD != i.a.GRANT) {
                    if (aVarD == i.a.CANCEL) {
                        return 32518;
                    }
                    this.f54267g0.requestPermission();
                    if (z6) {
                        return o0.z().l() ? 113 : 32515;
                    }
                    this.f54273m0 = i7 & (-16);
                    this.f54274n0 = i8 & (-16);
                    return 113;
                }
                try {
                    this.f54273m0 = i7 & (-16);
                    this.f54274n0 = i8 & (-16);
                    int iC = this.f54267g0.c();
                    if (iC == 0) {
                        net.easyconn.carman.sdk.f.j().m();
                        return 113;
                    }
                    L.e("MediaCtrlExecute", "initVirtualDisplay " + iC);
                    return 32517;
                } catch (Throwable th) {
                    L.e("MediaCtrlExecute", th);
                    return 32517;
                }
            }
            L.e("MediaCtrlExecute", "deviceHeight =" + i8 + " deviceWidth=" + i7);
            return -1;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s() {
        j jVar = f54262q0.f54567l;
        if (jVar != null) {
            jVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t() {
        j jVar = f54262q0.f54567l;
        if (jVar != null) {
            jVar.K(g1.MEDIA_CODEC_INIT_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(int i7) {
        net.easyconn.carman.w.n(i7).B();
    }

    private void v(Protocol.ReqBase reqBase) {
        short cmdType = reqBase.getCmdType();
        if (cmdType == 16) {
            k(reqBase);
            return;
        }
        if (cmdType == 32) {
            n(reqBase, this.f54268h0);
            return;
        }
        if (cmdType == 48) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
            byteBufferAllocate.putInt(1);
            this.f54265b.p("MediaCtrlExecute", (short) 49, byteBufferAllocate.array());
            return;
        }
        if (cmdType == 64) {
            this.f54265b.p("MediaCtrlExecute", (short) 65, null);
            return;
        }
        if (cmdType == 96) {
            l(reqBase);
            return;
        }
        if (cmdType != 112) {
            if (cmdType == 272) {
                m(reqBase);
                return;
            }
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_UN_SUPPORT, null);
            L.e("MediaCtrlExecute", "not support:0x" + Integer.toHexString(reqBase.getCmdType()));
            return;
        }
        Protocol.ReqConfigCapture reqConfigCapture = this.f54268h0;
        if (reqConfigCapture == null) {
            L.e("MediaCtrlExecute", "ReqConfigCapture is null");
            return;
        }
        o0 o0Var = f54262q0;
        if (!o0Var.U()) {
            net.easyconn.carman.w wVarI = net.easyconn.carman.w.n(this.f54268h0.getDisplayId()).i();
            if (wVarI != null) {
                wVarI.B();
            } else {
                L.d("MediaCtrlExecute", "encoder is null");
            }
        } else if (JNICodec.c(this.f54268h0.getDisplayId())) {
            JNICodec.d(this.f54268h0.getDisplayId());
        }
        if (!o(reqConfigCapture)) {
            L.d("MediaCtrlExecute", "initCodec error!!!!");
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_ERROR_CMD, null);
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.f0
                @Override // java.lang.Runnable
                public final void run() {
                    g0.t();
                }
            });
            return;
        }
        int iJ0 = o0Var.J0(this, reqConfigCapture);
        L.cd("MediaCtrlExecute", "Protocol.REQ_RV_DATA_START " + String.format("0x%04X", Integer.valueOf(iJ0)));
        if (iJ0 == 113) {
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_RV_DATA_START, null);
            Protocol.ReqConfigCapture reqConfigCapture2 = this.f54268h0;
            if (reqConfigCapture2 == null || reqConfigCapture2.getDisplayId() != 0) {
                return;
            }
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.e0
                @Override // java.lang.Runnable
                public final void run() {
                    g0.s();
                }
            });
            return;
        }
        if (iJ0 == 32515) {
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_UN_AUTH, null);
        } else if (iJ0 != 32518) {
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_INIT_FAILED, null);
        } else {
            this.f54265b.p("MediaCtrlExecute", Protocol.RLY_UN_AUTH, "cancel".getBytes());
        }
    }

    int A(boolean z6, Protocol.ReqConfigCapture reqConfigCapture) {
        int iP = p(z6, reqConfigCapture);
        if (iP == 32517) {
            w();
        }
        return iP;
    }

    public int e() {
        return this.f54274n0;
    }

    public int g() {
        return this.f54273m0;
    }

    public Protocol.ReqConfigCapture h() {
        return this.f54268h0;
    }

    public Protocol.ReqConfigCaptureExtend i() {
        return this.f54269i0;
    }

    public int j() {
        return this.f54276p0;
    }

    public synchronized boolean o(Protocol.ReqConfigCapture reqConfigCapture) {
        int iB;
        if (reqConfigCapture == null) {
            return false;
        }
        try {
            if (reqConfigCapture.getWantEncoder() == 2 || reqConfigCapture.getWantEncoder() == 4) {
                Point deviceVideoSize = reqConfigCapture.getDeviceVideoSize();
                int i7 = deviceVideoSize.x;
                int i8 = deviceVideoSize.y;
                int bitRate = reqConfigCapture.getBitRate();
                boolean zUseFixBitrate = reqConfigCapture.useFixBitrate();
                int wantFps = reqConfigCapture.getWantFps();
                o0 o0Var = f54262q0;
                boolean z6 = !o0Var.M() && this.f54271k0.u0();
                j jVar = o0Var.f54567l;
                int iV = (jVar == null || !z6) ? 0 : jVar.v();
                int iD = d(wantFps, iV);
                if (iD < 60 || !(BuildConfigBridge.getImpl().isPipeSdk() || BuildConfigBridge.getImpl().isVivo())) {
                    this.f54276p0 = 0;
                } else {
                    this.f54276p0 = 1;
                }
                net.easyconn.carman.w.n(reqConfigCapture.getDisplayId()).v(iD);
                L.d("MediaCtrlExecute", "initCodec: carFps=" + wantFps + ", outFps=" + iV + ", finalFps=" + iD + ", sInstance.mOutListener:" + o0Var.f54567l);
                if (!o0Var.U() && reqConfigCapture.getWantEncoder() == 2) {
                    int iS = net.easyconn.carman.w.n(reqConfigCapture.getDisplayId()).s(MimeTypes.VIDEO_H264, i7 & (-16), i8 & (-16), bitRate, iD, zUseFixBitrate, o0Var.f54567l);
                    if (iS <= 0) {
                        L.e("MediaCtrlExecute", "initCodec fail!" + iS);
                        if (iS == -3) {
                            if (JNICodec.e()) {
                                o0Var.E0(true);
                                CodecTypeUtil.setHardCoded(x.a(), false);
                            }
                            L.e("MediaCtrlExecute", "switch to soft encoder!");
                        }
                        return false;
                    }
                    L.d("MediaCtrlExecute", "init hard codec with:" + iS);
                } else if (!JNICodec.c(reqConfigCapture.getDisplayId())) {
                    if (bitRate == 0) {
                        bitRate = 3000000;
                    }
                    int i9 = bitRate;
                    if (reqConfigCapture.getWantEncoder() == 2) {
                        int i10 = i7 & (-16);
                        iB = JNICodec.b(2, i10, i8 & (-16), i10, 1, iD, i9, reqConfigCapture.getEncodeThreadCnt(), reqConfigCapture.getDisplayId());
                    } else if (reqConfigCapture.getWantEncoder() == 4) {
                        int i11 = i7 & (-16);
                        iB = JNICodec.b(4, i11, i8 & (-16), i11, 1, iD, i9, reqConfigCapture.getEncodeThreadCnt(), reqConfigCapture.getDisplayId());
                    } else {
                        iB = -1;
                    }
                    L.d("MediaCtrlExecute", "init code " + reqConfigCapture.getWantEncoder() + " encoder:" + iB);
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean q() {
        return this.f54266f0.get();
    }

    public boolean r(net.easyconn.carman.sdk_communication.b bVar) {
        net.easyconn.carman.sdk_communication.b bVar2 = this.f54265b;
        if (bVar2 == null || bVar2.k()) {
            return true;
        }
        return this.f54265b.l(bVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis;
        StringBuilder sb;
        long jCurrentTimeMillis2;
        StringBuilder sb2;
        Protocol.ReqBase reqBase = new Protocol.ReqBase();
        int size = Protocol.ReqBase.size();
        byte[] bArr = new byte[size];
        L.d("MediaCtrlExecute", "run() ---->>>> supportHeartBeat:" + (this.f54271k0.n() && this.f54271k0.b0()) + ", timeout:" + this.f54265b.h());
        try {
            v(this.f54272l0);
            Protocol.ReqConfigCapture reqConfigCapture = this.f54268h0;
            int displayId = reqConfigCapture != null ? reqConfigCapture.getDisplayId() : 0;
            while (true) {
                if (!this.f54266f0.get()) {
                    try {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        int iN = this.f54265b.n(bArr, 0, size);
                        if (iN == -5 || iN == -4 || iN == -3) {
                            L.panic("MediaCtrlExecute", null, displayId + " ServerCtrlExecuteThread status:" + iN);
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                            Protocol.ReqConfigCapture reqConfigCapture2 = this.f54268h0;
                            final int displayId2 = reqConfigCapture2 != null ? reqConfigCapture2.getDisplayId() : 0;
                            f1.o(displayId2).m();
                            this.f54275o0.set(true);
                            w();
                            f54264s0.execute(new Runnable() { // from class: net.easyconn.carman.common.base.d0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g0.u(displayId2);
                                }
                            });
                            JNICodec.d(displayId2);
                            if (this.f54271k0.c0()) {
                                o0 o0Var = f54262q0;
                                o0Var.m("ctrl exit");
                                j jVar = o0Var.f54567l;
                                if (jVar != null) {
                                    jVar.J(displayId2);
                                }
                            }
                            z();
                            this.f54275o0.set(false);
                            sb2 = new StringBuilder();
                            sb2.append("run() finally cost:");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        } else if (iN == -2) {
                            L.d("MediaCtrlExecute", "ServerCtrlExecuteThread SOCKET_TIMEOUT 0, cost:" + (System.currentTimeMillis() - jCurrentTimeMillis3));
                            o0 o0Var2 = f54262q0;
                            j jVar2 = o0Var2.f54567l;
                            if (jVar2 != null) {
                                jVar2.K(g1.TIMEOUT_CONTROL);
                            }
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            Protocol.ReqConfigCapture reqConfigCapture3 = this.f54268h0;
                            final int displayId3 = reqConfigCapture3 != null ? reqConfigCapture3.getDisplayId() : 0;
                            f1.o(displayId3).m();
                            this.f54275o0.set(true);
                            w();
                            f54264s0.execute(new Runnable() { // from class: net.easyconn.carman.common.base.d0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g0.u(displayId3);
                                }
                            });
                            JNICodec.d(displayId3);
                            if (this.f54271k0.c0()) {
                                o0Var2.m("ctrl exit");
                                j jVar3 = o0Var2.f54567l;
                                if (jVar3 != null) {
                                    jVar3.J(displayId3);
                                }
                            }
                            z();
                            this.f54275o0.set(false);
                            sb2 = new StringBuilder();
                            sb2.append("run() finally cost:");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis4);
                        } else if (iN != 0) {
                            L.d("MediaCtrlExecute", "not support status:0x" + Integer.toHexString(iN));
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                            Protocol.ReqConfigCapture reqConfigCapture4 = this.f54268h0;
                            final int displayId4 = reqConfigCapture4 != null ? reqConfigCapture4.getDisplayId() : 0;
                            f1.o(displayId4).m();
                            this.f54275o0.set(true);
                            w();
                            f54264s0.execute(new Runnable() { // from class: net.easyconn.carman.common.base.d0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    g0.u(displayId4);
                                }
                            });
                            JNICodec.d(displayId4);
                            if (this.f54271k0.c0()) {
                                o0 o0Var3 = f54262q0;
                                o0Var3.m("ctrl exit");
                                j jVar4 = o0Var3.f54567l;
                                if (jVar4 != null) {
                                    jVar4.J(displayId4);
                                }
                            }
                            z();
                            this.f54275o0.set(false);
                            sb2 = new StringBuilder();
                            sb2.append("run() finally cost:");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        } else {
                            reqBase.byteArrayToFields(bArr);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("receive <<<<<<<<<<<< ");
                            sb3.append(displayId);
                            sb3.append(" cmd ");
                            sb3.append(String.format("0x%04X", Short.valueOf(reqBase.getCmdType())));
                            sb3.append(" body length:0x");
                            sb3.append(Integer.toHexString(reqBase.getCmdLength()));
                            L.v("MediaCtrlExecute", sb3.toString());
                            v(reqBase);
                        }
                        L.d("MediaCtrlExecute", sb2.toString());
                        return;
                    } catch (Throwable th) {
                        L.panic("MediaCtrlExecute", th, "");
                    }
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                Protocol.ReqConfigCapture reqConfigCapture5 = this.f54268h0;
                final int displayId5 = reqConfigCapture5 != null ? reqConfigCapture5.getDisplayId() : 0;
                f1.o(displayId5).m();
                this.f54275o0.set(true);
                w();
                f54264s0.execute(new Runnable() { // from class: net.easyconn.carman.common.base.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.u(displayId5);
                    }
                });
                JNICodec.d(displayId5);
                if (this.f54271k0.c0()) {
                    o0 o0Var4 = f54262q0;
                    o0Var4.m("ctrl exit");
                    j jVar5 = o0Var4.f54567l;
                    if (jVar5 != null) {
                        jVar5.J(displayId5);
                    }
                }
                z();
                this.f54275o0.set(false);
                sb = new StringBuilder();
                sb.append("run() finally cost:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                String string = sb.toString();
                return;
            }
        } catch (Throwable th2) {
            try {
                L.panic("MediaCtrlExecute", th2, null);
                jCurrentTimeMillis = System.currentTimeMillis();
                Protocol.ReqConfigCapture reqConfigCapture6 = this.f54268h0;
                final int displayId6 = reqConfigCapture6 != null ? reqConfigCapture6.getDisplayId() : 0;
                f1.o(displayId6).m();
                this.f54275o0.set(true);
                w();
                f54264s0.execute(new Runnable() { // from class: net.easyconn.carman.common.base.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.u(displayId6);
                    }
                });
                JNICodec.d(displayId6);
                if (this.f54271k0.c0()) {
                    o0 o0Var5 = f54262q0;
                    o0Var5.m("ctrl exit");
                    j jVar6 = o0Var5.f54567l;
                    if (jVar6 != null) {
                        jVar6.J(displayId6);
                    }
                }
                z();
                this.f54275o0.set(false);
                sb = new StringBuilder();
            } finally {
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                Protocol.ReqConfigCapture reqConfigCapture7 = this.f54268h0;
                final int displayId7 = reqConfigCapture7 != null ? reqConfigCapture7.getDisplayId() : 0;
                f1.o(displayId7).m();
                this.f54275o0.set(true);
                w();
                f54264s0.execute(new Runnable() { // from class: net.easyconn.carman.common.base.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.u(displayId7);
                    }
                });
                JNICodec.d(displayId7);
                if (this.f54271k0.c0()) {
                    o0 o0Var6 = f54262q0;
                    o0Var6.m("ctrl exit");
                    j jVar7 = o0Var6.f54567l;
                    if (jVar7 != null) {
                        jVar7.J(displayId7);
                    }
                }
                z();
                this.f54275o0.set(false);
                L.d("MediaCtrlExecute", "run() finally cost:" + (System.currentTimeMillis() - jCurrentTimeMillis5));
            }
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.f54266f0.set(false);
        super.start();
    }

    @Override // java.lang.Thread
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("name:");
        sb.append(getName());
        sb.append("\nrunning:");
        sb.append(!this.f54266f0.get());
        sb.append("\nsocket:");
        sb.append(this.f54265b);
        sb.append("\n\n");
        return sb.toString();
    }

    public synchronized void w() {
        this.f54266f0.set(true);
        net.easyconn.carman.sdk_communication.b bVar = this.f54265b;
        if (bVar != null) {
            bVar.b();
        }
    }

    public synchronized void x(boolean z6) {
        w();
    }

    public boolean y() {
        Protocol.ReqBase reqBase = new Protocol.ReqBase();
        int size = Protocol.ReqBase.size();
        byte[] bArr = new byte[size];
        try {
            if (this.f54265b.n(bArr, 0, size) != 0) {
                return false;
            }
            reqBase.byteArrayToFields(bArr);
            short cmdLength = reqBase.getCmdLength();
            if (reqBase.getCmdType() != 16 && reqBase.getCmdType() != 48) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("receive <<<<<<<<<<<< first cmd ");
            sb.append(String.format("0x%04X", Short.valueOf(reqBase.getCmdType())));
            sb.append(" body length:0x");
            sb.append(Integer.toHexString(cmdLength));
            L.v("MediaCtrlExecute", sb.toString());
            this.f54272l0 = reqBase;
            return true;
        } catch (Exception e7) {
            L.e("MediaCtrlExecute", e7);
            return false;
        }
    }

    public synchronized void z() {
        try {
            try {
                i iVar = this.f54267g0;
                if (iVar != null) {
                    iVar.release();
                    this.f54267g0 = null;
                }
            } catch (Throwable th) {
                L.e("MediaCtrlExecute", th);
            }
            Protocol.ReqConfigCapture reqConfigCapture = this.f54268h0;
            int displayId = reqConfigCapture != null ? reqConfigCapture.getDisplayId() : 0;
            boolean z6 = !this.f54271k0.n() || displayId > 0;
            L.d("MediaCtrlExecute", Thread.currentThread().getName() + " -> releaseImageReader:" + this.f54267g0 + ",disconnect " + z6);
            if (z6) {
                net.easyconn.carman.sdk.f.j().p();
                f1.o(displayId).u(true, false);
                c0.p(displayId).x(true);
                Protocol.ReqConfigCapture reqConfigCapture2 = this.f54268h0;
                if (reqConfigCapture2 != null) {
                    f54262q0.m0(reqConfigCapture2.getDisplayId());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
