package net.easyconn.carman.sdk_communication.C2P;

import a2.g;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.PlaybackException;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.spotify.android.appremote.api.ContentApi;
import f2.a;
import f2.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.a2;
import net.easyconn.carman.common.base.h;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.sdk_communication.n;
import net.easyconn.carman.sdk_communication.q;
import net.easyconn.carman.sdk_communication.t0;
import net.easyconn.carman.sdk_communication.w0;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ProjectConfigUtil;
import net.easyconn.carman.utils.PxcUtils;
import net.easyconn.carman.utils.RSAUtil;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class ECP_C2P_CLIENT_INFO extends t0 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f56849m0 = "ECP_C2P_CLIENT_INFO";
    private String A;
    private String B;
    private String C;
    private int D;
    private boolean E;
    private String F;
    private String G;
    private String H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private int Y;
    private int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f56850a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f56851b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f56852c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Integer f56853d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private String f56854e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f56855f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f56856g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f56857h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f56858h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f56859i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f56860i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f56861j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f56862j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f56863k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f56864k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f56865l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int[] f56866l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f56867m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f56868n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f56869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f56870p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f56871q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f56872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f56873s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f56874t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f56875u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f56876v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f56877w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f56878x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f56879y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f56880z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScreenShape {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScreenType {
    }

    public ECP_C2P_CLIENT_INFO(q qVar) {
        super(qVar);
        this.f56869o = 2;
        this.f56870p = 1;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = false;
        this.P = true;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = -1;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.f56855f0 = false;
        this.f56856g0 = false;
        this.f56858h0 = false;
        this.f56860i0 = false;
        this.f56862j0 = -1;
        this.f56864k0 = -1;
        this.f56866l0 = null;
    }

    public static String A(Context context) {
        InputStream inputStreamOpen;
        long jAvailable;
        if (Build.SUPPORTED_ABIS[0].startsWith("x86")) {
            return "";
        }
        File file = new File(FileStorageManager.getRvDir(), "pxc_rv.zip");
        try {
            inputStreamOpen = context.getResources().getAssets().open("pxc_rv.zip");
            try {
                jAvailable = inputStreamOpen.available();
            } catch (IOException e7) {
                e = e7;
                L.e(f56849m0, e);
                jAvailable = 0;
                file = null;
            }
        } catch (IOException e8) {
            e = e8;
            inputStreamOpen = null;
        }
        if (file != null && !file.exists() && !file.mkdirs()) {
            return null;
        }
        if (inputStreamOpen != null && file != null && file.length() != jAvailable) {
            L.e(f56849m0, "extract assert to " + file.getAbsoluteFile());
            if (file.delete()) {
                try {
                    o(inputStreamOpen, new FileOutputStream(file, false));
                } catch (IOException e9) {
                    L.e(f56849m0, e9);
                }
            }
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    private boolean g0() {
        return (this.f56851b0 & 32768) == 32768;
    }

    private static h i(int i7) {
        if (i7 == 0) {
            return h.STANDARD;
        }
        if (i7 == 1) {
            return h.DA;
        }
        if (i7 == 2) {
            return h.LIGHT_VEHICLE_ENGINE;
        }
        if (i7 == 3) {
            return h.NI;
        }
        if (i7 == 4) {
            return h.TWICC;
        }
        return i7 == 5 ? h.FWNCC : h.STANDARD;
    }

    public static void i0(File file, String str, boolean z6) throws Throwable {
        if (str == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file, z6);
                    if (z6) {
                        try {
                            fileOutputStream2.write("##divider##".getBytes());
                        } catch (Exception e7) {
                            e = e7;
                            fileOutputStream = fileOutputStream2;
                            L.e(f56849m0, e);
                            if (fileOutputStream == null) {
                                return;
                            } else {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    fileOutputStream2.write(str.getBytes());
                    fileOutputStream2.close();
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused2) {
        }
    }

    private static boolean j(Integer num, String str) {
        String str2 = f56849m0;
        L.d(str2, "checkFlavor flavorInt: " + num + " channel: " + str);
        if (num == null || num.intValue() == Integer.MIN_VALUE || BuildConfigBridge.getImpl().isVivo() || BuildConfigBridge.getImpl().isPipeSdk() || BuildConfigBridge.getImpl().isMotoTool()) {
            return true;
        }
        String strI = a.i();
        if (strI.length() == 0) {
            L.e(str2, "checkFlavor packageName is null");
            return false;
        }
        L.cd(str2, String.format("checkFlavor() packageName:%s with flavor:0x%s", strI, Integer.toHexString(num.intValue())));
        if ("net.easyconn.carman.qr".equals(strI)) {
            return true;
        }
        if (BuildConfigBridge.getImpl().isSdk()) {
            if (net.easyconn.carman.common.a.f54093d.contains(strI)) {
                return true;
            }
            if (BuildConfigBridge.getImpl().verifyFlavorByServer()) {
                L.d(str2, "verifyFlavorByServer");
                return BuildConfigBridge.getImpl().verifyFlavor(num, str);
            }
        } else if (b.e().q()) {
            return true;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 16) {
            return "net.easyconn.carman.gwm".equalsIgnoreCase(strI);
        }
        if (iIntValue == 17) {
            return "com.oraev.superora".equalsIgnoreCase(strI);
        }
        if (iIntValue == 65585) {
            return "cfmoto.ridesync".equalsIgnoreCase(strI);
        }
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                if ("com.cmcciot.lifanmoto".equalsIgnoreCase(strI)) {
                    return true;
                }
                return ("com.qianjiang.ranyoumotorcycle".equalsIgnoreCase(strI) && (ContentApi.ContentType.DEFAULT.equals(str) || "34803".equals(str))) || "net.easyconn.carman.neutral".equalsIgnoreCase(strI) || "net.easyconn.carman.hzsc".equalsIgnoreCase(strI);
            }
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        switch (iIntValue) {
                            case 19:
                                return "net.easycon.carman.xiaoruipai".equalsIgnoreCase(strI);
                            case 20:
                                return "com.carbit.android.edrivelight".equalsIgnoreCase(strI);
                            case 21:
                                return "net.easyconn.carman.neutral.dlna".equalsIgnoreCase(strI);
                            default:
                                switch (iIntValue) {
                                    case 48:
                                        if ("net.easyconn.motofun.wws".equalsIgnoreCase(strI) && (TextUtils.equals(str, "66660005") || TextUtils.equals(str, "66660002") || TextUtils.equals(str, "66660008") || TextUtils.equals(str, "66660011") || TextUtils.equals(str, "66660014"))) {
                                            return true;
                                        }
                                        return "net.easyconn.carman.motofun".equalsIgnoreCase(strI);
                                    case 49:
                                        return "net.easyconn.motofun.wws".equalsIgnoreCase(strI);
                                    case 50:
                                        if ("com.qianjiang.ranyoumotorcycle".equalsIgnoreCase(strI) && (ContentApi.ContentType.DEFAULT.equals(str) || "9975".equals(str))) {
                                            return true;
                                        }
                                        return "net.easyconn.carman.easyride".equalsIgnoreCase(strI);
                                    case 51:
                                        return "net.easyconn.easyride.wws".equalsIgnoreCase(strI);
                                    case 52:
                                        return "net.easyconn.carman.guangyang".equalsIgnoreCase(strI);
                                    default:
                                        switch (iIntValue) {
                                            case 65536:
                                                return "com.lxt.cfmoto".equalsIgnoreCase(strI) || "com.lxt.cfmoto.dev".equalsIgnoreCase(strI);
                                            case 65537:
                                                return "com.cfmoto".equalsIgnoreCase(strI) || "com.cfmoto.dev".equalsIgnoreCase(strI);
                                            case 65538:
                                                return "com.cmcciot.lifanmoto".equalsIgnoreCase(strI);
                                            case 65539:
                                                return "com.qianjiang.ranyoumotorcycle".equalsIgnoreCase(strI);
                                            case InputDeviceCompat.SOURCE_TRACKBALL /* 65540 */:
                                                return "com.cfmoto.cfmotointernational".equalsIgnoreCase(strI) || "cfmoto.ridesync".equalsIgnoreCase(strI);
                                            case 65541:
                                                return "com.cfmoto.zeeho".equalsIgnoreCase(strI);
                                            case 65542:
                                                return "com.caigetuxun.app.gugu".equalsIgnoreCase(strI);
                                            case 65543:
                                                return "cn.com.changan.cvim".equalsIgnoreCase(strI);
                                            case 65544:
                                                return "com.navinfo.gw".equalsIgnoreCase(strI);
                                            case 65545:
                                                return "com.lifan.pfmoto".equalsIgnoreCase(strI);
                                            case 65546:
                                                return "com.gwm.motorcycle".equalsIgnoreCase(strI);
                                            case 65547:
                                                return "com.haojin.liebian".equalsIgnoreCase(strI);
                                            case 65548:
                                                return "com.saicmaxus.maxuslife".equalsIgnoreCase(strI);
                                            case 65549:
                                                return "com.jac.superapp.jhpk".equalsIgnoreCase(strI);
                                            case 65550:
                                                return "com.yadea.smartmotoen".equalsIgnoreCase(strI);
                                            case 65551:
                                                return "com.baicorv.yueyequan_link".equalsIgnoreCase(strI);
                                            case 65552:
                                                return "com.bjev.arcfox".equalsIgnoreCase(strI);
                                            case 65553:
                                                return "com.segway.orv".equalsIgnoreCase(strI);
                                            case 65554:
                                                return "com.jczy.cyclone".equalsIgnoreCase(strI);
                                            case 65555:
                                                return "com.zhiche.kovemoto".equalsIgnoreCase(strI);
                                            case 65556:
                                                return "com.jczy.senlan".equalsIgnoreCase(strI);
                                            case 65557:
                                                return "com.bitech.automotive.teslarear".equalsIgnoreCase(strI);
                                            case 65558:
                                                return "com.tayo.msbox".equalsIgnoreCase(strI);
                                            case 65559:
                                                return "com.sunao.qm.qm_android".equalsIgnoreCase(strI);
                                            case 65560:
                                                return "com.jac.superapp.rfswc".equalsIgnoreCase(strI);
                                            case 65561:
                                                return "tayo.com.ZontesIntelligence".equalsIgnoreCase(strI);
                                            default:
                                                switch (iIntValue) {
                                                    case 65568:
                                                        return "com.gac.nioapp".equalsIgnoreCase(strI) || "com.gac.nioapp.pre".equalsIgnoreCase(strI) || "com.gac.nioapp.test".equalsIgnoreCase(strI) || "com.gac.nioapp.dev".equalsIgnoreCase(strI);
                                                    case 65569:
                                                        return "com.benda.motor".equalsIgnoreCase(strI);
                                                    case 65570:
                                                        return "com.txj.sqzx".equalsIgnoreCase(strI);
                                                    default:
                                                        return false;
                                                }
                                        }
                                }
                        }
                    }
                }
            }
            return "net.easyconn.carman.wws".equalsIgnoreCase(strI);
        }
        return "net.easyconn.carman".equalsIgnoreCase(strI);
    }

    private int j0() {
        if (this.f56853d0.intValue() == Integer.MIN_VALUE) {
            return l0();
        }
        if (BuildConfigBridge.getImpl().isVivo()) {
            return l0();
        }
        if (!BuildConfigBridge.getImpl().isPipeSdk()) {
            return j(this.f56853d0, this.f56876v) ? l0() : k0();
        }
        ProjectConfigUtil.ConfigStatus configStatusRequestConfig = ProjectConfigUtil.getInstance().requestConfig(this.f56876v, this.f56853d0.intValue());
        L.cd(f56849m0, "mChannel:" + this.f56876v + ", mFlavor:" + this.f56853d0 + ", status:" + configStatusRequestConfig);
        if (configStatusRequestConfig == ProjectConfigUtil.ConfigStatus.ALLOW) {
            return l0();
        }
        if (configStatusRequestConfig == ProjectConfigUtil.ConfigStatus.REFUSE) {
            return k0();
        }
        return -2147483643;
    }

    public static boolean k(String str, String str2) {
        L.d(f56849m0, "checkFlavor() flavorStr: " + str + " channel: " + str2);
        if (str != null && str.length() > 0) {
            try {
                Integer numValueOf = Integer.valueOf(Integer.parseInt(str));
                if (str2 == null || str2.length() <= 0) {
                    str2 = ContentApi.ContentType.DEFAULT;
                }
                return j(numValueOf, str2);
            } catch (NumberFormatException e7) {
                e7.printStackTrace();
            }
        }
        return true;
    }

    private int k0() {
        L.cd(f56849m0, "verifyFlavorFailure: ");
        this.f57083g.n0(this.f56876v, this.f56853d0.intValue());
        try {
            Thread.sleep(1000L);
            return -2147483642;
        } catch (InterruptedException e7) {
            e7.printStackTrace();
            return -2147483642;
        }
    }

    public static boolean l(String str) {
        ArrayList<NetworkInterface> list;
        String[] strArrSplit = str.split("\\.");
        try {
            list = Collections.list(NetworkInterface.getNetworkInterfaces());
        } catch (SocketException e7) {
            L.e(f56849m0, "checkIsP2pAddress " + e7);
            list = null;
        }
        if (list == null) {
            return false;
        }
        for (NetworkInterface networkInterface : list) {
            String displayName = networkInterface.getDisplayName();
            if (displayName != null && !displayName.isEmpty()) {
                for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress() && (inetAddress instanceof Inet4Address) && !displayName.startsWith("oem") && !displayName.startsWith("nm_") && !displayName.startsWith("qcom_") && !displayName.startsWith("dummy") && !displayName.startsWith("lo") && !displayName.startsWith("ifb") && !displayName.startsWith("sit") && !displayName.startsWith("usb") && !displayName.startsWith("tunl") && !displayName.startsWith("bond") && !displayName.startsWith("ccmni") && !displayName.contains("rmnet")) {
                        String[] strArrSplit2 = inetAddress.getHostAddress().split("\\.");
                        L.d(f56849m0, "checkIsP2pAddress: ip1" + Arrays.asList(strArrSplit2) + " ip2" + Arrays.asList(strArrSplit) + " interfaceName:" + displayName);
                        if (TextUtils.equals(strArrSplit2[0], strArrSplit[0]) && TextUtils.equals(strArrSplit2[1], strArrSplit[1]) && TextUtils.equals(strArrSplit2[2], strArrSplit[2])) {
                            return displayName.contains("p2p");
                        }
                    }
                }
            }
        }
        return false;
    }

    private int l0() {
        L.cd(f56849m0, "verifyFlavorSuccess: ");
        a2 a2VarA = z1.A();
        if (a2VarA instanceof z1) {
            ((z1) a2VarA).J(g0(), v(0), this.f56871q == 1);
        }
        int iW = this.f57083g.w(this);
        if (iW == 0) {
            ChannelUtil.initLinkChannel(this.f57081e, t());
            SpUtil.put(this.f57081e, "support_ota", Boolean.valueOf(T()));
            SpUtil.put(this.f57081e, "sp_flavor", this.f56853d0);
            SpUtil.put(this.f57081e, "transportType", Integer.valueOf(this.D));
            SpUtil.setCarHuid(this.f57081e, this.f56874t);
            b0 b0VarM = h0.k(this.f57081e).m();
            b0VarM.F0(this);
            b0VarM.W();
            SpUtil.putSupportFunction(this.f56851b0);
            this.f57083g.D(this);
            h0.k(this.f57081e).s(1);
            PxcUtils.saveRemoteAddress(h0.k(x.a()).m().k(), this.D);
        }
        return iW;
    }

    private static void o(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int i7 = inputStream.read(bArr);
            if (i7 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i7);
            }
        }
    }

    public int B() {
        return this.f56870p;
    }

    public int C() {
        return this.f56871q;
    }

    public int D() {
        return this.T;
    }

    public int E() {
        return this.f56864k0;
    }

    public int F() {
        return this.Z;
    }

    public int G() {
        return this.f56869o;
    }

    public int H() {
        return this.D;
    }

    public String I() {
        return this.f56865l;
    }

    public boolean J() {
        return this.f56853d0.intValue() == 0 || this.f56853d0.intValue() == 1 || this.f56853d0.intValue() == 2 || this.f56853d0.intValue() == 4 || this.f56853d0.intValue() == 3;
    }

    public boolean K() {
        return this.f56853d0.intValue() == 3;
    }

    public boolean L() {
        return this.I;
    }

    public boolean M() {
        return (this.f56851b0 & 16) == 16;
    }

    public boolean N() {
        return (this.f56851b0 & 8) == 8;
    }

    public boolean O() {
        return (this.f56851b0 & 1) == 1;
    }

    public boolean P() {
        return (this.f56851b0 & 524288) == 524288;
    }

    public boolean Q() {
        return this.E;
    }

    public boolean R() {
        return this.K && (this.L || BuildConfigBridge.getImpl().isStand()) && this.M;
    }

    public boolean S() {
        return (this.f56851b0 & 2048) == 2048;
    }

    public boolean T() {
        return this.Q;
    }

    public boolean U() {
        return (this.f56851b0 & 1024) == 1024;
    }

    public boolean V() {
        return this.K;
    }

    public boolean W() {
        return this.P;
    }

    public boolean X() {
        if (o0.z().k()) {
            return false;
        }
        return (this.L || BuildConfigBridge.getImpl().isStand()) && this.K;
    }

    public boolean Y() {
        return (this.f56851b0 & 16777216) == 16777216;
    }

    public boolean Z() {
        int i7 = this.D;
        return i7 == 2 || i7 == 6;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 65552;
    }

    public boolean a0() {
        return this.O;
    }

    public void b0(Map map) throws Throwable {
        try {
            Method declaredMethod = g.class.getDeclaredMethod("n", String.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(n.b(), this.f56876v, Boolean.valueOf(U()));
        } catch (Exception e7) {
            L.e(f56849m0, e7);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pxcVersion", "1.0.2");
            jSONObject.put("phoneUUID", a.g(this.f57081e));
            jSONObject.put("phoneBrand", Build.BRAND);
            jSONObject.put("phoneModel", Build.MODEL);
            jSONObject.put("phoneOsVersion", Integer.toString(Build.VERSION.SDK_INT));
            jSONObject.put("phoneOs", a.f());
            jSONObject.put(WiseOpenHianalyticsData.UNION_PACKAGE, a.i());
            jSONObject.put("versionCode", a.c());
            jSONObject.put("token", 0);
            jSONObject.put("pubkey", RSAUtil.getPublicKey(this.f57081e));
            jSONObject.put("encryptedHUID", RSAUtil.encryptHUID(this.f57081e, this.f56874t));
            jSONObject.put("bluetoothName", BluetoothUtil.getBlueToothAdapterName());
            jSONObject.put("supportH264IFrame", true);
            if (map != null && !map.containsKey("supportFunction")) {
                jSONObject.put("supportFunction", this.f56851b0);
            }
            jSONObject.put("appVersionFingerPrint", a.a(this.f57081e));
            if (this.D == 0) {
                jSONObject.put("rvPath", A(this.f57081e));
            }
            int i7 = SpUtil.getInt(x.a(), "client_settings_switch_adb-switch", -1);
            if (i7 == 0 || i7 == 1) {
                jSONObject.put("haveSysScreenInSetting", i7 == 1);
            }
            if (map != null && map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (str != null && str.length() > 0 && value != null) {
                        jSONObject.put(str, value);
                    }
                }
            }
        } catch (JSONException e8) {
            L.e(f56849m0, e8);
        }
        this.f57080d.j(jSONObject.toString().getBytes());
        L.d(f56849m0, "reply:" + jSONObject);
        File file = new File(this.f57081e.getDir("my-bins", 0).getAbsolutePath() + "/net_easyconn_update_5.0.json");
        if (TextUtils.isEmpty(this.C)) {
            if (file.exists()) {
                file.delete();
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("version_code", this.C);
            jSONObject2.put("version_name", this.B);
            jSONObject2.put("package_name", this.A);
            jSONObject2.put("channel", this.f56876v);
            i0(file, jSONObject2.toString(), false);
        } catch (JSONException e9) {
            e9.printStackTrace();
        }
    }

    public boolean c0() {
        return this.R;
    }

    public boolean d0() {
        return this.S;
    }

    public boolean e0() {
        return (this.f56851b0 & 16384) == 16384;
    }

    public boolean f0() {
        return this.X;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        JSONArray jSONArrayOptJSONArray;
        InetAddress inetAddressK;
        if (this.f57079c.c() != null && this.f57079c.d() > 0) {
            this.f56867m = new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        }
        String str = this.f56867m;
        if (str == null || str.length() <= 0) {
            this.f56854e0 = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(this.f56867m);
                String str2 = f56849m0;
                L.cd(str2, "JSONDATA:" + jSONObject);
                this.f56857h = jSONObject.optString("sdkVersion");
                this.f56861j = jSONObject.optString("licenseId");
                this.f56859i = jSONObject.optString("pxcVersion");
                this.f56863k = jSONObject.optString("key");
                this.f56865l = jSONObject.optString("uuid");
                this.f56868n = jSONObject.optBoolean("supportMic");
                this.f56872r = jSONObject.optInt("dpi");
                if (jSONObject.has("enableDPI")) {
                    this.f56873s = jSONObject.optBoolean("enableDPI");
                }
                this.f56874t = jSONObject.optString(BaseCoverLayout.ADD_COVER_FROM_HUID);
                this.f56875u = jSONObject.optString("HUName");
                this.f56876v = jSONObject.optString("channel");
                this.f56877w = jSONObject.optString("carBrand");
                this.f56878x = jSONObject.optString("carModel");
                this.f56879y = jSONObject.optString("carConfig");
                this.f56880z = jSONObject.optInt("appCheckLicense");
                this.f56871q = jSONObject.has("screenType") ? jSONObject.optInt("screenType") : 1;
                if ("13934".equals(this.f56876v)) {
                    this.f56871q = 2;
                    this.f56870p = 1;
                } else if (this.f56871q == 3) {
                    this.f56871q = 1;
                    this.f56870p = 2;
                } else if (this.f56870p == 4) {
                    this.f56871q = 2;
                    this.f56870p = 2;
                } else {
                    this.f56870p = 1;
                }
                this.A = jSONObject.optString("package_name");
                this.C = jSONObject.optString("version_code");
                this.B = jSONObject.optString("version_name");
                int iOptInt = jSONObject.optInt("transportType");
                this.D = iOptInt;
                if (iOptInt == 2 && (inetAddressK = h0.k(this.f57081e).m().k()) != null && !TextUtils.isEmpty(inetAddressK.getHostAddress())) {
                    if (l(inetAddressK.getHostAddress())) {
                        this.D = 6;
                    }
                    L.d(str2, "mTransportType:" + this.D);
                }
                this.f56853d0 = Integer.valueOf(jSONObject.getInt("flavor"));
                this.I = jSONObject.optBoolean("supportBTCall");
                jSONObject.optBoolean("naviStatus");
                this.F = jSONObject.optString("btAddress");
                this.G = jSONObject.optString("btName");
                this.H = jSONObject.optString("btPin");
                if (jSONObject.has("supportScreenMirroring")) {
                    this.K = jSONObject.optBoolean("supportScreenMirroring");
                } else {
                    this.K = true;
                }
                if (jSONObject.has("supportThirdPartyApp")) {
                    this.L = jSONObject.optBoolean("supportThirdPartyApp");
                } else {
                    this.L = true;
                }
                if (jSONObject.has("supportLandscapeAdaptive")) {
                    this.M = jSONObject.optBoolean("supportLandscapeAdaptive");
                } else {
                    this.M = true;
                }
                if (jSONObject.has("disableVR")) {
                    this.V = jSONObject.optBoolean("disableVR");
                } else {
                    this.V = false;
                }
                if (jSONObject.has("supportRVForAdb")) {
                    this.N = jSONObject.optBoolean("supportRVForAdb");
                } else {
                    this.N = true;
                }
                if (jSONObject.has("supportBTSetting")) {
                    this.O = jSONObject.optBoolean("supportBTSetting");
                } else {
                    this.O = false;
                }
                if (jSONObject.has("supportScreenTouch")) {
                    this.P = jSONObject.optBoolean("supportScreenTouch");
                } else {
                    this.P = true;
                }
                if (jSONObject.has("supportOTAUpdate")) {
                    this.Q = jSONObject.optBoolean("supportOTAUpdate");
                } else {
                    this.Q = false;
                }
                if (jSONObject.has("mirrorMode")) {
                    this.Y = jSONObject.optInt("mirrorMode");
                } else {
                    this.Y = 0;
                }
                if (jSONObject.has("supportConnect")) {
                    this.Z = jSONObject.optInt("supportConnect");
                } else {
                    this.Z = b0.N();
                }
                if (jSONObject.has("supportHID")) {
                    this.E = jSONObject.optBoolean("supportHID");
                } else {
                    this.E = false;
                }
                if (jSONObject.has("supportBackDesktop")) {
                    this.R = jSONObject.optBoolean("supportBackDesktop");
                } else {
                    this.R = false;
                }
                if (jSONObject.has("supportBackDesktopNew")) {
                    this.S = jSONObject.optBoolean("supportBackDesktopNew");
                } else {
                    this.S = false;
                }
                if (jSONObject.has("socketTimeoutPeriodWifi")) {
                    this.T = jSONObject.optInt("socketTimeoutPeriodWifi", -1);
                } else {
                    this.T = -1;
                }
                if (jSONObject.has("disablePageInRVMap")) {
                    this.U = jSONObject.optInt("disablePageInRVMap", 0);
                } else {
                    this.U = 0;
                }
                if (jSONObject.has("bluetoothPolicy")) {
                    this.f56850a0 = jSONObject.optInt("bluetoothPolicy");
                } else {
                    this.f56850a0 = 0;
                }
                if (jSONObject.has("supportFunction")) {
                    this.f56851b0 = jSONObject.optInt("supportFunction");
                } else {
                    this.f56851b0 = b0.O();
                }
                if (jSONObject.has("carMicSupportFeature")) {
                    this.f56852c0 = jSONObject.optInt("carMicSupportFeature");
                } else {
                    this.f56852c0 = 0;
                }
                if (!jSONObject.has("productTypeExtend") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("productTypeExtend")) == null || jSONArrayOptJSONArray.length() == 0) {
                    this.f56866l0 = null;
                } else {
                    this.f56866l0 = new int[jSONArrayOptJSONArray.length()];
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                        this.f56866l0[i7] = jSONArrayOptJSONArray.optInt(i7);
                    }
                }
                if (this.f56866l0 == null) {
                    if (jSONObject.has("productType")) {
                        this.f56862j0 = jSONObject.optInt("productType");
                    } else {
                        this.f56862j0 = -1;
                    }
                }
                if ((this.Z & 8) == 8) {
                    L.i(f56849m0, "support wifi direct");
                    SpUtil.put(this.f57081e, "wifi_direct_support", Boolean.TRUE);
                }
                if (jSONObject.has("wakeupWord")) {
                    this.f56854e0 = jSONObject.optString("wakeupWord");
                } else {
                    this.f56854e0 = null;
                }
                if (jSONObject.has("supportTalkie")) {
                    this.J = jSONObject.optBoolean("supportTalkie");
                } else {
                    this.J = true;
                }
                if (jSONObject.has("supportSpeechEngine")) {
                    this.f56869o = jSONObject.optInt("supportSpeechEngine");
                } else {
                    this.f56869o = 2;
                }
                if (this.f56869o == 2002) {
                    if (TextUtils.equals(this.f56876v, ChannelUtil.XF06)) {
                        L.d(f56849m0, "XF06 support ECP_SPEECH_ENGINE_IFY_PRO");
                    } else {
                        this.f56869o = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
                    }
                }
                if (jSONObject.has("supportSyncCorrectTime")) {
                    this.W = jSONObject.optBoolean("supportSyncCorrectTime");
                } else {
                    this.W = false;
                }
                if (jSONObject.has("supportDownloadScreenEvt")) {
                    this.X = jSONObject.optBoolean("supportDownloadScreenEvt");
                } else {
                    this.X = false;
                }
                if (jSONObject.has("supportPhoneSignal")) {
                    this.f56855f0 = jSONObject.optBoolean("supportPhoneSignal");
                } else {
                    this.f56855f0 = false;
                }
                if (jSONObject.has("disableShowCallInfo")) {
                    this.f56856g0 = jSONObject.optBoolean("disableShowCallInfo");
                } else {
                    this.f56856g0 = false;
                }
                if (jSONObject.has("enableSockServerAuth")) {
                    this.f56858h0 = jSONObject.optBoolean("enableSockServerAuth");
                } else {
                    this.f56858h0 = false;
                }
                if (jSONObject.has("supportMirrorOverlayTouch")) {
                    this.f56860i0 = jSONObject.optBoolean("supportMirrorOverlayTouch");
                } else {
                    this.f56860i0 = false;
                }
                if (jSONObject.has("steeringMode")) {
                    this.f56864k0 = jSONObject.optInt("steeringMode");
                } else {
                    this.f56864k0 = -1;
                }
            } catch (JSONException e7) {
                L.e(f56849m0, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        w0.g(K(), t());
        return j0();
    }

    public h h() {
        int[] iArr = this.f56866l0;
        if (iArr != null && iArr.length != 0) {
            return i(iArr[0]);
        }
        if (this.f56862j0 == -1) {
            String strT = t();
            if ("18303".equalsIgnoreCase(strT) || "21304".equalsIgnoreCase(strT) || !W() || y() == 1) {
                this.f56862j0 = 3;
            } else {
                this.f56862j0 = 0;
            }
        }
        return i(this.f56862j0);
    }

    public boolean h0() {
        return this.W;
    }

    public boolean m() {
        return n(this.f56859i, "1.0.2");
    }

    public boolean n(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            if (strArrSplit.length == 3 && strArrSplit2.length == 3) {
                for (int i7 = 0; i7 < 3; i7++) {
                    if (Integer.parseInt(strArrSplit[i7]) > Integer.parseInt(strArrSplit2[i7])) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean p() {
        return this.f56873s;
    }

    public boolean q() {
        return this.f56858h0;
    }

    public String r() {
        return this.F;
    }

    public int s() {
        return this.f56850a0;
    }

    public String t() {
        return this.f56876v;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + "\n" + this.f56867m;
    }

    public int u() {
        return this.f56872r;
    }

    public int v(int i7) {
        if (i7 == 1) {
            return 3;
        }
        int[] iArr = this.f56866l0;
        return (iArr == null || i7 < 0 || i7 >= iArr.length) ? this.f56862j0 : iArr[i7];
    }

    public String w() {
        return this.f56874t;
    }

    public String x() {
        return this.f56875u;
    }

    public int y() {
        return this.Y;
    }

    public String z() {
        return this.f56859i;
    }
}
