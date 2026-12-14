package m2;

import android.app.Application;
import android.content.Intent;
import android.text.TextUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.ResourceUtils;
import com.blankj.utilcode.util.SPUtils;
import com.google.android.libraries.navigation.internal.zi.q;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.EcBase64Encoder;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f53529g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f53530h = kotlin.collections.f.n("com.lxt.cfmoto", "com.lxt.cfmoto.dev", "com.cfmoto", "com.cfmoto.dev", "com.cfmoto.cfmotointernational", "com.cfmoto.zeeho");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Function1 f53531i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n2.b f53533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53534c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f53536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f53537f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53532a = "https://japi.carbit.cn/";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53535d = true;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1 a() {
            return c.f53531i;
        }

        public final void b(Function1 function1) {
            c.f53531i = function1;
        }

        private a() {
        }
    }

    static final class d extends Lambda implements Function1 {
        d() {
            super(1);
        }

        public final void a(n2.d dVar) {
            c.this.w(true);
            c.this.v(false);
            String json = GsonUtils.toJson(dVar);
            SPUtils sPUtils = SPUtils.getInstance("SDK_DISPATCHER");
            String str = c.this.f53534c;
            Intrinsics.g(str);
            sPUtils.put(str, json);
            L.cd("EcSdkConfig", Intrinsics.s("sdkDispatcherResponse = ", json));
            c cVar = c.this;
            String str2 = c.this.f53534c;
            Intrinsics.g(str2);
            Intrinsics.g(dVar);
            cVar.f53533b = new n2.b(str2, dVar);
            Function1 function1A = c.f53529g.a();
            if (function1A == null) {
                return;
            }
            function1A.invoke(Boolean.TRUE);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            q.a(obj);
            a(null);
            return Unit.f48771a;
        }
    }

    private final boolean X(int i7) {
        L.d("EcSdkConfig", Intrinsics.s("verifyFlavorByLocal=", false));
        return false;
    }

    private final boolean j() {
        this.f53537f = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k() {
        if (this.f53534c != null) {
            SPUtils sPUtils = SPUtils.getInstance("SDK_DISPATCHER");
            String str = this.f53534c;
            Intrinsics.g(str);
            this.f53536e = sPUtils.getBoolean(Intrinsics.s("KEY_EXPIRED_", str), false);
        }
        return this.f53536e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        if (this.f53534c != null) {
            SPUtils sPUtils = SPUtils.getInstance("SDK_DISPATCHER");
            String str = this.f53534c;
            Intrinsics.g(str);
            this.f53535d = sPUtils.getBoolean(Intrinsics.s("KEY_VALID_", str), true);
        }
        return this.f53535d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(boolean z6) {
        if (this.f53534c != null) {
            SPUtils sPUtils = SPUtils.getInstance("SDK_DISPATCHER");
            String str = this.f53534c;
            Intrinsics.g(str);
            sPUtils.put(Intrinsics.s("KEY_EXPIRED_", str), z6);
        }
        this.f53536e = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(boolean z6) {
        if (this.f53534c != null) {
            SPUtils sPUtils = SPUtils.getInstance("SDK_DISPATCHER");
            String str = this.f53534c;
            Intrinsics.g(str);
            sPUtils.put(Intrinsics.s("KEY_VALID_", str), z6);
        }
        this.f53535d = z6;
    }

    public final boolean A() {
        L.d("EcSdkConfig", Intrinsics.s("supportBrowser=", false));
        return false;
    }

    public final int B(int i7) {
        L.d("EcSdkConfig", Intrinsics.s("supportConnect=", Integer.valueOf(i7)));
        return i7;
    }

    public final boolean C() {
        L.d("EcSdkConfig", Intrinsics.s("supportDisconnection=", false));
        return false;
    }

    public final int D(int i7) {
        n2.b bVar = this.f53533b;
        Integer numK = bVar == null ? null : bVar.k();
        if (numK != null) {
            i7 = numK.intValue();
        }
        L.d("EcSdkConfig", Intrinsics.s("supportFunction=", Integer.valueOf(i7)));
        return i7;
    }

    public final boolean E() {
        L.d("EcSdkConfig", Intrinsics.s("supportGoogleMap=", false));
        return false;
    }

    public final boolean F() {
        n2.b bVar = this.f53533b;
        Boolean boolValueOf = bVar == null ? null : Boolean.valueOf(bVar.l());
        boolean zBooleanValue = boolValueOf == null ? false : boolValueOf.booleanValue();
        L.d("EcSdkConfig", Intrinsics.s("supportGoogleNavi=", Boolean.valueOf(zBooleanValue)));
        return zBooleanValue;
    }

    public final boolean G() {
        L.d("EcSdkConfig", Intrinsics.s("supportLocalMusic=", true));
        return true;
    }

    public final boolean H() {
        L.d("EcSdkConfig", Intrinsics.s("supportLogin=", false));
        return false;
    }

    public final boolean I() {
        n2.b bVar = this.f53533b;
        Boolean boolValueOf = bVar == null ? null : Boolean.valueOf(bVar.g());
        boolean zBooleanValue = boolValueOf == null ? false : boolValueOf.booleanValue();
        L.d("EcSdkConfig", Intrinsics.s("isSupportMapBox=", Boolean.valueOf(zBooleanValue)));
        return zBooleanValue;
    }

    public final boolean J() {
        L.d("EcSdkConfig", Intrinsics.s("supportNetShare=", true));
        return true;
    }

    public final int K() {
        L.d("EcSdkConfig", Intrinsics.s("supportNiMessageNotice=", 0));
        return 0;
    }

    public final boolean L() {
        L.d("EcSdkConfig", Intrinsics.s("supportOpenDebugLayer = ", false));
        return false;
    }

    public final boolean M() {
        L.d("EcSdkConfig", Intrinsics.s("supportRouteTypeEnable=", false));
        return false;
    }

    public final boolean N() {
        n2.b bVar = this.f53533b;
        Boolean boolValueOf = bVar == null ? null : Boolean.valueOf(bVar.j());
        boolean zBooleanValue = boolValueOf == null ? true : boolValueOf.booleanValue();
        L.d("EcSdkConfig", Intrinsics.s("supportSpeech=", Boolean.valueOf(zBooleanValue)));
        return zBooleanValue;
    }

    public final boolean O() {
        n2.b bVar = this.f53533b;
        Boolean boolValueOf = bVar == null ? null : Boolean.valueOf(bVar.h());
        boolean zBooleanValue = boolValueOf == null ? true : boolValueOf.booleanValue();
        L.d("EcSdkConfig", Intrinsics.s("supportSpotify=", Boolean.valueOf(zBooleanValue)));
        return zBooleanValue;
    }

    public final boolean P() {
        L.d("EcSdkConfig", Intrinsics.s("supportStandardBluetoothEc=", false));
        return false;
    }

    public final boolean Q() {
        L.d("EcSdkConfig", Intrinsics.s("supportThirdApp=", true));
        return true;
    }

    public final boolean R() {
        L.d("EcSdkConfig", Intrinsics.s("supportTrueBle=", false));
        return false;
    }

    public final boolean S() {
        L.d("EcSdkConfig", Intrinsics.s("supportTrueMirrorMode=", false));
        return false;
    }

    public final boolean T() {
        L.d("EcSdkConfig", Intrinsics.s("supportUseHelp=", false));
        return false;
    }

    public final boolean U() {
        L.d("EcSdkConfig", Intrinsics.s("supportYoutube=", true));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    public final boolean V(int i7, String channel) {
        Boolean boolValueOf;
        Intrinsics.j(channel, "channel");
        boolean z6 = false;
        if (k() || !l()) {
            return false;
        }
        n2.b bVar = this.f53533b;
        if (bVar == null) {
            boolValueOf = null;
        } else {
            if (bVar.b()) {
                boolean zA = bVar.a(channel);
                boolean zC = bVar.c(String.valueOf(i7));
                boolean zD = bVar.d(String.valueOf(i7));
                L.d("EcSdkConfig", "sdkDispatcher:flavor=" + i7 + ",channel=" + channel + ",isFlavorValid=" + zC + ",isChannelValid=" + zA);
                if (zD || (zA && zC)) {
                    z6 = true;
                }
            } else {
                z6 = true;
            }
            boolValueOf = Boolean.valueOf(z6);
        }
        boolean zX = boolValueOf == null ? X(i7) : boolValueOf.booleanValue();
        L.d("EcSdkConfig", Intrinsics.s("verifyFlavor=", Boolean.valueOf(zX)));
        return zX;
    }

    public final boolean W() {
        return true;
    }

    public final String i() {
        L.d("EcSdkConfig", Intrinsics.s("defaultInstructionsForUse=", "https://carbitpublicprodstoreh.carbit.cn/file/twinspace/instruction.html"));
        return "https://carbitpublicprodstoreh.carbit.cn/file/twinspace/instruction.html";
    }

    public final int m() {
        L.d("EcSdkConfig", Intrinsics.s("getProjectType=", -1));
        return -1;
    }

    public final void n() {
        Application applicationA = x.a();
        Intrinsics.i(applicationA, "getInstance()");
        if (f53530h.contains(applicationA.getApplicationContext().getPackageName())) {
            L.d("EcSdkConfig", "cfmoto packages skip request sdkDispatch !!!");
            return;
        }
        if (TextUtils.isEmpty(this.f53534c)) {
            return;
        }
        n2.a aVar = (n2.a) j3.c.a(this.f53532a, n2.a.class);
        String str = this.f53534c;
        Intrinsics.g(str);
        aVar.a(new j3.b(new n2.c(str))).enqueue(new j3.a(new b(), new C0266c(), null, new d(), 4, null));
    }

    public final boolean o() {
        return k();
    }

    public final boolean p() {
        return l() && j();
    }

    public final boolean q() {
        n2.b bVar = this.f53533b;
        boolean zE = bVar == null ? false : bVar.e();
        L.d("EcSdkConfig", Intrinsics.s("isSupportCheckGoogleMapPSN=", Boolean.valueOf(zE)));
        return zE;
    }

    public final boolean r() {
        n2.b bVar = this.f53533b;
        boolean zF = bVar == null ? true : bVar.f();
        L.d("EcSdkConfig", Intrinsics.s("isSupportCheckMapboxPSN=", Boolean.valueOf(zF)));
        return zF;
    }

    public final boolean s() {
        n2.b bVar = this.f53533b;
        boolean zI = bVar == null ? true : bVar.i();
        L.d("EcSdkConfig", Intrinsics.s("isSupportTrackGroup=", Boolean.valueOf(zI)));
        return zI;
    }

    public final void t(String str) {
        q.a(GsonUtils.fromJson(EcBase64Encoder.decode(ResourceUtils.readAssets2String("ec-sdk_license")), o2.a.class));
        L.d("EcSdkConfig", Intrinsics.s("authorization=", null));
        throw new RuntimeException("请使用net.easyconn.license-plugin加载授权文件，详情见开发文档");
    }

    public final void u(String str) {
        Intrinsics.j(str, "<set-?>");
        this.f53532a = str;
    }

    public final boolean x() {
        L.d("EcSdkConfig", Intrinsics.s("supportAboutPage=", true));
        return true;
    }

    public final boolean y() {
        L.d("EcSdkConfig", Intrinsics.s("supportAntiDisconnection=", null));
        return false;
    }

    public final boolean z() {
        n2.b bVar = this.f53533b;
        Integer numK = bVar == null ? null : bVar.k();
        int iIntValue = numK == null ? 0 : numK.intValue();
        L.d("EcSdkConfig", Intrinsics.s("supportFunction=", Integer.valueOf(iIntValue)));
        return (iIntValue & 8192) == 8192;
    }

    /* JADX INFO: renamed from: m2.c$c, reason: collision with other inner class name */
    static final class C0266c extends Lambda implements Function1 {
        C0266c() {
            super(1);
        }

        public final void invoke(Throwable it) {
            Intrinsics.j(it, "it");
            L.cd("EcSdkConfig", " throwable = " + it + ", isKeyValid = " + c.this.l() + ",isKeyExpired = " + c.this.k());
            Function1 function1A = c.f53529g.a();
            if (function1A == null) {
                return;
            }
            function1A.invoke(Boolean.FALSE);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.f48771a;
        }
    }

    static final class b extends Lambda implements Function2 {
        b() {
            super(2);
        }

        public final void invoke(int i7, String str) {
            if (i7 == -1 || i7 == -2) {
                c.this.w(false);
            }
            if (i7 == -1) {
                c.this.v(true);
            }
            x.a().sendBroadcast(new Intent("net.easyconn.carman.action.DISPATCHER_KEY_INVALID"));
            Function1 function1A = c.f53529g.a();
            if (function1A != null) {
                function1A.invoke(Boolean.FALSE);
            }
            L.cd("EcSdkConfig", " code = " + i7 + ", isKeyValid = " + c.this.l() + ",isKeyExpired = " + c.this.k());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).intValue(), (String) obj2);
            return Unit.f48771a;
        }
    }
}
