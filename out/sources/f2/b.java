package f2;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import net.easyconn.carman.JAdbd;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.Base64Encoder;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private static final String A = Base64Encoder.decode("FUWkT/r10/5K4TxdJY0mJzrL");
    private static final String B = Base64Encoder.decode("ryOoW/5k2YnBU4LL");
    private static final Runnable C = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static b f47444z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f47446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f47447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f47448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f47449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f47450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f47451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f47452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f47453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f47454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f47455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f47456l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f47459o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f47460p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f47461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f47462r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f47463s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f47464t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f47465u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f47466v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f47467w;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f47457m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f47458n = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final LinkedHashSet f47468x = new LinkedHashSet();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final HashMap f47469y = new HashMap();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
            if (b.s()) {
                L.e("DebugManager", "exit !");
                System.exit(0);
                return;
            }
            String packageName = x.a().getPackageName();
            try {
                runningAppProcesses = ((ActivityManager) x.a().getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses();
            } catch (Throwable unused) {
                runningAppProcesses = null;
            }
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.processName.startsWith(packageName) && !runningAppProcessInfo.processName.equals(packageName) && !VM2Bridge.getImpl().isVM2ClientAppProcess(runningAppProcessInfo.processName) && JAdbd.checkself(runningAppProcessInfo.pid)) {
                        L.e("DebugManager", "kill " + runningAppProcessInfo.pid);
                        Process.killProcess(runningAppProcessInfo.pid);
                    }
                }
            }
            j.i().g(b.C, 1000);
        }
    }

    private b() {
        ApplicationInfo applicationInfo;
        this.f47456l = false;
        this.f47466v = true;
        this.f47467w = "";
        int iD = 2;
        if (x.a() != null && (applicationInfo = x.a().getApplicationInfo()) != null) {
            this.f47462r = (applicationInfo.flags & 2) != 0;
        }
        try {
            if (!this.f47462r) {
                iD = e.d("logLevel", 6);
            }
            this.f47445a = iD;
            this.f47446b = e.a("writeAoaLog");
            this.f47447c = e.a("writePxsjLog");
            this.f47448d = e.a("writePxsjInstallLog");
            this.f47449e = e.a("writePxsjUnInstallLog");
            this.f47450f = e.a("writePxsjStartLog");
            this.f47451g = e.a("printPxsjLogFPS");
            this.f47452h = e.a("writeIMLog");
            this.f47453i = e.a("writeMDNSLog");
            this.f47454j = e.a("writeVoice");
            this.f47455k = e.a("writePxsjAudio");
            this.f47456l = e.a("allowPhoneIntoPxsj");
            this.f47463s = e.a("bluetooth_pair");
            this.f47459o = e.a("showEncodeFps");
            this.f47460p = e.a("debugOTA");
            this.f47465u = e.a("ignoreDeviceLevel");
            this.f47464t = e.a("ignoreTwinspaceSwitch");
            this.f47466v = e.a("supportVmMultiple");
            this.f47467w = e.f("VmLocalRomPath");
        } catch (Throwable th) {
            L.e("DebugManager", th);
        }
    }

    public static b e() {
        if (f47444z == null) {
            synchronized (b.class) {
                try {
                    if (f47444z == null) {
                        f47444z = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f47444z;
    }

    public static void e0() {
        j.i().f(C);
    }

    public static String g(Context context) {
        String str;
        String str2;
        String str3;
        int i7 = SpUtil.getInt(context, "KEY_SPEECH_ENGINE", -1);
        if (i7 == 1) {
            str = String.format("speechEngine：TXZ, engine = %d", Integer.valueOf(i7));
        } else if (i7 == 2001) {
            str = String.format("speechEngine：IFY_ADVANCED, engine = %d", Integer.valueOf(i7));
        } else {
            str = i7 == 2002 ? String.format("speechEngine：IFY_PRO, engine = %d", Integer.valueOf(i7)) : String.format("speechEngine：IFY_FREE, engine = %d", Integer.valueOf(i7));
        }
        d dVarA = BuildConfigBridge.getImpl().getEnvironment().a();
        String buildChannel = ChannelUtil.getBuildChannel(context);
        String linkChannel = ChannelUtil.getLinkChannel(context);
        String strValueOf = String.valueOf(SpUtil.getInt(x.a(), "sp_flavor", -1));
        String str4 = "";
        if (BuildConfigBridge.getImpl().isSdk()) {
            Object[] objArr = new Object[4];
            objArr[0] = dVarA;
            if (TextUtils.isEmpty(buildChannel)) {
                str3 = "";
            } else {
                str3 = "Build:" + buildChannel;
            }
            objArr[1] = str3;
            if (!TextUtils.isEmpty(linkChannel)) {
                str4 = "Link:" + linkChannel;
            }
            objArr[2] = str4;
            objArr[3] = str;
            return String.format("%s\n%s\n%s\n%s", objArr);
        }
        String strD = f2.a.d();
        int iC = f2.a.c();
        String lowerCase = BuildConfigBridge.getImpl().getBuildHash().toLowerCase();
        String buildFlavor = BuildConfigBridge.getImpl().getBuildFlavor();
        BuildConfigBridge.getImpl().getBuildHash().toLowerCase();
        Object[] objArr2 = new Object[9];
        objArr2[0] = strD;
        objArr2[1] = Integer.valueOf(iC);
        objArr2[2] = dVarA;
        objArr2[3] = lowerCase;
        objArr2[4] = "BuildFlavor:" + buildFlavor;
        if (TextUtils.isEmpty(buildChannel)) {
            str2 = "";
        } else {
            str2 = "Build:" + buildChannel;
        }
        objArr2[5] = str2;
        if (!TextUtils.isEmpty(linkChannel)) {
            str4 = "Link:" + linkChannel;
        }
        objArr2[6] = str4;
        objArr2[7] = str;
        objArr2[8] = "LinkFlavor: " + strValueOf;
        return String.format("V:%s(%s)-%s-%s\n%s\n%s\n%s\n%s\n%s", objArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s() {
        String line;
        String strTrim;
        String str;
        if (Debug.isDebuggerConnected()) {
            return true;
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(A), StandardCharsets.UTF_8.name());
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                inputStreamReader.close();
                                return false;
                            }
                            strTrim = line.trim();
                            str = B;
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } while (!strTrim.startsWith(str));
                    boolean z6 = Integer.parseInt(line.substring(str.length()).trim()) > 0;
                    bufferedReader.close();
                    inputStreamReader.close();
                    return z6;
                } catch (Throwable th3) {
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException e7) {
                L.e("DebugManager", e7);
            }
        } catch (IOException e8) {
            L.e("DebugManager", e8);
        }
    }

    public boolean A() {
        return this.f47446b;
    }

    public boolean B() {
        return this.f47452h;
    }

    public boolean C() {
        return this.f47445a == 2;
    }

    public boolean D() {
        return this.f47455k;
    }

    public boolean E() {
        return this.f47448d;
    }

    public boolean F() {
        return this.f47447c;
    }

    public boolean G() {
        return this.f47450f;
    }

    public boolean H() {
        return this.f47449e;
    }

    public boolean I() {
        return this.f47454j;
    }

    public void J(boolean z6) {
        this.f47456l = z6;
        e.h("allowPhoneIntoPxsj", Boolean.valueOf(z6));
    }

    public void K(boolean z6) {
        this.f47463s = z6;
        e.h("bluetooth_pair", Boolean.valueOf(z6));
    }

    public void L(boolean z6) {
        this.f47458n = z6;
    }

    public void M(d dVar) {
        e.h("environmentType", Integer.valueOf(dVar.g()));
    }

    public void N(boolean z6) {
        this.f47465u = z6;
        e.h("ignoreDeviceLevel", Boolean.valueOf(z6));
    }

    public void O(boolean z6) {
        this.f47464t = z6;
        e.h("ignoreTwinspaceSwitch", Boolean.valueOf(z6));
    }

    public void P(String str, Object obj) {
        this.f47469y.put(str, obj);
    }

    public void Q(boolean z6) {
        e.h("printPxsjLogFPS", Boolean.valueOf(z6));
        this.f47451g = z6;
    }

    public void R(boolean z6) {
        this.f47459o = z6;
        e.h("showEncodeFps", Boolean.valueOf(z6));
    }

    public void S(boolean z6) {
        this.f47461q = z6;
    }

    public void T(boolean z6) {
        e.h("splitMirrorEnabled", Boolean.valueOf(z6));
    }

    public void U(boolean z6) {
        this.f47466v = z6;
        e.h("supportVmMultiple", Boolean.valueOf(z6));
    }

    public void V(String str) {
        this.f47467w = str;
        e.h("VmLocalRomPath", str);
    }

    public void W(boolean z6) {
        this.f47446b = z6;
        e.h("writeAoaLog", Boolean.valueOf(z6));
    }

    public void X(boolean z6) {
        int i7 = z6 ? 2 : 6;
        this.f47445a = i7;
        e.h("logLevel", Integer.valueOf(i7));
        L.setLogLevel(this.f47445a);
        L.e("DebugManager", "setWriteLog()    logLevel:" + l());
    }

    public void Y(boolean z6) {
        this.f47455k = z6;
        e.h("writePxsjAudio", Boolean.valueOf(z6));
    }

    public void Z(boolean z6) {
        e.h("writePxsjInstallLog", Boolean.valueOf(z6));
        this.f47448d = z6;
    }

    public void a0(boolean z6) {
        e.h("writePxsjLog", Boolean.valueOf(z6));
        this.f47447c = z6;
    }

    public void b0(boolean z6) {
        e.h("writePxsjStartLog", Boolean.valueOf(z6));
        this.f47450f = z6;
    }

    public boolean c() {
        return e.b("disableCarDesktop", false);
    }

    public void c0(boolean z6) {
        e.h("writePxsjUnInstallLog", Boolean.valueOf(z6));
        this.f47449e = z6;
    }

    public boolean d() {
        return e.a("enableGroupOwnerIntent");
    }

    public boolean d0() {
        return this.f47459o;
    }

    public d f() {
        return d.a(e.d("environmentType", d.ONLINE.g()));
    }

    public boolean f0() {
        return this.f47466v;
    }

    public int h() {
        return e.d("groupOwnerIntent", -1);
    }

    public float i() {
        return e.c("rvScaleRatio", 1.0f);
    }

    public String j() {
        return this.f47467w;
    }

    public int k() {
        return this.f47445a;
    }

    public String l() {
        int i7 = this.f47445a;
        if (i7 == 2) {
            return "Log.VERBOSE";
        }
        if (i7 == 3) {
            return "Log.DEBUG";
        }
        if (i7 == 4) {
            return "Log.INFO";
        }
        if (i7 != 5) {
            return i7 != 6 ? "NONE" : "Log.ERROR";
        }
        return "Log.WARN";
    }

    public boolean m() {
        return this.f47465u;
    }

    public boolean n() {
        return this.f47464t;
    }

    public boolean o() {
        return this.f47456l;
    }

    public boolean p() {
        L.d("DebugManager", "isCloseBlueToothPair: " + this.f47463s);
        return this.f47463s;
    }

    public boolean q() {
        return this.f47462r;
    }

    public boolean r() {
        return this.f47460p;
    }

    public boolean t() {
        return this.f47458n;
    }

    public boolean u() {
        return this.f47457m;
    }

    public boolean v() {
        return this.f47451g;
    }

    public boolean w() {
        return this.f47461q;
    }

    public boolean x() {
        return e.b("splitMirrorEnabled", false);
    }

    public boolean y() {
        return e.b("supportMax60Fps", false);
    }

    public boolean z() {
        return e.b("useSurfaceView", false);
    }
}
