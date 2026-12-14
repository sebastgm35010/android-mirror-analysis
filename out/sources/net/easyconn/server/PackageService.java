package net.easyconn.server;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.media.ThumbnailUtils;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.format.Time;
import android.util.ArrayMap;
import android.util.Base64;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.work.WorkRequest;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.StepManeuver;
import com.umeng.analytics.pro.bc;
import j$.net.URLEncoder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.ProtocolException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PendingIntentUtil;
import net.easyconn.carman.utils.Protocol;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes8.dex */
public class PackageService extends Service {
    public static PackageService I0 = null;
    public static boolean J0 = false;
    public static NotificationManager M0;
    private static LocationManager O0;
    public static boolean P0;
    public static int W0;
    private static String Z0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static t5.a f58574b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static String f58575c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static JSONObject f58576d1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static int f58578f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static Handler f58579g1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private static MirrorStandardDialog f58583k1;
    private int A0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile l f58584b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ServerSocket f58585f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f58586g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    PowerManager.WakeLock f58587h0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ReceiveScreenStatus f58590k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ReceiveConnectGetStatus f58591l0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Timer f58594o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private k f58595p0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f58598s0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private SharedPreferences f58600u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f58601v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f58602w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private File f58603x0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private String f58605z0;
    public static h4.f.a K0 = h4.f.a.Undefine;
    public static boolean L0 = false;
    private static String N0 = "PackageService";
    static String Q0 = null;
    static long R0 = System.currentTimeMillis();
    private static boolean S0 = false;
    private static boolean T0 = false;
    public static final String U0 = net.easyconn.server.a.a("Ch5aKYcBvMv7csvw+PKPpH==");
    public static final String V0 = net.easyconn.server.a.a("Msv7awaXYw61nRqXawhqMs+7cIt1YsiQyw6PawtqnRvecb+Pcm==");
    public static int X0 = -1;
    public static int Y0 = -1;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static DateFormat f58573a1 = new SimpleDateFormat(EasyDriveProp.DATEFORMATE);

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static int f58577e1 = -1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    static AtomicBoolean f58580h1 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final AtomicBoolean f58581i1 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static i f58582j1 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    boolean f58588i0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    boolean f58589j0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f58592m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f58593n0 = -1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final boolean f58596q0 = true;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f58597r0 = true;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f58599t0 = false;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private HashMap f58604y0 = new HashMap();
    private int B0 = 32;
    private boolean C0 = true;
    private final RemoteCallbackList D0 = new RemoteCallbackList();
    private int E0 = 0;
    private j F0 = new j();
    Handler G0 = new b(Looper.getMainLooper());
    public IEcServerAidlInterface.Stub H0 = new c();

    public class AppReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            L.d(PackageService.N0, "onReceive start");
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PackageService.this.d();
                PackageService.this.e();
            } catch (Throwable th) {
                L.e(PackageService.N0, th);
            }
        }
    }

    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            L.d(PackageService.N0, "msg.what = " + message.what);
            int i7 = message.what;
            if (i7 == 3) {
                String string = message.obj.toString();
                L.d(PackageService.N0, "extra = " + string);
            } else if (i7 == 4) {
                message.obj.toString();
            } else if (i7 == 5) {
                String string2 = message.obj.toString();
                L.d(PackageService.N0, "extra = " + string2);
            } else if (i7 != 7) {
                switch (i7) {
                    case 22:
                        PackageService packageService = PackageService.this;
                        packageService.p0(packageService.f58605z0, 22, "" + PackageService.Y0);
                        break;
                    case 23:
                        PackageService packageService2 = PackageService.this;
                        packageService2.p0(packageService2.f58605z0, 23, "" + PackageService.X0);
                        break;
                    case 24:
                        String string3 = message.obj.toString();
                        L.d(PackageService.N0, "extra = " + string3);
                        break;
                    case 25:
                        PackageService packageService3 = PackageService.this;
                        packageService3.p0(packageService3.f58605z0, 25, "0");
                        break;
                }
            } else {
                L.d(PackageService.N0, "aidl carman isexit");
                String string4 = message.obj.toString();
                L.d(PackageService.N0, "aidl carmanPkg = " + string4);
                L.d(PackageService.N0, "aidl mLandScapeEnable = " + PackageService.this.f58589j0);
            }
            super.handleMessage(message);
        }
    }

    class c extends IEcServerAidlInterface.Stub {
        c() {
        }

        @Override // net.easyconn.server.IEcServerAidlInterface.Stub
        public void basicTypes(int i7, long j7, boolean z6, float f7, double d7, String str) {
        }

        @Override // net.easyconn.server.IEcServerAidlInterface.Stub, net.easyconn.server.IEcServerAidlInterface
        public void msgControl(int i7, String str) {
            L.e(PackageService.N0, "msgControl From Carman  ");
            Message messageObtainMessage = PackageService.this.G0.obtainMessage();
            messageObtainMessage.what = i7;
            messageObtainMessage.obj = str;
            PackageService.this.G0.sendMessage(messageObtainMessage);
        }

        @Override // net.easyconn.server.IEcServerAidlInterface.Stub, net.easyconn.server.IEcServerAidlInterface
        public void registerCallback(ITaskCallback iTaskCallback) {
            L.d(PackageService.N0, "registerCallback start");
            if (iTaskCallback != null) {
                synchronized (PackageService.this.D0) {
                    PackageService.this.D0.register(iTaskCallback);
                }
            }
        }

        @Override // net.easyconn.server.IEcServerAidlInterface.Stub
        public void unregisterCallback(ITaskCallback iTaskCallback) {
            if (iTaskCallback != null) {
                synchronized (PackageService.this.D0) {
                    PackageService.this.D0.unregister(iTaskCallback);
                }
            }
        }
    }

    class d extends Thread {
        d(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            L.d(PackageService.N0, net.easyconn.server.l.a() + "Online check start!");
            PackageService.this.c();
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f58610b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ boolean f58611f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ Context f58612g0;

        e(Context context, boolean z6, Context context2) {
            this.f58610b = context;
            this.f58611f0 = z6;
            this.f58612g0 = context2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void d(Context context, JSONObject jSONObject, Context context2) {
            try {
                PackageService.O0(context, true, jSONObject.getJSONObject("context").getJSONObject("client_version").getString("change_log"));
                context2.sendBroadcast(new Intent("easyconn_version_update_last").putExtra("easyconn_version", PackageService.Z0));
            } catch (Exception e7) {
                L.e(PackageService.N0, e7);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(boolean z6, Context context, Context context2) {
            if (z6) {
                v.f(context, net.easyconn.carman.common.R.string.ec_down_lastest);
            }
            context2.sendBroadcast(new Intent("easyconn_version_update_last").putExtra("easyconn_version", PackageService.Z0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void g(int i7) {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                ((BaseActivity) activityO).Q0(String.valueOf(i7));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            String absolutePath = this.f58610b.getDir("my-bins", 0).getAbsolutePath();
            File file = new File(absolutePath + "/net_easyconn_ecupdate.json");
            int i7 = PreferenceManager.getDefaultSharedPreferences(this.f58610b).getInt("mPlatformType", 0);
            try {
                try {
                    String strG = t5.c.g(absolutePath + "/net_easyconn_update_5.0.json");
                    L.d(PackageService.N0, "checkEcUpdtae() updateCfg5：" + strG);
                    if (!TextUtils.isEmpty(strG)) {
                        JSONObject jSONObject = new JSONObject(strG);
                        int i8 = jSONObject.getInt("channel");
                        int i9 = jSONObject.getInt("version_code");
                        String string = jSONObject.getString("version_name");
                        String string2 = jSONObject.getString("package_name");
                        t5.a aVar = PackageService.f58574b1;
                        final JSONObject jSONObjectE = aVar == null ? null : aVar.e(null, string2, i8, string, i9);
                        L.d(PackageService.N0, "infoManager.checkECupdate() jsonRet: " + jSONObjectE);
                        if (jSONObjectE == null) {
                            L.d(PackageService.N0, "CMD_CHECK_UPDATE send error");
                            if (this.f58611f0) {
                                v.f(this.f58612g0, net.easyconn.carman.common.R.string.ec_check_update_failed);
                            }
                        } else {
                            File file2 = new File(absolutePath + "/net_easyconn_update_5.0.json");
                            JSONObject jSONObject2 = new JSONObject();
                            if ("0".equals(jSONObjectE.getString("code")) && jSONObjectE.has("context")) {
                                if (net.easyconn.server.l.g(i7 == 0 ? "Easyconnected.apk" : "Easyconnected.zip", jSONObjectE.optJSONObject("context").optJSONObject("client_version"))) {
                                    L.d(PackageService.N0, "CMD_CHECK_UPDATE send install 3");
                                    if (this.f58611f0) {
                                        v.h(this.f58612g0, GeneralUtil.getFormatString(this.f58610b.getString(net.easyconn.carman.common.R.string.ec_down_ok)));
                                    }
                                    L.d(PackageService.N0, "CMD_CHECK_UPDATE send noupdate 2");
                                    jSONObject2.put("new_version_name", jSONObjectE.getJSONObject("context").getJSONObject("client_version").getString("version_name"));
                                    this.f58610b.sendBroadcast(new Intent("easyconn_version_has_update").putExtra("version_name", jSONObjectE.getJSONObject("context").getJSONObject("client_version").getString("version_name")));
                                } else {
                                    L.d(PackageService.N0, "CMD_CHECK_UPDATE send update 2");
                                    jSONObject2.put("new_version_name", "");
                                    String unused = PackageService.Z0 = jSONObject.getString("version_name");
                                    final Context context = this.f58612g0;
                                    final Context context2 = this.f58610b;
                                    net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.server.e
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            PackageService.e.d(context, jSONObjectE, context2);
                                        }
                                    });
                                }
                                jSONObjectE.put("new_version_name", jSONObjectE.getJSONObject("context").getJSONObject("client_version").getString("version_name"));
                                t5.c.h(file, jSONObjectE.toString(), false);
                            } else if (!"0".equals(jSONObjectE.getString("code")) || jSONObjectE.has("context")) {
                                L.d(PackageService.N0, "CMD_CHECK_UPDATE send error");
                            } else {
                                L.d(PackageService.N0, "CMD_CHECK_UPDATE send noupdate 3");
                                jSONObject2.put("new_version_name", "");
                                String unused2 = PackageService.Z0 = jSONObject.getString("version_name");
                                final boolean z6 = this.f58611f0;
                                if (z6) {
                                    final Context context3 = this.f58612g0;
                                    final Context context4 = this.f58610b;
                                    net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.server.f
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            PackageService.e.e(z6, context3, context4);
                                        }
                                    });
                                }
                            }
                            jSONObject2.put("version_name", jSONObject.getString("version_name"));
                            jSONObject2.put("version_code", jSONObject.getInt("version_code"));
                            jSONObject2.put("package_name", jSONObject.getString("package_name"));
                            jSONObject2.put("channel", jSONObject.getInt("channel"));
                            t5.c.h(file2, jSONObject2.toString(), false);
                            final int i10 = jSONObject.getInt("channel");
                            jSONObject.getString("version_name").toLowerCase();
                            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.server.g
                                @Override // java.lang.Runnable
                                public final void run() {
                                    PackageService.e.g(i10);
                                }
                            });
                        }
                    }
                } catch (JSONException e7) {
                    L.e(PackageService.N0, e7);
                }
                AtomicBoolean atomicBoolean = PackageService.f58580h1;
                boolean z7 = false;
            } finally {
                PackageService.f58580h1.set(false);
            }
        }
    }

    class f extends MirrorStandardDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f58613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f58614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f58615c;

        f(boolean z6, Context context, Context context2) {
            this.f58613a = z6;
            this.f58614b = context;
            this.f58615c = context2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Context context, Context context2) throws Throwable {
            try {
                String strE = t5.c.e(context, "/net_easyconn_ecupdate.json");
                if (strE == null || strE.length() <= 0) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strE).getJSONObject("context").getJSONObject("client_version");
                PackageService.f58576d1 = jSONObject;
                p.h(context2, jSONObject.getString("file_url"), PackageService.f58577e1 == 1 ? "Easyconnected.zip" : "Easyconnected.apk", true);
            } catch (JSONException e7) {
                L.e(PackageService.N0, e7);
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            if (this.f58613a) {
                net.easyconn.carman.j jVarI = net.easyconn.carman.j.i();
                final Context context = this.f58614b;
                final Context context2 = this.f58615c;
                jVarI.f(new Runnable() { // from class: net.easyconn.server.h
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        PackageService.f.b(context, context2);
                    }
                });
            }
        }
    }

    class g implements MirrorDialog.b {
        g() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            MirrorStandardDialog unused = PackageService.f58583k1 = null;
        }
    }

    static class h extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f58616a;

        class a extends Thread {
            a(String str) {
                super(str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws Throwable {
                p.f(PackageService.I0, PackageService.f58575c1, PackageService.f58577e1 == 0 ? "Easyconnected.apk" : "Easyconnected.zip");
            }
        }

        public h(PackageService packageService) {
            this.f58616a = new WeakReference(packageService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (PackageService.f58574b1 == null) {
                PackageService.f58574b1 = new t5.a(PackageService.I0);
            }
            int i7 = message.what;
            if (i7 == 6 || i7 == 7 || i7 != 8) {
                return;
            }
            try {
                String unused = PackageService.f58575c1 = ((JSONObject) message.obj).getString("file_url");
                PackageService.f58576d1 = (JSONObject) message.obj;
            } catch (JSONException e7) {
                L.e(PackageService.N0, e7);
            }
            new a("START_DOWNLOAD_EC").start();
        }
    }

    public interface i {
        void a();
    }

    public class j extends Binder {
        public j() {
        }

        public PackageService a() {
            return PackageService.this;
        }
    }

    private class k extends TimerTask {
        private k() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            L.d(PackageService.N0, "  release wake lock");
            Handler handler = PackageService.f58579g1;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(9, 30000L);
            }
            if (PackageService.I0()) {
                PackageService.this.C0 = false;
            }
            PowerManager.WakeLock wakeLock = PackageService.this.f58587h0;
            if (wakeLock != null) {
                try {
                    wakeLock.release();
                } catch (Throwable unused) {
                }
                PackageService.this.f58587h0 = null;
            }
            int unused2 = PackageService.f58577e1 = PackageService.this.f58600u0.getInt("mPlatformType", 0);
            if (PackageService.f58577e1 == 1) {
                try {
                    L.d(PackageService.N0, "ScreenLight control mScreenLight:" + PackageService.this.f58601v0 + ".mScreenLightMode:" + PackageService.this.f58602w0);
                    if (PackageService.this.f58601v0 == 0 || PackageService.this.f58602w0 != 0) {
                        Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness", PackageService.this.f58601v0);
                        Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness_mode", 1);
                    } else {
                        Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness", PackageService.this.f58601v0);
                        PackageService.this.f58601v0 = 0;
                    }
                    if (PackageService.this.f58599t0) {
                        PackageService.this.f58599t0 = false;
                        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                        if (defaultAdapter.isEnabled()) {
                            defaultAdapter.disable();
                        }
                    }
                } catch (Exception e7) {
                    L.e(PackageService.N0, e7);
                }
            }
            NotificationManager notificationManager = PackageService.M0;
            if (notificationManager != null) {
                try {
                    notificationManager.cancel(0);
                    PackageService.M0 = null;
                } catch (Exception e8) {
                    L.e(PackageService.N0, e8);
                }
            }
            if (PackageService.J0) {
                PackageService.J0 = false;
                PackageService packageService = PackageService.this;
                packageService.p0(packageService.f58605z0, 33, "");
                PackageService.this.sendBroadcast(new Intent("easyconn_version_update_last_change"));
            }
            try {
                PackageService packageService2 = PackageService.this;
                packageService2.p0(packageService2.getPackageName(), 3, "0");
            } catch (Exception e9) {
                L.e(PackageService.N0, e9);
            }
        }

        /* synthetic */ k(PackageService packageService, a aVar) {
            this();
        }
    }

    class l extends Thread {
        public l(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Thread threadCurrentThread = Thread.currentThread();
            while (PackageService.this.f58584b == threadCurrentThread) {
                try {
                    Socket socketAccept = PackageService.this.f58585f0.accept();
                    String hostAddress = socketAccept.getInetAddress().getHostAddress();
                    socketAccept.setSoTimeout(60000);
                    m mVar = PackageService.this.new m(socketAccept);
                    mVar.f58622f0 = Protocol.DEFAULT_HOST.equalsIgnoreCase(hostAddress);
                    new Thread(mVar, "doComms").start();
                } catch (Exception e7) {
                    L.e(PackageService.N0, e7);
                }
            }
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Socket f58621b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private boolean f58622f0 = false;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f58623g0 = 0;

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f58625b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ String f58626f0;

            a(String str, String str2) {
                this.f58625b = str;
                this.f58626f0 = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f58625b.equals(this.f58626f0)) {
                    i1.onAction(NewMotion.EC_SERVER_FROM.value, this.f58626f0);
                } else {
                    i1.onAction(NewMotion.EC_SERVER_FROM.value, this.f58625b, this.f58626f0);
                }
            }
        }

        m(Socket socket) {
            this.f58621b = socket;
        }

        private String c(String str) throws Throwable {
            String strTrim;
            String strTrim2;
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    Matcher matcher = Pattern.compile("(.+)\\?q=(.*)", 10).matcher(str);
                    if (matcher.find()) {
                        strTrim2 = matcher.group(1).trim();
                        strTrim = matcher.group(2).trim();
                    } else {
                        strTrim = null;
                        strTrim2 = null;
                    }
                    if (strTrim2 == null) {
                        return "REQUEST ERROR!";
                    }
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(strTrim2).openConnection();
                    try {
                        httpURLConnection2.setReadTimeout(10000);
                        httpURLConnection2.setConnectTimeout(15000);
                        httpURLConnection2.setRequestMethod("POST");
                        httpURLConnection2.setDoInput(true);
                        httpURLConnection2.setDoOutput(true);
                        ArrayMap arrayMap = new ArrayMap();
                        arrayMap.put("q", strTrim);
                        OutputStream outputStream = httpURLConnection2.getOutputStream();
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                        bufferedWriter.write(PackageService.C0(arrayMap));
                        bufferedWriter.close();
                        outputStream.close();
                        httpURLConnection2.connect();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                String string = sb.toString();
                                L.d(PackageService.N0, "=====================> ret: " + string);
                                httpURLConnection2.disconnect();
                                return string;
                            }
                            sb.append(line + '\n');
                        }
                    } catch (Exception e7) {
                        e = e7;
                        httpURLConnection = httpURLConnection2;
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            L.e(PackageService.N0, e);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return "REQUEST ERROR!";
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0091  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r6v9 */
        public String b(String str) throws Throwable {
            Throwable th;
            ?? r6;
            Exception e7;
            HttpURLConnection httpURLConnection;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection.setReadTimeout(10000);
                        httpURLConnection.setConnectTimeout(15000);
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.connect();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                String string = sb.toString();
                                L.d(PackageService.N0, "=====================> ret: " + string);
                                httpURLConnection.disconnect();
                                return string;
                            }
                            sb.append(line + '\n');
                        }
                    } catch (Exception e8) {
                        e7 = e8;
                        L.e(PackageService.N0, e7);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return "REQUEST ERROR!";
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r6 = str;
                    if (r6 != 0) {
                        r6.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e9) {
                e7 = e9;
                httpURLConnection = null;
            } catch (Throwable th3) {
                th = th3;
                r6 = 0;
                if (r6 != 0) {
                    r6.disconnect();
                }
                throw th;
            }
        }

        public String d(boolean z6, StringBuffer stringBuffer) {
            StringBuilder sb = new StringBuilder();
            try {
                for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    String displayName = networkInterface.getDisplayName();
                    if (!displayName.startsWith("oem") && !displayName.startsWith("nm_") && !displayName.startsWith("qcom_") && !displayName.startsWith("dummy") && !displayName.startsWith("lo") && !displayName.startsWith("p2p") && !displayName.startsWith("ifb") && !displayName.startsWith("sit") && !displayName.startsWith("usb") && !displayName.startsWith("tunl") && !displayName.startsWith("bond") && !displayName.startsWith("ccmni") && !displayName.contains("rmnet")) {
                        for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                            if (!inetAddress.isLoopbackAddress()) {
                                String upperCase = inetAddress.getHostAddress().toUpperCase();
                                boolean z7 = inetAddress instanceof Inet4Address;
                                if (z6) {
                                    if (z7) {
                                        sb.append(upperCase);
                                        sb.append(';');
                                        byte[] hardwareAddress = networkInterface.getHardwareAddress();
                                        if (hardwareAddress != null) {
                                            for (byte b7 : hardwareAddress) {
                                                String hexString = Integer.toHexString(b7 & 255);
                                                if (hexString.length() == 1) {
                                                    stringBuffer.append('0');
                                                }
                                                stringBuffer.append(hexString);
                                                stringBuffer.append(':');
                                            }
                                            stringBuffer.setLength(stringBuffer.length() - 1);
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else if (!z7) {
                                    int iIndexOf = upperCase.indexOf(37);
                                    if (iIndexOf >= 0) {
                                        upperCase = upperCase.substring(0, iIndexOf);
                                    }
                                    sb.append(upperCase);
                                    sb.append(';');
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            return sb.toString();
        }

        public boolean e() {
            return (KeyCharacterMap.deviceHasKey(4) && KeyCharacterMap.deviceHasKey(3)) ? false : true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:385:0x1127 A[Catch: all -> 0x1041, TryCatch #19 {all -> 0x1041, blocks: (B:346:0x1016, B:348:0x101c, B:353:0x104a, B:355:0x1063, B:357:0x106f, B:358:0x107f, B:360:0x1087, B:361:0x108c, B:366:0x10d3, B:368:0x10f0, B:372:0x1103, B:383:0x1119, B:385:0x1127, B:387:0x1136, B:379:0x1112, B:380:0x1115, B:388:0x1164, B:400:0x11ab, B:401:0x11c7, B:403:0x11d1, B:409:0x120f, B:408:0x1203, B:390:0x1179, B:392:0x118c, B:399:0x11a8, B:393:0x118f, B:395:0x1197, B:396:0x119a, B:398:0x11a2, B:410:0x1214, B:412:0x1227, B:414:0x122d, B:418:0x123a, B:419:0x126a, B:420:0x126f, B:422:0x1288, B:425:0x129a, B:426:0x12a6, B:428:0x12ad, B:430:0x12b3, B:432:0x12bb, B:433:0x12cf, B:434:0x12d6, B:435:0x12dd, B:436:0x12ef, B:438:0x130d, B:439:0x1325, B:440:0x132a, B:442:0x1354, B:444:0x135a, B:447:0x135e, B:455:0x1380, B:456:0x1389, B:457:0x13a7, B:459:0x13b4, B:460:0x13b9, B:462:0x13bf, B:463:0x13c2, B:464:0x13cb, B:465:0x13e5, B:466:0x1412, B:468:0x141d, B:469:0x143c, B:471:0x1444, B:473:0x144c, B:476:0x1455, B:478:0x1459, B:481:0x1480, B:482:0x1486, B:486:0x149b, B:488:0x14a5, B:489:0x14ae, B:491:0x14c3, B:492:0x14cc, B:494:0x14f1, B:496:0x14f5, B:498:0x1500, B:503:0x151d, B:499:0x1507, B:501:0x1510, B:502:0x1517, B:480:0x1479, B:504:0x152e, B:507:0x153b, B:509:0x1541, B:510:0x154b, B:513:0x1558, B:514:0x1563, B:515:0x1570, B:518:0x157f, B:519:0x1584, B:521:0x15b9, B:523:0x15c7, B:526:0x15e2, B:528:0x1607, B:529:0x161a, B:524:0x15d9, B:525:0x15de, B:530:0x1620, B:531:0x162e, B:532:0x1640, B:535:0x164d, B:537:0x1662, B:538:0x1685, B:539:0x1690, B:541:0x16af, B:542:0x16c1, B:543:0x16cf, B:544:0x1707, B:550:0x173f, B:556:0x174e, B:557:0x1755, B:559:0x1766, B:561:0x176e, B:566:0x177a, B:568:0x1782, B:569:0x17a9, B:570:0x17b0, B:571:0x17c1, B:548:0x1731, B:572:0x17d3, B:575:0x17e1, B:577:0x17e7, B:579:0x17f7, B:582:0x180d, B:589:0x1838, B:591:0x1847, B:592:0x185a, B:594:0x1860, B:596:0x1878, B:597:0x187c, B:599:0x189a, B:602:0x18f6, B:604:0x18fc, B:606:0x1904, B:600:0x18eb, B:583:0x1816, B:585:0x1828, B:587:0x182e, B:588:0x1833, B:451:0x1373), top: B:704:0x1016, inners: #18, #26, #27 }] */
        /* JADX WARN: Code duplicated, block: B:387:0x1136 A[Catch: all -> 0x1041, TryCatch #19 {all -> 0x1041, blocks: (B:346:0x1016, B:348:0x101c, B:353:0x104a, B:355:0x1063, B:357:0x106f, B:358:0x107f, B:360:0x1087, B:361:0x108c, B:366:0x10d3, B:368:0x10f0, B:372:0x1103, B:383:0x1119, B:385:0x1127, B:387:0x1136, B:379:0x1112, B:380:0x1115, B:388:0x1164, B:400:0x11ab, B:401:0x11c7, B:403:0x11d1, B:409:0x120f, B:408:0x1203, B:390:0x1179, B:392:0x118c, B:399:0x11a8, B:393:0x118f, B:395:0x1197, B:396:0x119a, B:398:0x11a2, B:410:0x1214, B:412:0x1227, B:414:0x122d, B:418:0x123a, B:419:0x126a, B:420:0x126f, B:422:0x1288, B:425:0x129a, B:426:0x12a6, B:428:0x12ad, B:430:0x12b3, B:432:0x12bb, B:433:0x12cf, B:434:0x12d6, B:435:0x12dd, B:436:0x12ef, B:438:0x130d, B:439:0x1325, B:440:0x132a, B:442:0x1354, B:444:0x135a, B:447:0x135e, B:455:0x1380, B:456:0x1389, B:457:0x13a7, B:459:0x13b4, B:460:0x13b9, B:462:0x13bf, B:463:0x13c2, B:464:0x13cb, B:465:0x13e5, B:466:0x1412, B:468:0x141d, B:469:0x143c, B:471:0x1444, B:473:0x144c, B:476:0x1455, B:478:0x1459, B:481:0x1480, B:482:0x1486, B:486:0x149b, B:488:0x14a5, B:489:0x14ae, B:491:0x14c3, B:492:0x14cc, B:494:0x14f1, B:496:0x14f5, B:498:0x1500, B:503:0x151d, B:499:0x1507, B:501:0x1510, B:502:0x1517, B:480:0x1479, B:504:0x152e, B:507:0x153b, B:509:0x1541, B:510:0x154b, B:513:0x1558, B:514:0x1563, B:515:0x1570, B:518:0x157f, B:519:0x1584, B:521:0x15b9, B:523:0x15c7, B:526:0x15e2, B:528:0x1607, B:529:0x161a, B:524:0x15d9, B:525:0x15de, B:530:0x1620, B:531:0x162e, B:532:0x1640, B:535:0x164d, B:537:0x1662, B:538:0x1685, B:539:0x1690, B:541:0x16af, B:542:0x16c1, B:543:0x16cf, B:544:0x1707, B:550:0x173f, B:556:0x174e, B:557:0x1755, B:559:0x1766, B:561:0x176e, B:566:0x177a, B:568:0x1782, B:569:0x17a9, B:570:0x17b0, B:571:0x17c1, B:548:0x1731, B:572:0x17d3, B:575:0x17e1, B:577:0x17e7, B:579:0x17f7, B:582:0x180d, B:589:0x1838, B:591:0x1847, B:592:0x185a, B:594:0x1860, B:596:0x1878, B:597:0x187c, B:599:0x189a, B:602:0x18f6, B:604:0x18fc, B:606:0x1904, B:600:0x18eb, B:583:0x1816, B:585:0x1828, B:587:0x182e, B:588:0x1833, B:451:0x1373), top: B:704:0x1016, inners: #18, #26, #27 }] */
        /* JADX WARN: Code duplicated, block: B:403:0x11d1 A[Catch: all -> 0x1041, Exception -> 0x11fe, TRY_LEAVE, TryCatch #27 {Exception -> 0x11fe, blocks: (B:401:0x11c7, B:403:0x11d1), top: B:715:0x11c7, outer: #19 }] */
        /* JADX WARN: Code duplicated, block: B:630:0x1974 A[Catch: all -> 0x1983, IOException -> 0x1986, TryCatch #13 {IOException -> 0x1986, blocks: (B:628:0x1970, B:630:0x1974, B:632:0x197a, B:637:0x1989), top: B:692:0x1970, outer: #20 }] */
        /* JADX WARN: Code duplicated, block: B:642:0x199c A[Catch: IOException -> 0x19a0, TryCatch #33 {IOException -> 0x19a0, blocks: (B:640:0x1998, B:642:0x199c, B:646:0x19a5, B:648:0x19aa), top: B:727:0x1998 }] */
        /* JADX WARN: Code duplicated, block: B:646:0x19a5 A[Catch: IOException -> 0x19a0, TryCatch #33 {IOException -> 0x19a0, blocks: (B:640:0x1998, B:642:0x199c, B:646:0x19a5, B:648:0x19aa), top: B:727:0x1998 }] */
        /* JADX WARN: Code duplicated, block: B:648:0x19aa A[Catch: IOException -> 0x19a0, TRY_LEAVE, TryCatch #33 {IOException -> 0x19a0, blocks: (B:640:0x1998, B:642:0x199c, B:646:0x19a5, B:648:0x19aa), top: B:727:0x1998 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:403:0x11d1, please report this as an issue */
        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            BufferedInputStream bufferedInputStream;
            BufferedOutputStream bufferedOutputStream;
            String str;
            Socket socket;
            Socket socket2;
            TelephonyManager telephonyManager;
            BufferedInputStream bufferedInputStream2;
            String str2;
            String str3;
            String strB;
            int i7;
            int i8;
            Throwable th2;
            BufferedInputStream bufferedInputStream3;
            JSONObject jSONObject;
            WifiInfo connectionInfo;
            String charsString;
            String[] strArrSplit;
            Throwable th3;
            FileInputStream fileInputStream;
            byte[] bArrA;
            int i9;
            t5.a aVar;
            BufferedInputStream bufferedInputStream4;
            int i10;
            int i11;
            int i12;
            JSONObject jSONObject2;
            String str4 = ",";
            String str5 = "Socket exit!";
            try {
                bufferedInputStream = new BufferedInputStream(this.f58621b.getInputStream());
                try {
                    bufferedOutputStream = new BufferedOutputStream(this.f58621b.getOutputStream());
                    try {
                        TelephonyManager telephonyManager2 = (TelephonyManager) PackageService.I0.getSystemService(PalaceGridItemLocal.KEY_PHONE);
                        boolean z6 = true;
                        String packageName = null;
                        while (z6) {
                            try {
                                int iS = net.easyconn.server.l.s(bufferedInputStream);
                                L.d(PackageService.N0, "Receive Commmand: 0x" + Integer.toHexString(iS).toUpperCase());
                                String strValueOf = "";
                                boolean z7 = z6;
                                if (iS != 4) {
                                    if (iS == 16) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        L.d(PackageService.N0, "CMD_START_WIFI_AP, begin");
                                        WifiManager wifiManager = (WifiManager) PackageService.this.getSystemService("wifi");
                                        WifiConfiguration wifiConfigurationG0 = PackageService.this.G0(wifiManager);
                                        int wifiState = wifiManager.getWifiState();
                                        if (wifiState == 3 || wifiState == 2) {
                                            L.d(PackageService.N0, "close Wifi");
                                            wifiManager.setWifiEnabled(false);
                                        }
                                        int i13 = 0;
                                        while (true) {
                                            int wifiState2 = wifiManager.getWifiState();
                                            if (wifiState2 == 1 && i13 != 10) {
                                                if (wifiState2 != 1) {
                                                    net.easyconn.server.l.y(bufferedOutputStream, "fail");
                                                } else {
                                                    L.d(PackageService.N0, "wifi is disable now");
                                                    if (PackageService.this.N0(wifiManager)) {
                                                        int i14 = 0;
                                                        while (true) {
                                                            if (PackageService.this.J0(wifiManager) && i14 != 5) {
                                                                if (PackageService.this.J0(wifiManager)) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "true&" + wifiConfigurationG0.SSID + ContainerUtils.FIELD_DELIMITER + wifiConfigurationG0.preSharedKey + "&wpa_psk");
                                                                } else {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, DirectionsCriteria.OVERVIEW_FALSE);
                                                                }
                                                            }
                                                            L.d(PackageService.N0, "=====================> CMD_START_WIFI_AP cmd");
                                                            Thread.sleep(1000L);
                                                            i14++;
                                                        }
                                                    } else {
                                                        net.easyconn.server.l.y(bufferedOutputStream, "fail");
                                                    }
                                                }
                                            }
                                            L.d(PackageService.N0, "wifi is not disable completely");
                                            Thread.sleep(100L);
                                            i13++;
                                        }
                                    } else if (iS == 24) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str3 = str4;
                                        net.easyconn.server.l.s(bufferedInputStream2);
                                        packageName = PackageService.this.getPackageName();
                                        L.d(PackageService.N0, "carmanPkg = " + packageName);
                                        PackageService.this.p0(packageName, 24, "statis");
                                        net.easyconn.server.l.x(bufferedOutputStream, 1);
                                        z6 = z7;
                                    } else if (iS == 512) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        net.easyconn.server.l.s(bufferedInputStream2);
                                        File file = new File(ECP_C2P_CLIENT_INFO.A(PackageService.this.getApplicationContext()));
                                        if (file.exists()) {
                                            L.d(PackageService.N0, "send zipPath to rv!!");
                                            net.easyconn.server.l.y(bufferedOutputStream, file.getAbsolutePath());
                                        } else {
                                            L.d(PackageService.N0, "send null to rv!!");
                                            net.easyconn.server.l.y(bufferedOutputStream, "");
                                        }
                                    } else if (iS == 2048) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        if (this.f58622f0) {
                                            L.d(PackageService.N0, "Start receive file.");
                                            File fileR = net.easyconn.server.l.r(bufferedInputStream2, PackageService.this.f58586g0);
                                            if (fileR != null) {
                                                L.d(PackageService.N0, "Send file path to client --> " + fileR.getAbsolutePath());
                                                net.easyconn.server.l.y(bufferedOutputStream, fileR.getAbsolutePath());
                                            }
                                            L.d(PackageService.N0, "End receive file.");
                                        } else {
                                            packageName = str2;
                                            z6 = false;
                                        }
                                    } else if (iS == 4096) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        net.easyconn.server.l.y(bufferedOutputStream, PackageService.this.f58586g0);
                                    } else if (iS == 16384) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        net.easyconn.server.l.x(bufferedOutputStream, Build.VERSION.SDK_INT);
                                    } else if (iS == 8) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        L.d(PackageService.N0, "CMD_GET_HTTP_RESPONSE ==> START");
                                        String strT = net.easyconn.server.l.t(bufferedInputStream2);
                                        L.d(PackageService.N0, "CMD_GET_HTTP_RESPONSE ==> GOT REQUEST URL: " + strT);
                                        if (strT.indexOf("?q=") != -1) {
                                            strB = c(strT);
                                            if ("1".equalsIgnoreCase(PackageService.t0(strB))) {
                                                boolean unused = PackageService.S0 = false;
                                                boolean unused2 = PackageService.T0 = true;
                                                PackageService.this.f58604y0.clear();
                                            } else {
                                                boolean unused3 = PackageService.T0 = false;
                                            }
                                        } else {
                                            strB = b(strT);
                                        }
                                        L.d(PackageService.N0, "CMD_GET_HTTP_RESPONSE ==> GOT RESPONSE: " + strB);
                                        net.easyconn.server.l.y(bufferedOutputStream, strB);
                                        if ("1".equalsIgnoreCase(PackageService.t0(strB))) {
                                            boolean unused4 = PackageService.S0 = false;
                                            boolean unused5 = PackageService.T0 = true;
                                            PackageService.this.f58604y0.clear();
                                        } else {
                                            boolean unused6 = PackageService.T0 = false;
                                        }
                                    } else if (iS == 9) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        try {
                                            i7 = PackageService.I0.getPackageManager().getPackageInfo(PackageService.I0.getPackageName(), 0).versionCode;
                                        } catch (PackageManager.NameNotFoundException unused7) {
                                            i7 = 0;
                                        }
                                        net.easyconn.server.l.x(bufferedOutputStream, i7);
                                    } else if (iS == 256) {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        if (this.f58622f0) {
                                            net.easyconn.server.l.y(bufferedOutputStream, PackageService.this.A0());
                                        } else {
                                            packageName = str2;
                                            z6 = false;
                                        }
                                    } else if (iS != 257) {
                                        switch (iS) {
                                            case 32768:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                if (!PackageService.J0) {
                                                    PackageService packageService = PackageService.this;
                                                    packageService.p0(packageService.f58605z0, 22, "" + PackageService.Y0);
                                                    PackageService.J0 = true;
                                                }
                                                if (PackageService.this.C0) {
                                                    try {
                                                        if (PackageService.f58579g1.hasMessages(9)) {
                                                            PackageService.f58579g1.removeMessages(9);
                                                        }
                                                        t5.a aVar2 = PackageService.f58574b1;
                                                        if (aVar2 != null) {
                                                            aVar2.j("intoPhoneScreen", PackageService.f58573a1.format(new Date()));
                                                            Intent intent = new Intent();
                                                            intent.setAction("net.easyconn.server.CONNECT_EC");
                                                            PackageService.I0.sendBroadcast(intent);
                                                        }
                                                    } catch (JSONException e7) {
                                                        L.e(PackageService.N0, e7);
                                                    }
                                                    PackageService.this.C0 = false;
                                                }
                                                PackageService.W0 = ((PowerManager) PackageService.this.getSystemService("power")).isScreenOn() ? 1 : -1;
                                                if (PackageService.this.f58595p0 != null) {
                                                    PackageService.this.f58595p0.cancel();
                                                }
                                                PackageService.this.f58595p0 = new k(PackageService.this, null);
                                                if (PackageService.this.f58594o0 != null) {
                                                    PackageService.this.f58594o0.cancel();
                                                }
                                                PackageService.this.f58594o0 = new Timer("ReleaseWakeLock");
                                                PackageService.this.f58594o0.schedule(PackageService.this.f58595p0, 3000L);
                                                net.easyconn.server.l.x(bufferedOutputStream, PackageService.this.f58597r0 ? PackageService.W0 : 0);
                                                if (p.f58678b.get()) {
                                                    PackageService.this.E0 = 1;
                                                } else if (PackageService.this.E0 == 1) {
                                                    PackageService.this.E0 = 2;
                                                } else {
                                                    PackageService.this.E0 = 0;
                                                }
                                                net.easyconn.server.l.x(bufferedOutputStream, PackageService.this.E0);
                                                PackageService.this.f58597r0 = true;
                                                break;
                                            case com.umeng.commonsdk.internal.a.f46860f /* 32769 */:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                PackageService.this.F0();
                                                L.d(PackageService.N0, "Send: " + PackageService.Q0);
                                                net.easyconn.server.l.y(bufferedOutputStream, PackageService.Q0);
                                                break;
                                            case com.umeng.commonsdk.internal.a.f46861g /* 32770 */:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                Time time = new Time();
                                                time.setToNow();
                                                net.easyconn.server.l.y(bufferedOutputStream, time.format("%Y-%m-%d"));
                                                break;
                                            case com.umeng.commonsdk.internal.a.f46862h /* 32771 */:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                                                if (defaultAdapter == null) {
                                                    net.easyconn.server.l.y(bufferedOutputStream, "BLUE_TOOTH_DEVICE_NOT_FOUND");
                                                } else {
                                                    if (!defaultAdapter.isEnabled()) {
                                                        defaultAdapter.enable();
                                                    }
                                                    net.easyconn.server.l.y(bufferedOutputStream, defaultAdapter.getAddress());
                                                }
                                                break;
                                            case com.umeng.commonsdk.internal.a.f46863i /* 32772 */:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                Intent intent2 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                                                intent2.addFlags(268435456);
                                                PackageService.this.getApplication().startActivity(intent2);
                                                break;
                                            case 32773:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                try {
                                                    net.easyconn.server.l.y(bufferedOutputStream, f2.a.g(PackageService.I0));
                                                } catch (Throwable th4) {
                                                    L.e(PackageService.N0, th4);
                                                }
                                                break;
                                            case com.umeng.commonsdk.internal.a.f46865k /* 32774 */:
                                            case com.umeng.commonsdk.internal.a.f46866l /* 32775 */:
                                            case com.umeng.commonsdk.internal.a.f46867m /* 32776 */:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                break;
                                            case com.umeng.commonsdk.internal.a.f46868n /* 32777 */:
                                                str5 = str5;
                                                telephonyManager = telephonyManager2;
                                                bufferedInputStream2 = bufferedInputStream;
                                                str2 = packageName;
                                                str3 = str4;
                                                String strT2 = net.easyconn.server.l.t(bufferedInputStream2);
                                                L.d(PackageService.N0, "apkName = " + strT2);
                                                try {
                                                    PackageInfo packageInfo = PackageService.I0.getPackageManager().getPackageInfo(strT2, 0);
                                                    i8 = packageInfo != null ? packageInfo.versionCode : -1;
                                                    break;
                                                } catch (PackageManager.NameNotFoundException unused8) {
                                                }
                                                net.easyconn.server.l.x(bufferedOutputStream, i8);
                                                break;
                                            default:
                                                switch (iS) {
                                                    case com.umeng.commonsdk.internal.a.f46873s /* 32784 */:
                                                        str5 = str5;
                                                        telephonyManager = telephonyManager2;
                                                        bufferedInputStream2 = bufferedInputStream;
                                                        str2 = packageName;
                                                        str3 = str4;
                                                        if (net.easyconn.server.l.s(bufferedInputStream2) == net.easyconn.server.l.t(bufferedInputStream2).length() + net.easyconn.server.l.t(bufferedInputStream2).length()) {
                                                            L.e(PackageService.N0, "upload log :");
                                                        }
                                                        net.easyconn.server.l.y(bufferedOutputStream, "");
                                                        break;
                                                    case com.umeng.commonsdk.internal.a.f46874t /* 32785 */:
                                                        str5 = str5;
                                                        telephonyManager = telephonyManager2;
                                                        bufferedInputStream2 = bufferedInputStream;
                                                        str2 = packageName;
                                                        str3 = str4;
                                                        net.easyconn.server.l.x(bufferedOutputStream, PackageService.this.y0() ? 1 : 0);
                                                        break;
                                                    default:
                                                        telephonyManager = telephonyManager2;
                                                        str3 = str4;
                                                        str2 = packageName;
                                                        switch (iS) {
                                                            case com.umeng.commonsdk.internal.a.f46877w /* 32788 */:
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                WifiManager wifiManager2 = (WifiManager) PackageService.this.getSystemService("wifi");
                                                                if (PackageService.this.J0(wifiManager2)) {
                                                                    StringBuffer stringBuffer = new StringBuffer();
                                                                    String strD = d(true, stringBuffer);
                                                                    if (TextUtils.isEmpty(strD)) {
                                                                        strD = "192.168.43.1";
                                                                    }
                                                                    net.easyconn.server.l.y(bufferedOutputStream, stringBuffer.toString());
                                                                    net.easyconn.server.l.y(bufferedOutputStream, strD);
                                                                } else if (wifiManager2.getWifiState() == 3 && (connectionInfo = wifiManager2.getConnectionInfo()) != null && connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, connectionInfo.getBSSID());
                                                                    net.easyconn.server.l.y(bufferedOutputStream, Formatter.formatIpAddress(connectionInfo.getIpAddress()));
                                                                } else {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "NO_WIFI_CONN");
                                                                }
                                                                break;
                                                            case 32789:
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                String strT3 = net.easyconn.server.l.t(bufferedInputStream2);
                                                                try {
                                                                    PackageInfo packageInfo2 = PackageService.I0.getPackageManager().getPackageInfo(strT3, 64);
                                                                    charsString = packageInfo2 != null ? packageInfo2.signatures[0].toCharsString() : null;
                                                                    try {
                                                                        L.v(PackageService.N0, "apkName:" + strT3);
                                                                        L.v(PackageService.N0, "signa" + charsString);
                                                                        break;
                                                                    } catch (PackageManager.NameNotFoundException unused9) {
                                                                    }
                                                                } catch (PackageManager.NameNotFoundException unused10) {
                                                                    charsString = null;
                                                                }
                                                                net.easyconn.server.l.y(bufferedOutputStream, charsString);
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.f46878x /* 32790 */:
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                String strT4 = net.easyconn.server.l.t(bufferedInputStream2);
                                                                if ("ro.product.manufacturer".equalsIgnoreCase(strT4)) {
                                                                    strValueOf = Build.MANUFACTURER;
                                                                } else if ("ro.product.model".equalsIgnoreCase(strT4)) {
                                                                    strValueOf = Build.MODEL;
                                                                } else if ("ro.build.version.sdk".equalsIgnoreCase(strT4)) {
                                                                    strValueOf = String.valueOf(Build.VERSION.SDK_INT);
                                                                }
                                                                net.easyconn.server.l.y(bufferedOutputStream, strValueOf);
                                                                String strT5 = net.easyconn.server.l.t(bufferedInputStream2);
                                                                L.d(PackageService.N0, "Start activity:" + strT5);
                                                                try {
                                                                    strArrSplit = strT5.split("/");
                                                                    if (strArrSplit.length == 2) {
                                                                        String str6 = strArrSplit[0];
                                                                        ComponentName componentName = new ComponentName(str6, str6 + strArrSplit[1]);
                                                                        Intent intent3 = new Intent();
                                                                        intent3.setFlags(268435456);
                                                                        intent3.setComponent(componentName);
                                                                        PackageService.this.startActivity(intent3);
                                                                    }
                                                                } catch (Exception e8) {
                                                                    L.e(PackageService.N0, e8);
                                                                    net.easyconn.server.l.x(bufferedOutputStream, -1);
                                                                }
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.f46879y /* 32791 */:
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                String strT6 = net.easyconn.server.l.t(bufferedInputStream2);
                                                                L.d(PackageService.N0, "Start activity:" + strT6);
                                                                strArrSplit = strT6.split("/");
                                                                if (strArrSplit.length == 2) {
                                                                    String str7 = strArrSplit[0];
                                                                    ComponentName componentName2 = new ComponentName(str7, str7 + strArrSplit[1]);
                                                                    Intent intent4 = new Intent();
                                                                    intent4.setFlags(268435456);
                                                                    intent4.setComponent(componentName2);
                                                                    PackageService.this.startActivity(intent4);
                                                                }
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.f46880z /* 32792 */:
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                L.v(PackageService.N0, "[wifi] CMD_GET_TOKEN start! ");
                                                                File file2 = new File("///data/local/tmp/net_easyconn_pub.key");
                                                                if (file2.exists()) {
                                                                    int length = (int) file2.length();
                                                                    byte[] bArr = new byte[length];
                                                                    try {
                                                                        fileInputStream = new FileInputStream(file2);
                                                                        try {
                                                                            fileInputStream.read(bArr, 0, length);
                                                                            fileInputStream.close();
                                                                        } catch (FileNotFoundException unused11) {
                                                                            if (fileInputStream != null) {
                                                                            }
                                                                            bArrA = net.easyconn.server.i.a(net.easyconn.server.l.q(bufferedInputStream2, net.easyconn.server.l.s(bufferedInputStream2)), bArr);
                                                                            if (bArrA == null) {
                                                                                this.f58622f0 = false;
                                                                                L.d(PackageService.N0, "[wifi]:decryptforwifi false");
                                                                                packageName = str2;
                                                                                z6 = false;
                                                                                str4 = str3;
                                                                                str5 = str5;
                                                                                bufferedInputStream = bufferedInputStream2;
                                                                                telephonyManager2 = telephonyManager;
                                                                            } else {
                                                                                int i15 = Integer.parseInt(PackageService.this.z0(bArrA).substring(0, 7), 16);
                                                                                PackageService.this.f58592m0 = i15;
                                                                                byte[] bArrC = net.easyconn.server.i.c(net.easyconn.server.l.n(i15), bArr);
                                                                                net.easyconn.server.l.x(bufferedOutputStream, bArrC.length);
                                                                                bufferedOutputStream.write(bArrC);
                                                                                bufferedOutputStream.flush();
                                                                                this.f58622f0 = true;
                                                                                packageName = str2;
                                                                                z6 = z7;
                                                                                str4 = str3;
                                                                                str5 = str5;
                                                                                bufferedInputStream = bufferedInputStream2;
                                                                                telephonyManager2 = telephonyManager;
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            th3 = th5;
                                                                            if (fileInputStream == null) {
                                                                                throw th3;
                                                                            }
                                                                            fileInputStream.close();
                                                                            throw th3;
                                                                        }
                                                                    } catch (FileNotFoundException unused12) {
                                                                        fileInputStream = null;
                                                                    } catch (Throwable th6) {
                                                                        th3 = th6;
                                                                        fileInputStream = null;
                                                                    }
                                                                    fileInputStream.close();
                                                                    bArrA = net.easyconn.server.i.a(net.easyconn.server.l.q(bufferedInputStream2, net.easyconn.server.l.s(bufferedInputStream2)), bArr);
                                                                    if (bArrA == null) {
                                                                        this.f58622f0 = false;
                                                                        L.d(PackageService.N0, "[wifi]:decryptforwifi false");
                                                                    } else {
                                                                        int i16 = Integer.parseInt(PackageService.this.z0(bArrA).substring(0, 7), 16);
                                                                        PackageService.this.f58592m0 = i16;
                                                                        byte[] bArrC2 = net.easyconn.server.i.c(net.easyconn.server.l.n(i16), bArr);
                                                                        net.easyconn.server.l.x(bufferedOutputStream, bArrC2.length);
                                                                        bufferedOutputStream.write(bArrC2);
                                                                        bufferedOutputStream.flush();
                                                                        this.f58622f0 = true;
                                                                    }
                                                                } else {
                                                                    L.d(PackageService.N0, "[wifi]pubKey not exist!");
                                                                    this.f58622f0 = false;
                                                                }
                                                                packageName = str2;
                                                                z6 = false;
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.A /* 32793 */:
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                if (Protocol.DEFAULT_HOST.equalsIgnoreCase(this.f58621b.getInetAddress().getHostAddress())) {
                                                                    int iS2 = net.easyconn.server.l.s(bufferedInputStream2);
                                                                    if (PackageService.this.f58592m0 != iS2) {
                                                                        boolean zA = PackageService.a(iS2);
                                                                        this.f58622f0 = zA;
                                                                        if (!zA) {
                                                                            net.easyconn.server.l.x(bufferedOutputStream, 2);
                                                                            Thread.sleep(5000L);
                                                                            L.d(PackageService.N0, "[wifi]Auth NG to RV ! this : " + Integer.toHexString(PackageService.this.f58592m0) + "!= " + Integer.toHexString(iS2));
                                                                            int i17 = this.f58623g0 + 1;
                                                                            this.f58623g0 = i17;
                                                                            if (i17 > 3) {
                                                                                z6 = false;
                                                                            }
                                                                            packageName = str2;
                                                                        } else {
                                                                            net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                        }
                                                                    } else {
                                                                        this.f58622f0 = true;
                                                                        net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                        L.d(PackageService.N0, "[wifi]Auth OK to RV !");
                                                                    }
                                                                    z6 = z7;
                                                                    packageName = str2;
                                                                }
                                                                break;
                                                            case 32794:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                try {
                                                                    L.d(PackageService.N0, "[update] CMD_GET_UPDATEFILE start");
                                                                    File file3 = new File(PackageService.this.f58586g0 + "/version.txt");
                                                                    File file4 = new File(PackageService.this.f58586g0 + "/test.apk");
                                                                    if (file3.exists() && file4.exists()) {
                                                                        net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                        net.easyconn.server.l.w(bufferedOutputStream, file3);
                                                                        net.easyconn.server.l.w(bufferedOutputStream, file4);
                                                                        bufferedInputStream2 = bufferedInputStream3;
                                                                    } else {
                                                                        net.easyconn.server.l.x(bufferedOutputStream, 0);
                                                                        bufferedInputStream2 = bufferedInputStream3;
                                                                        try {
                                                                            File fileR2 = net.easyconn.server.l.r(bufferedInputStream2, PackageService.this.f58586g0);
                                                                            if (fileR2 != null) {
                                                                                L.d(PackageService.N0, "Send file path to client --> " + fileR2.getAbsolutePath());
                                                                                net.easyconn.server.l.y(bufferedOutputStream, fileR2.getAbsolutePath());
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th2 = th7;
                                                                            th = th2;
                                                                            bufferedInputStream = bufferedInputStream2;
                                                                            str5 = str5;
                                                                            try {
                                                                                try {
                                                                                    socket2 = this.f58621b;
                                                                                    if (socket2 != null) {
                                                                                        this.f58621b.close();
                                                                                        this.f58621b = null;
                                                                                    }
                                                                                    L.e(PackageService.N0, th);
                                                                                } catch (IOException e9) {
                                                                                    L.e(PackageService.N0, e9);
                                                                                }
                                                                                try {
                                                                                    socket = this.f58621b;
                                                                                    if (socket != null) {
                                                                                        socket.close();
                                                                                    }
                                                                                    if (bufferedInputStream != null) {
                                                                                        bufferedInputStream.close();
                                                                                    }
                                                                                    if (bufferedOutputStream != null) {
                                                                                        bufferedOutputStream.close();
                                                                                    }
                                                                                } catch (IOException e10) {
                                                                                    L.e(PackageService.N0, e10.getMessage());
                                                                                }
                                                                                str = PackageService.N0;
                                                                                L.d(str, str5);
                                                                            } catch (Throwable th8) {
                                                                                try {
                                                                                    Socket socket3 = this.f58621b;
                                                                                    if (socket3 != null) {
                                                                                        socket3.close();
                                                                                    }
                                                                                    if (bufferedInputStream != null) {
                                                                                        bufferedInputStream.close();
                                                                                    }
                                                                                    if (bufferedOutputStream != null) {
                                                                                        bufferedOutputStream.close();
                                                                                    }
                                                                                    break;
                                                                                } catch (IOException e11) {
                                                                                    L.e(PackageService.N0, e11.getMessage());
                                                                                }
                                                                                L.d(PackageService.N0, str5);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    th2 = th9;
                                                                    bufferedInputStream2 = bufferedInputStream3;
                                                                    th = th2;
                                                                    bufferedInputStream = bufferedInputStream2;
                                                                    str5 = str5;
                                                                    socket2 = this.f58621b;
                                                                    if (socket2 != null) {
                                                                        this.f58621b.close();
                                                                        this.f58621b = null;
                                                                    }
                                                                    L.e(PackageService.N0, th);
                                                                    socket = this.f58621b;
                                                                    if (socket != null) {
                                                                        socket.close();
                                                                    }
                                                                    if (bufferedInputStream != null) {
                                                                        bufferedInputStream.close();
                                                                    }
                                                                    if (bufferedOutputStream != null) {
                                                                        bufferedOutputStream.close();
                                                                    }
                                                                    str = PackageService.N0;
                                                                    L.d(str, str5);
                                                                }
                                                                break;
                                                            case 32795:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                L.d(PackageService.N0, "[carmanFlag]dataLenth = " + net.easyconn.server.l.s(bufferedInputStream3) + ".modeId=" + net.easyconn.server.l.s(bufferedInputStream3));
                                                                StringBuilder sb = new StringBuilder();
                                                                sb.append(PackageService.this.f58586g0);
                                                                sb.append("/net_easyconn_machinecfg.json");
                                                                JSONObject jSONObject3 = new JSONObject(t5.c.g(sb.toString()));
                                                                int i18 = 0;
                                                                while (true) {
                                                                    if (i18 < jSONObject3.getJSONObject("context").getJSONArray("channels").length()) {
                                                                        JSONObject jSONObject4 = new JSONObject(jSONObject3.getJSONObject("context").getJSONArray("channels").get(i18).toString());
                                                                        if (Integer.valueOf(jSONObject4.getString("code")).intValue() == PackageService.X0) {
                                                                            i9 = jSONObject4.getInt("is_push");
                                                                        } else {
                                                                            i18++;
                                                                        }
                                                                    } else {
                                                                        i9 = 1;
                                                                    }
                                                                }
                                                                L.d(PackageService.N0, "isPush = " + i9);
                                                                net.easyconn.server.l.x(bufferedOutputStream, i9);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32796:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.y(bufferedOutputStream, ((WifiManager) PackageService.I0.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress());
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32797:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                try {
                                                                    if (ContextCompat.checkSelfPermission(PackageService.I0, "android.permission.READ_PHONE_STATE") != 0) {
                                                                        net.easyconn.server.l.y(bufferedOutputStream, "");
                                                                    } else {
                                                                        net.easyconn.server.l.y(bufferedOutputStream, telephonyManager == null ? "" : telephonyManager.getSubscriberId());
                                                                    }
                                                                } catch (Throwable unused13) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "");
                                                                }
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32798:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                try {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, telephonyManager == null ? "" : telephonyManager.getLine1Number());
                                                                } catch (Throwable unused14) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "");
                                                                }
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32799:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                String simOperator = telephonyManager.getSimOperator();
                                                                if (simOperator.equals("46000") || simOperator.equals("46002") || simOperator.equals("46007")) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, EasyDriveProp.CMCC);
                                                                } else if (simOperator.equals("46001")) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, EasyDriveProp.CUCC);
                                                                } else if (simOperator.equals("46003")) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, EasyDriveProp.CTCC);
                                                                } else {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "error");
                                                                }
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.B /* 32800 */:
                                                            case com.umeng.commonsdk.internal.a.D /* 32802 */:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.C /* 32801 */:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                Location locationB0 = PackageService.B0(PackageService.I0);
                                                                PackageService.B0(PackageService.I0);
                                                                net.easyconn.server.l.y(bufferedOutputStream, PackageService.u0(PackageService.I0, locationB0.getLatitude(), locationB0.getLongitude()));
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.E /* 32803 */:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                Location locationB1 = PackageService.B0(PackageService.I0);
                                                                net.easyconn.server.l.y(bufferedOutputStream, Double.toString(locationB1.getLatitude()));
                                                                net.easyconn.server.l.y(bufferedOutputStream, Double.toString(locationB1.getLongitude()));
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.F /* 32804 */:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                L.d(PackageService.N0, "CMD_GET_START_CARMANFLAG start");
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case com.umeng.commonsdk.internal.a.G /* 32805 */:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.x(bufferedOutputStream, PackageService.I0() ? 1 : 0);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32806:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                L.d(PackageService.N0, "CMD_GET_UUID_FORWE start.");
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                String string = PackageService.this.s0(net.easyconn.server.d.f58653a + "v1.0/yl-uuid.json", "").getJSONObject("context").getString("uuid");
                                                                if (string != null) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, string);
                                                                } else {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "error");
                                                                }
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32807:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                L.d(PackageService.N0, "CMD_CHECK_UUID_FORWE start.");
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                String strT7 = net.easyconn.server.l.t(bufferedInputStream3);
                                                                JSONObject jSONObject5 = new JSONObject();
                                                                JSONObject jSONObject6 = new JSONObject();
                                                                jSONObject6.put("uuid", strT7);
                                                                jSONObject6.put("time", PackageService.f58573a1.format(new Date()));
                                                                jSONObject5.put("context", jSONObject6);
                                                                t5.a aVar3 = PackageService.f58574b1;
                                                                if (aVar3 != null) {
                                                                    strValueOf = aVar3.f(jSONObject5);
                                                                }
                                                                net.easyconn.server.l.y(bufferedOutputStream, strValueOf);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32808:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                L.d(PackageService.N0, "CMD_GET_ECINFO_FORSTATS start");
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                String strT8 = net.easyconn.server.l.t(bufferedInputStream3);
                                                                L.d(PackageService.N0, "getStr = " + strT8);
                                                                net.easyconn.server.l.x(bufferedOutputStream, strT8 == null ? 0 : 1);
                                                                if (strT8 != null && (aVar = PackageService.f58574b1) != null) {
                                                                    aVar.o(strT8);
                                                                }
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32809:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                L.d(PackageService.N0, "CMD_LET_SCREEN_ON start");
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) PackageService.I0.getSystemService("power")).newWakeLock(268435462, PackageService.N0);
                                                                wakeLockNewWakeLock.acquire();
                                                                wakeLockNewWakeLock.release();
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32810:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.x(bufferedOutputStream, e() ? 1 : 0);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32811:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32812:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.x(bufferedOutputStream, PackageService.W0);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32813:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                PackageService packageService2 = PackageService.this;
                                                                packageService2.f58589j0 = true;
                                                                SharedPreferences.Editor editorEdit = packageService2.f58600u0.edit();
                                                                editorEdit.putBoolean("mLandScapeEnable", true);
                                                                editorEdit.apply();
                                                                L.d(PackageService.N0, "CMD_LANDSCAPE_LOCK_ENABLE start");
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32814:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                PackageService packageService3 = PackageService.this;
                                                                packageService3.f58589j0 = false;
                                                                SharedPreferences.Editor editorEdit2 = packageService3.f58600u0.edit();
                                                                editorEdit2.putBoolean("mLandScapeEnable", false);
                                                                editorEdit2.apply();
                                                                L.d(PackageService.N0, "CMD_LANDSCAPE_LOCK_DISABLE start");
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32815:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.y(bufferedOutputStream, "ack");
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32816:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                L.d(PackageService.N0, "CMD_GET_SCREEN_STATS start");
                                                                net.easyconn.server.l.x(bufferedOutputStream, PackageService.this.getResources().getConfiguration().orientation);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32817:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                PackageService.this.A0 = net.easyconn.server.l.s(bufferedInputStream3);
                                                                PackageService.X0 = net.easyconn.server.l.s(bufferedInputStream3);
                                                                PackageService.this.B0 = net.easyconn.server.l.s(bufferedInputStream3);
                                                                try {
                                                                    int iS3 = net.easyconn.server.l.s(bufferedInputStream3);
                                                                    if (PackageService.Y0 != iS3) {
                                                                        PackageService.Y0 = iS3;
                                                                        PackageService packageService4 = PackageService.this;
                                                                        packageService4.p0(packageService4.f58605z0, 22, "" + PackageService.Y0);
                                                                    }
                                                                    break;
                                                                } catch (Throwable unused15) {
                                                                }
                                                                String str8 = PackageService.N0;
                                                                StringBuilder sb2 = new StringBuilder();
                                                                sb2.append("CMD_GET_USING_STDCARMAN:");
                                                                sb2.append(PackageService.this.f58605z0);
                                                                str3 = str3;
                                                                sb2.append(str3);
                                                                sb2.append(PackageService.this.A0);
                                                                sb2.append(str3);
                                                                sb2.append(PackageService.X0);
                                                                sb2.append(str3);
                                                                sb2.append(PackageService.this.B0);
                                                                sb2.append(str3);
                                                                sb2.append(PackageService.Y0);
                                                                L.d(str8, sb2.toString());
                                                                JSONObject jSONObject7 = new JSONObject();
                                                                jSONObject7.put("channel", PackageService.X0);
                                                                jSONObject7.put("carmanpkg_name", PackageService.this.f58605z0);
                                                                t5.c.h(PackageService.this.f58603x0, jSONObject7.toString(), false);
                                                                net.easyconn.server.l.x(bufferedOutputStream, 0);
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32818:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                PackageService packageService5 = PackageService.this;
                                                                packageService5.p0(packageService5.getPackageName(), 2, null);
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                str3 = str3;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32819:
                                                                str5 = str5;
                                                                bufferedInputStream4 = bufferedInputStream;
                                                                net.easyconn.server.l.s(bufferedInputStream4);
                                                                int iS4 = net.easyconn.server.l.s(bufferedInputStream4);
                                                                L.d(PackageService.N0, "limitMode =" + iS4);
                                                                packageName = PackageService.this.getPackageName();
                                                                L.d(PackageService.N0, "carmanPkg =" + packageName);
                                                                PackageService.this.p0(packageName, 3, iS4 + "");
                                                                if (iS4 == 0) {
                                                                    net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                } else {
                                                                    PackageService.this.P0(packageName, "0", PackageService.X0 + "", PackageService.this.B0 + "", PackageService.Y0 + "");
                                                                    net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                }
                                                                z6 = z7;
                                                                str3 = str3;
                                                                bufferedInputStream2 = bufferedInputStream4;
                                                                break;
                                                            case 32820:
                                                                str5 = str5;
                                                                bufferedInputStream4 = bufferedInputStream;
                                                                L.d(PackageService.N0, "CMD_PRESS_HOMEKEY start");
                                                                net.easyconn.server.l.s(bufferedInputStream4);
                                                                packageName = PackageService.this.getPackageName();
                                                                L.d(PackageService.N0, "carmanPkg=" + packageName);
                                                                PackageService.this.p0(packageName, 4, null);
                                                                PackageService.this.P0(packageName, "0", PackageService.X0 + "", PackageService.this.B0 + "", PackageService.Y0 + "");
                                                                net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                z6 = z7;
                                                                str3 = str3;
                                                                bufferedInputStream2 = bufferedInputStream4;
                                                                break;
                                                            case 32821:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.x(bufferedOutputStream, !PackageService.this.b() ? 1 : 0);
                                                                str3 = str3;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32822:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                str2 = str2;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.x(bufferedOutputStream, !PackageService.this.b() ? 1 : 0);
                                                                str3 = str3;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32823:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                L.d(PackageService.N0, "startMode = 0");
                                                                PackageService.this.p0(str2, 5, null);
                                                                boolean zB = PackageService.this.b();
                                                                net.easyconn.server.l.x(bufferedOutputStream, !zB ? 1 : 0);
                                                                int i19 = PackageService.X0;
                                                                if (i19 != 88880001 || i19 != 88860001 || i19 != 88830001) {
                                                                    str2 = str2;
                                                                    if (!zB) {
                                                                        PackageService.this.P0(str2, "0", PackageService.X0 + "", PackageService.this.B0 + "", PackageService.Y0 + "");
                                                                    }
                                                                } else if (zB) {
                                                                    str2 = str2;
                                                                } else {
                                                                    str2 = str2;
                                                                    PackageService.this.P0(str2, "0", PackageService.X0 + "", PackageService.this.B0 + "", PackageService.Y0 + "");
                                                                }
                                                                str3 = str3;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32824:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                if (net.easyconn.server.l.s(bufferedInputStream3) != 0) {
                                                                    if (PackageService.this.f58601v0 == 0 || PackageService.this.f58602w0 != 0) {
                                                                        Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness", PackageService.this.f58601v0);
                                                                        i10 = 1;
                                                                        Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness_mode", 1);
                                                                    } else {
                                                                        Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness", PackageService.this.f58601v0);
                                                                        PackageService.this.f58601v0 = 0;
                                                                    }
                                                                    net.easyconn.server.l.x(bufferedOutputStream, i10);
                                                                    str3 = str3;
                                                                    str2 = str2;
                                                                    bufferedInputStream2 = bufferedInputStream3;
                                                                } else {
                                                                    PackageService packageService6 = PackageService.this;
                                                                    packageService6.f58601v0 = Settings.System.getInt(packageService6.getContentResolver(), "screen_brightness");
                                                                    PackageService packageService7 = PackageService.this;
                                                                    packageService7.f58602w0 = Settings.System.getInt(packageService7.getContentResolver(), "screen_brightness_mode");
                                                                    Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness_mode", 0);
                                                                    Settings.System.putInt(PackageService.this.getContentResolver(), "screen_brightness", 0);
                                                                }
                                                                i10 = 1;
                                                                net.easyconn.server.l.x(bufferedOutputStream, i10);
                                                                str3 = str3;
                                                                str2 = str2;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32825:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.y(bufferedOutputStream, new File(PackageService.this.f58586g0 + "/net_easyconn_blacklist.json").exists() ? t5.c.g(PackageService.this.f58586g0 + "/net_easyconn_blacklist.json") : PackageService.this.w0("net_easyconn_blacklist"));
                                                                str3 = str3;
                                                                str2 = str2;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32826:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                net.easyconn.server.l.y(bufferedOutputStream, Build.MODEL);
                                                                net.easyconn.server.l.y(bufferedOutputStream, Build.VERSION.SDK);
                                                                str3 = str3;
                                                                str2 = str2;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32827:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                BluetoothAdapter defaultAdapter2 = BluetoothAdapter.getDefaultAdapter();
                                                                if (defaultAdapter2 == null) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "BLUE_TOOTH_DEVICE_NOT_FOUND");
                                                                } else {
                                                                    if (!defaultAdapter2.isEnabled()) {
                                                                        defaultAdapter2.enable();
                                                                        PackageService.this.f58599t0 = true;
                                                                    }
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "BLUE_TOOTH_DEVICE_OPEN");
                                                                }
                                                                str3 = str3;
                                                                str2 = str2;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32828:
                                                                str5 = str5;
                                                                bufferedInputStream3 = bufferedInputStream;
                                                                net.easyconn.server.l.s(bufferedInputStream3);
                                                                Intent intent5 = new Intent();
                                                                intent5.setAction("android.intent.action.MEDIA_BUTTON");
                                                                intent5.putExtra("EC_KEY_CODE", "pause");
                                                                PackageService.this.sendBroadcast(intent5);
                                                                str3 = str3;
                                                                str2 = str2;
                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                break;
                                                            case 32829:
                                                                try {
                                                                    L.d(PackageService.N0, "CMD_CHECK_UPDATE start");
                                                                    File file5 = new File(PackageService.this.f58586g0 + "/net_easyconn_ecupdate.json");
                                                                    str5 = str5;
                                                                    try {
                                                                        L.d(PackageService.N0, "CMD_CHECK_UPDATE dataLength =" + net.easyconn.server.l.s(bufferedInputStream));
                                                                        int iS5 = net.easyconn.server.l.s(bufferedInputStream);
                                                                        L.d(PackageService.N0, "CMD_CHECK_UPDATE osType =" + iS5);
                                                                        int unused16 = PackageService.f58577e1 = iS5;
                                                                        SharedPreferences.Editor editorEdit3 = PackageService.this.f58600u0.edit();
                                                                        editorEdit3.putInt("mPlatformType", iS5);
                                                                        editorEdit3.commit();
                                                                        int iS6 = net.easyconn.server.l.s(bufferedInputStream);
                                                                        String str9 = PackageService.N0;
                                                                        StringBuilder sb3 = new StringBuilder();
                                                                        BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream;
                                                                        try {
                                                                            sb3.append("CMD_CHECK_UPDATE machineID =");
                                                                            sb3.append(iS6);
                                                                            L.d(str9, sb3.toString());
                                                                            int iS7 = net.easyconn.server.l.s(bufferedInputStream);
                                                                            L.d(PackageService.N0, "CMD_CHECK_UPDATE versionCode =" + iS7);
                                                                            String strT9 = net.easyconn.server.l.t(bufferedInputStream);
                                                                            L.d(PackageService.N0, "CMD_CHECK_UPDATE versionName =" + strT9);
                                                                            String strT10 = net.easyconn.server.l.t(bufferedInputStream);
                                                                            String str10 = PackageService.N0;
                                                                            StringBuilder sb4 = new StringBuilder();
                                                                            bufferedInputStream3 = bufferedInputStream;
                                                                            try {
                                                                                sb4.append("CMD_CHECK_UPDATE packName =");
                                                                                sb4.append(strT10);
                                                                                L.d(str10, sb4.toString());
                                                                                String strG = t5.c.g(PackageService.this.f58586g0 + "/net_easyconn_devicesInfo.json");
                                                                                L.d(PackageService.N0, "retJson: " + strG);
                                                                                if ("".equalsIgnoreCase(strG)) {
                                                                                    try {
                                                                                        jSONObject = new JSONObject();
                                                                                    } catch (Throwable th10) {
                                                                                        th = th10;
                                                                                        str5 = str5;
                                                                                        bufferedOutputStream = bufferedOutputStream2;
                                                                                        bufferedInputStream = bufferedInputStream3;
                                                                                        socket2 = this.f58621b;
                                                                                        if (socket2 != null) {
                                                                                            this.f58621b.close();
                                                                                            this.f58621b = null;
                                                                                        }
                                                                                        L.e(PackageService.N0, th);
                                                                                        socket = this.f58621b;
                                                                                        if (socket != null) {
                                                                                            socket.close();
                                                                                        }
                                                                                        if (bufferedInputStream != null) {
                                                                                            bufferedInputStream.close();
                                                                                        }
                                                                                        if (bufferedOutputStream != null) {
                                                                                            bufferedOutputStream.close();
                                                                                        }
                                                                                        str = PackageService.N0;
                                                                                        L.d(str, str5);
                                                                                    }
                                                                                } else {
                                                                                    jSONObject = new JSONObject(strG);
                                                                                }
                                                                                jSONObject.put("platform", iS5);
                                                                                jSONObject.put("version_code", iS7);
                                                                                jSONObject.put("version_name", strT9);
                                                                                jSONObject.put("package_name", strT10);
                                                                                File file6 = new File(PackageService.this.f58586g0 + "/net_easyconn_devicesInfo.json");
                                                                                t5.c.h(file6, jSONObject.toString(), false);
                                                                                L.d(PackageService.N0, "CMD_CHECK_UPDATE write deviceinfo ok file: " + file6.getAbsolutePath() + "\n" + jSONObject.toString(2));
                                                                                JSONObject jSONObject8 = new JSONObject();
                                                                                jSONObject8.put("version_code", iS7);
                                                                                jSONObject8.put("version_name", strT9);
                                                                                jSONObject8.put("package_name", strT10);
                                                                                jSONObject8.put("channel", iS6);
                                                                                File file7 = new File(PackageService.this.f58586g0 + "/net_easyconn_update_5.0.json");
                                                                                t5.c.h(file7, jSONObject8.toString(), false);
                                                                                L.d(PackageService.N0, "CMD_CHECK_UPDATE write updateInfo ok file: " + file7.getAbsolutePath() + "\n" + jSONObject8.toString(2));
                                                                                L.d(PackageService.N0, "CMD_CHECK_UPDATE versionName：" + strT9 + " mEasyConnVersion: " + PackageService.Z0);
                                                                                if (!TextUtils.isEmpty(strT9) && (TextUtils.isEmpty(PackageService.Z0) || !strT9.equalsIgnoreCase(PackageService.Z0))) {
                                                                                    String unused17 = PackageService.Z0 = strT9;
                                                                                    PackageService.this.sendBroadcast(new Intent("easyconn_version_update").putExtra("easyconn_version", PackageService.Z0));
                                                                                }
                                                                                t5.a aVar4 = PackageService.f58574b1;
                                                                                JSONObject jSONObjectE = aVar4 == null ? null : aVar4.e(null, strT10, iS6, strT9, iS7);
                                                                                L.d(PackageService.N0, "CMD_CHECK_UPDATE checkECupdate2 jsonRet：" + jSONObjectE);
                                                                                if (jSONObjectE == null) {
                                                                                    if (file5.exists()) {
                                                                                        JSONObject jSONObject9 = new JSONObject(t5.c.g(PackageService.this.f58586g0 + "/net_easyconn_ecupdate.json"));
                                                                                        if (iS7 < Integer.valueOf(jSONObject9.optJSONObject("context").optJSONObject("client_version").optString("version_code")).intValue()) {
                                                                                            if (net.easyconn.server.l.g(iS5 == 0 ? "Easyconnected.apk" : "Easyconnected.zip", jSONObject9.optJSONObject("context").optJSONObject("client_version"))) {
                                                                                                L.d(PackageService.N0, "CMD_CHECK_UPDATE send install 1");
                                                                                                bufferedOutputStream = bufferedOutputStream2;
                                                                                                try {
                                                                                                    net.easyconn.server.l.y(bufferedOutputStream, EasyDriveProp.APP_INSTALL);
                                                                                                    net.easyconn.server.l.y(bufferedOutputStream, jSONObject9.toString());
                                                                                                } catch (Throwable th11) {
                                                                                                    th = th11;
                                                                                                    th = th;
                                                                                                    str5 = str5;
                                                                                                    bufferedInputStream = bufferedInputStream3;
                                                                                                    socket2 = this.f58621b;
                                                                                                    if (socket2 != null) {
                                                                                                        this.f58621b.close();
                                                                                                        this.f58621b = null;
                                                                                                    }
                                                                                                    L.e(PackageService.N0, th);
                                                                                                    socket = this.f58621b;
                                                                                                    if (socket != null) {
                                                                                                        socket.close();
                                                                                                    }
                                                                                                    if (bufferedInputStream != null) {
                                                                                                        bufferedInputStream.close();
                                                                                                    }
                                                                                                    if (bufferedOutputStream != null) {
                                                                                                        bufferedOutputStream.close();
                                                                                                    }
                                                                                                    str = PackageService.N0;
                                                                                                    L.d(str, str5);
                                                                                                }
                                                                                            }
                                                                                            str3 = str3;
                                                                                            str2 = str2;
                                                                                            bufferedInputStream2 = bufferedInputStream3;
                                                                                        }
                                                                                    }
                                                                                    bufferedOutputStream = bufferedOutputStream2;
                                                                                    L.d(PackageService.N0, "CMD_CHECK_UPDATE send error");
                                                                                    net.easyconn.server.l.y(bufferedOutputStream, "error");
                                                                                    break;
                                                                                } else {
                                                                                    bufferedOutputStream = bufferedOutputStream2;
                                                                                    if ("0".equals(jSONObjectE.getString("code")) && jSONObjectE.has("context")) {
                                                                                        if (net.easyconn.server.l.g(iS5 == 0 ? "Easyconnected.apk" : "Easyconnected.zip", jSONObjectE.optJSONObject("context").optJSONObject("client_version"))) {
                                                                                            L.d(PackageService.N0, "CMD_CHECK_UPDATE send install 2");
                                                                                            net.easyconn.server.l.y(bufferedOutputStream, EasyDriveProp.APP_INSTALL);
                                                                                            File file8 = new File(PackageService.this.getDir("my-bins", 0).getAbsolutePath() + "/net_easyconn_update_5.0.json");
                                                                                            JSONObject jSONObject10 = new JSONObject();
                                                                                            JSONObject jSONObject11 = new JSONObject(t5.c.g(file8.getAbsolutePath()));
                                                                                            jSONObject10.put("new_version_name", jSONObjectE.getJSONObject("context").getJSONObject("client_version").getString("version_name"));
                                                                                            jSONObject10.put("version_name", jSONObject11.getString("version_name"));
                                                                                            jSONObject10.put("version_code", jSONObject11.getInt("version_code"));
                                                                                            jSONObject10.put("package_name", jSONObject11.getString("package_name"));
                                                                                            jSONObject10.put("channel", jSONObject11.getInt("channel"));
                                                                                            t5.c.h(file8, jSONObject10.toString(), false);
                                                                                            PackageService.this.sendBroadcast(new Intent("easyconn_version_has_update").putExtra("version_name", jSONObjectE.getJSONObject("context").getJSONObject("client_version").getString("version_name")));
                                                                                        } else {
                                                                                            String str11 = PackageService.f58578f1 == 1 ? "downloading" : "update";
                                                                                            L.d(PackageService.N0, "CMD_CHECK_UPDATE send update 1 mEcDownloadStatus: " + str11);
                                                                                            net.easyconn.server.l.y(bufferedOutputStream, str11);
                                                                                        }
                                                                                        net.easyconn.server.l.y(bufferedOutputStream, jSONObjectE.toString());
                                                                                        t5.c.h(file5, jSONObjectE.toString(), false);
                                                                                    } else if (!"0".equals(jSONObjectE.getString("code")) || jSONObjectE.has("context")) {
                                                                                        L.d(PackageService.N0, "CMD_CHECK_UPDATE send error");
                                                                                        net.easyconn.server.l.y(bufferedOutputStream, "error");
                                                                                    } else {
                                                                                        L.d(PackageService.N0, "CMD_CHECK_UPDATE send noupdate 1");
                                                                                        net.easyconn.server.l.y(bufferedOutputStream, "noupdate");
                                                                                    }
                                                                                }
                                                                                PackageService.K0();
                                                                                str3 = str3;
                                                                                str2 = str2;
                                                                                bufferedInputStream2 = bufferedInputStream3;
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                bufferedOutputStream = bufferedOutputStream2;
                                                                                th = th;
                                                                                str5 = str5;
                                                                                bufferedInputStream = bufferedInputStream3;
                                                                                socket2 = this.f58621b;
                                                                                if (socket2 != null) {
                                                                                    this.f58621b.close();
                                                                                    this.f58621b = null;
                                                                                }
                                                                                L.e(PackageService.N0, th);
                                                                                socket = this.f58621b;
                                                                                if (socket != null) {
                                                                                    socket.close();
                                                                                }
                                                                                if (bufferedInputStream != null) {
                                                                                    bufferedInputStream.close();
                                                                                }
                                                                                if (bufferedOutputStream != null) {
                                                                                    bufferedOutputStream.close();
                                                                                }
                                                                                str = PackageService.N0;
                                                                                L.d(str, str5);
                                                                            }
                                                                        } catch (Throwable th13) {
                                                                            th = th13;
                                                                            bufferedOutputStream = bufferedOutputStream2;
                                                                            th = th;
                                                                            str5 = str5;
                                                                            socket2 = this.f58621b;
                                                                            if (socket2 != null && !socket2.isClosed()) {
                                                                                this.f58621b.close();
                                                                                this.f58621b = null;
                                                                            }
                                                                            L.e(PackageService.N0, th);
                                                                            socket = this.f58621b;
                                                                            if (socket != null) {
                                                                                socket.close();
                                                                            }
                                                                            if (bufferedInputStream != null) {
                                                                                bufferedInputStream.close();
                                                                            }
                                                                            if (bufferedOutputStream != null) {
                                                                                bufferedOutputStream.close();
                                                                            }
                                                                            str = PackageService.N0;
                                                                            L.d(str, str5);
                                                                        }
                                                                    } catch (Throwable th14) {
                                                                        th = th14;
                                                                        th = th;
                                                                        str5 = str5;
                                                                        socket2 = this.f58621b;
                                                                        if (socket2 != null) {
                                                                            this.f58621b.close();
                                                                            this.f58621b = null;
                                                                        }
                                                                        L.e(PackageService.N0, th);
                                                                        socket = this.f58621b;
                                                                        if (socket != null) {
                                                                            socket.close();
                                                                        }
                                                                        if (bufferedInputStream != null) {
                                                                            bufferedInputStream.close();
                                                                        }
                                                                        if (bufferedOutputStream != null) {
                                                                            bufferedOutputStream.close();
                                                                        }
                                                                        str = PackageService.N0;
                                                                        L.d(str, str5);
                                                                    }
                                                                } catch (Throwable th15) {
                                                                    th = th15;
                                                                    str5 = str5;
                                                                }
                                                                break;
                                                            case 32830:
                                                                net.easyconn.server.l.s(bufferedInputStream);
                                                                JSONObject jSONObject12 = new JSONObject(t5.c.g(PackageService.this.f58586g0 + "/net_easyconn_ecupdate.json"));
                                                                if (PackageService.f58578f1 != 1) {
                                                                    Message messageObtainMessage = PackageService.this.G0.obtainMessage();
                                                                    messageObtainMessage.what = 8;
                                                                    messageObtainMessage.obj = jSONObject12.getJSONObject("context").getJSONObject("client_version");
                                                                    PackageService.f58579g1.sendMessage(messageObtainMessage);
                                                                    str5 = str5;
                                                                    bufferedInputStream2 = bufferedInputStream;
                                                                    str3 = str3;
                                                                    str2 = str2;
                                                                } else {
                                                                    str5 = str5;
                                                                    bufferedInputStream2 = bufferedInputStream;
                                                                    str3 = str3;
                                                                    str2 = str2;
                                                                }
                                                                packageName = str2;
                                                                z6 = z7;
                                                                break;
                                                            case 32831:
                                                                net.easyconn.server.l.s(bufferedInputStream);
                                                                int iS8 = net.easyconn.server.l.s(bufferedInputStream);
                                                                int unused18 = PackageService.f58577e1 = iS8;
                                                                File file9 = new File(FileStorageManager.getOtaDir(), iS8 == 0 ? "Easyconnected.apk" : "Easyconnected.zip");
                                                                if (file9.exists()) {
                                                                    if ("net.easyconn.server".equalsIgnoreCase(PackageService.this.getPackageName())) {
                                                                        net.easyconn.server.l.w(bufferedOutputStream, file9);
                                                                    } else {
                                                                        net.easyconn.server.l.v(x.a(), bufferedOutputStream, file9);
                                                                    }
                                                                }
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                break;
                                                            case 32832:
                                                                net.easyconn.server.l.s(bufferedInputStream);
                                                                net.easyconn.server.l.y(bufferedOutputStream, PackageService.this.E0());
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                break;
                                                            case 32833:
                                                                int iL = net.easyconn.server.l.l(BluetoothAdapter.getDefaultAdapter());
                                                                if (iL != -1) {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, net.easyconn.server.l.k(PackageService.I0));
                                                                } else {
                                                                    net.easyconn.server.l.y(bufferedOutputStream, "BLUE_TOOTH_DEVICE_NOT_FOUND");
                                                                }
                                                                net.easyconn.server.l.x(bufferedOutputStream, iL);
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                break;
                                                            case 32834:
                                                                String strG2 = new File(PackageService.this.f58586g0 + "/net_easyconn_blacklist.json").exists() ? t5.c.g(PackageService.this.f58586g0 + "/net_easyconn_blacklist.json") : PackageService.this.w0("net_easyconn_blacklist");
                                                                String str12 = Build.MODEL;
                                                                String strValueOf2 = String.valueOf(Build.VERSION.RELEASE);
                                                                JSONObject jSONObject13 = new JSONObject(strG2);
                                                                JSONArray jSONArrayOptJSONArray = jSONObject13.optJSONObject("context").optJSONArray("white");
                                                                JSONArray jSONArrayOptJSONArray2 = jSONObject13.optJSONObject("context").optJSONArray("black");
                                                                int length2 = jSONArrayOptJSONArray.length();
                                                                int length3 = jSONArrayOptJSONArray2.length();
                                                                int i20 = 0;
                                                                while (true) {
                                                                    if (i20 < length2) {
                                                                        int i21 = length2;
                                                                        if (jSONArrayOptJSONArray.optJSONObject(i20).optString("model_name").equalsIgnoreCase(str12) && jSONArrayOptJSONArray.optJSONObject(i20).optString("system_version").contains(strValueOf2)) {
                                                                            i11 = 1;
                                                                        } else {
                                                                            i20++;
                                                                            length2 = i21;
                                                                        }
                                                                    } else {
                                                                        i11 = -1;
                                                                    }
                                                                }
                                                                if (i11 == 1) {
                                                                    net.easyconn.server.l.x(bufferedOutputStream, i11);
                                                                } else {
                                                                    int i22 = 0;
                                                                    while (true) {
                                                                        if (i22 >= length3) {
                                                                            i12 = i11;
                                                                        } else if (jSONArrayOptJSONArray2.optJSONObject(i22).optString("model_name").equalsIgnoreCase(str12) && jSONArrayOptJSONArray2.optJSONObject(i22).optString("system_version").contains(strValueOf2)) {
                                                                            i12 = 0;
                                                                        } else {
                                                                            i22++;
                                                                        }
                                                                    }
                                                                    net.easyconn.server.l.x(bufferedOutputStream, i12);
                                                                }
                                                                str5 = str5;
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                str3 = str3;
                                                                str2 = str2;
                                                                break;
                                                            default:
                                                                switch (iS) {
                                                                    case 34952:
                                                                        str5 = str5;
                                                                        bufferedInputStream2 = bufferedInputStream;
                                                                        str3 = str3;
                                                                        packageName = str2;
                                                                        z6 = false;
                                                                        break;
                                                                    case 34953:
                                                                        PackageService.this.onDestroy();
                                                                        str5 = str5;
                                                                        bufferedInputStream2 = bufferedInputStream;
                                                                        str3 = str3;
                                                                        str2 = str2;
                                                                        break;
                                                                    default:
                                                                        switch (iS) {
                                                                            case 35072:
                                                                                PackageService.this.getApplication();
                                                                                String strT11 = net.easyconn.server.l.t(bufferedInputStream);
                                                                                Toast.makeText(PackageService.this.getApplication(), "receive str: " + strT11, 1).show();
                                                                                L.d(PackageService.N0, "receive str: " + strT11);
                                                                                try {
                                                                                    jSONObject2 = new JSONObject(strT11);
                                                                                } catch (JSONException e12) {
                                                                                    L.e(PackageService.N0, e12);
                                                                                    net.easyconn.server.l.x(bufferedOutputStream, 0);
                                                                                    jSONObject2 = null;
                                                                                }
                                                                                if (jSONObject2 != null) {
                                                                                    String strOptString = jSONObject2.optString("usage_key");
                                                                                    String strOptString2 = jSONObject2.optString("usage_value");
                                                                                    Toast.makeText(PackageService.this.getApplication(), "receive key: " + strT11 + " value:" + strOptString2, 1).show();
                                                                                    L.d(PackageService.N0, "receive key: " + strT11 + " value:" + strOptString2);
                                                                                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                                                                        net.easyconn.carman.j.i().f(new a(strOptString, strOptString2));
                                                                                        net.easyconn.server.l.x(bufferedOutputStream, 1);
                                                                                        try {
                                                                                            Socket socket4 = this.f58621b;
                                                                                            if (socket4 != null) {
                                                                                                socket4.close();
                                                                                            }
                                                                                            bufferedInputStream.close();
                                                                                            bufferedOutputStream.close();
                                                                                            break;
                                                                                        } catch (IOException e13) {
                                                                                            L.e(PackageService.N0, e13.getMessage());
                                                                                        }
                                                                                        L.d(PackageService.N0, str5);
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                net.easyconn.server.l.x(bufferedOutputStream, 0);
                                                                                str5 = str5;
                                                                                bufferedInputStream2 = bufferedInputStream;
                                                                                str3 = str3;
                                                                                str2 = str2;
                                                                                break;
                                                                            case 35073:
                                                                                int iS9 = net.easyconn.server.l.s(bufferedInputStream);
                                                                                if (iS9 == 0 || iS9 == 1) {
                                                                                    PackageService.K0 = iS9 == 0 ? h4.f.a.OPen : h4.f.a.Close;
                                                                                } else {
                                                                                    PackageService.K0 = h4.f.a.Undefine;
                                                                                }
                                                                                net.easyconn.server.l.x(bufferedOutputStream, 0);
                                                                                str5 = str5;
                                                                                bufferedInputStream2 = bufferedInputStream;
                                                                                str3 = str3;
                                                                                str2 = str2;
                                                                                break;
                                                                            default:
                                                                                try {
                                                                                    net.easyconn.server.l.s(bufferedInputStream);
                                                                                    net.easyconn.server.l.x(bufferedOutputStream, -1);
                                                                                    str5 = str5;
                                                                                    bufferedInputStream2 = bufferedInputStream;
                                                                                    str3 = str3;
                                                                                    packageName = str2;
                                                                                    z6 = false;
                                                                                } catch (Throwable th16) {
                                                                                    th = th16;
                                                                                    str5 = str5;
                                                                                    socket2 = this.f58621b;
                                                                                    if (socket2 != null) {
                                                                                        this.f58621b.close();
                                                                                        this.f58621b = null;
                                                                                    }
                                                                                    L.e(PackageService.N0, th);
                                                                                    socket = this.f58621b;
                                                                                    if (socket != null) {
                                                                                        socket.close();
                                                                                    }
                                                                                    if (bufferedInputStream != null) {
                                                                                        bufferedInputStream.close();
                                                                                    }
                                                                                    if (bufferedOutputStream != null) {
                                                                                        bufferedOutputStream.close();
                                                                                    }
                                                                                    str = PackageService.N0;
                                                                                    L.d(str, str5);
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    } else {
                                        str5 = str5;
                                        telephonyManager = telephonyManager2;
                                        bufferedInputStream2 = bufferedInputStream;
                                        str2 = packageName;
                                        str3 = str4;
                                        if (this.f58622f0) {
                                            String strT12 = net.easyconn.server.l.t(bufferedInputStream2);
                                            if (strT12 != null) {
                                                net.easyconn.server.l.u(bufferedOutputStream, ThumbnailUtils.createVideoThumbnail(strT12, 1));
                                            }
                                        } else {
                                            packageName = str2;
                                            z6 = false;
                                        }
                                    }
                                    packageName = str2;
                                    z6 = z7;
                                } else {
                                    str5 = str5;
                                    telephonyManager = telephonyManager2;
                                    bufferedInputStream2 = bufferedInputStream;
                                    str2 = packageName;
                                    str3 = str4;
                                    if (this.f58622f0) {
                                        if (net.easyconn.server.l.s(bufferedInputStream2) != 0) {
                                            String strT13 = net.easyconn.server.l.t(bufferedInputStream2);
                                            if (PackageService.this.f58604y0.containsKey(strT13)) {
                                                String str13 = (String) PackageService.this.f58604y0.get(strT13);
                                                if (str13.length() <= 0 || "1".equalsIgnoreCase(str13)) {
                                                    boolean unused19 = PackageService.S0 = false;
                                                } else {
                                                    boolean unused20 = PackageService.S0 = true;
                                                }
                                            } else {
                                                PackageService.this.f58604y0.clear();
                                                PackageService.this.f58604y0.put(strT13, PackageService.T0 ? "1" : "");
                                                boolean unused21 = PackageService.S0 = false;
                                            }
                                            PackageService.S0(PackageService.I0, PackageService.class, "Polling");
                                            if (PackageService.T0) {
                                                L.d(PackageService.N0, "mServerLicenseisValid is true!");
                                            } else {
                                                ArrayList arrayList = new ArrayList();
                                                for (String str14 : PackageService.this.f58604y0.keySet()) {
                                                    if (!"1".equalsIgnoreCase((String) PackageService.this.f58604y0.get(str14))) {
                                                        arrayList.add(str14);
                                                    }
                                                }
                                                L.d(PackageService.N0, "size :" + arrayList);
                                                if (arrayList.size() > 0) {
                                                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                                                    L.d(PackageService.N0, "length :" + strArr.length);
                                                    PackageService.Q0(PackageService.I0, TypedValues.Custom.TYPE_INT, PackageService.class, "Polling", strArr);
                                                    L.d(PackageService.N0, net.easyconn.server.l.a() + " Start polling service..." + strArr.length);
                                                }
                                            }
                                        }
                                        int iD0 = !PackageService.S0 ? PackageService.I0.D0() : 2;
                                        net.easyconn.server.l.x(bufferedOutputStream, iD0);
                                        L.d(PackageService.N0, "Screen Rotation: " + iD0);
                                        packageName = str2;
                                        z6 = z7;
                                    } else {
                                        packageName = str2;
                                        z6 = false;
                                    }
                                }
                                str4 = str3;
                                str5 = str5;
                                bufferedInputStream = bufferedInputStream2;
                                telephonyManager2 = telephonyManager;
                            } catch (Throwable th17) {
                                th = th17;
                                str5 = str5;
                            }
                        }
                        String str15 = str5;
                        BufferedInputStream bufferedInputStream5 = bufferedInputStream;
                        try {
                            this.f58621b.close();
                            this.f58621b = null;
                            try {
                                bufferedInputStream5.close();
                                bufferedOutputStream.close();
                            } catch (IOException e14) {
                                L.e(PackageService.N0, e14.getMessage());
                            }
                            str = PackageService.N0;
                            str5 = str15;
                        } catch (Throwable th18) {
                            str5 = str15;
                            th = th18;
                            bufferedInputStream = bufferedInputStream5;
                            socket2 = this.f58621b;
                            if (socket2 != null) {
                                this.f58621b.close();
                                this.f58621b = null;
                            }
                            L.e(PackageService.N0, th);
                            socket = this.f58621b;
                            if (socket != null) {
                                socket.close();
                            }
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            str = PackageService.N0;
                        }
                    } catch (Throwable th19) {
                        str5 = "Socket exit!";
                        th = th19;
                    }
                } catch (Throwable th20) {
                    th = th20;
                    bufferedOutputStream = null;
                    socket2 = this.f58621b;
                    if (socket2 != null) {
                        this.f58621b.close();
                        this.f58621b = null;
                    }
                    L.e(PackageService.N0, th);
                    socket = this.f58621b;
                    if (socket != null) {
                        socket.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    str = PackageService.N0;
                    L.d(str, str5);
                }
            } catch (Throwable th21) {
                th = th21;
                bufferedInputStream = null;
            }
            L.d(str, str5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String A0() {
        StringBuilder sb = new StringBuilder();
        Cursor cursorQuery = getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "_size"}, null, null, null);
        if (cursorQuery.moveToFirst()) {
            do {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                long j7 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                L.d(N0, "=====================> getMoviePaths cmd");
                if (string.startsWith("/storage/emulated/0")) {
                    string = string.replace("/storage/emulated/0", "/sdcard");
                }
                sb.append(string + ":" + j7 + "\n");
            } while (cursorQuery.moveToNext());
        }
        return sb.toString();
    }

    public static Location B0(Context context) {
        O0 = (LocationManager) context.getSystemService(EasyDriveProp.LOC);
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(false);
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(1);
        String bestProvider = O0.getBestProvider(criteria, true);
        try {
            if (ContextCompat.checkSelfPermission(I0, "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(I0, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                return O0.getLastKnownLocation(bestProvider);
            }
            return null;
        } catch (Exception e7) {
            L.e(N0, e7);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String C0(Map map) {
        StringBuilder sb = new StringBuilder();
        boolean z6 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(ContainerUtils.FIELD_DELIMITER);
            }
            sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int D0() {
        Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
        try {
            int iIntValue = ((Integer) defaultDisplay.getClass().getMethod("getRotation", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
            if (iIntValue == 0) {
                return 0;
            }
            int i7 = 1;
            if (iIntValue != 1) {
                i7 = 2;
                if (iIntValue != 2) {
                    i7 = 3;
                    if (iIntValue != 3) {
                        return -1;
                    }
                }
            }
            return i7;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String E0() {
        long j7 = 0;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            String line = bufferedReader.readLine();
            String[] strArrSplit = line.split("\\s+");
            for (String str : strArrSplit) {
                L.i(line, str + "\t");
            }
            j7 = Long.parseLong(strArrSplit[1]) * 1024;
            bufferedReader.close();
        } catch (Exception unused) {
        }
        return Formatter.formatFileSize(getBaseContext(), j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void F0() {
        if (net.easyconn.server.c.b(this)) {
            Q0 = BuildConfigBridge.getImpl().getEnvironment().c();
        } else {
            L.e(N0, "NetConnected2 Fail!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WifiConfiguration G0(WifiManager wifiManager) {
        try {
            return (WifiConfiguration) Class.forName("android.net.wifi.WifiManager").getMethod("getWifiApConfiguration", new Class[0]).invoke(wifiManager, new Object[0]);
        } catch (ClassNotFoundException e7) {
            L.d(N0, "ClassNotFoundException :" + e7.getMessage());
            return null;
        } catch (IllegalAccessException e8) {
            L.d(N0, "IllegalAccessException :" + e8.getMessage());
            return null;
        } catch (NoSuchMethodException e9) {
            L.d(N0, "NoSuchMethodException :" + e9.getMessage());
            return null;
        } catch (InvocationTargetException e10) {
            L.d(N0, "InvocationTargetException :" + e10.getMessage());
            return null;
        }
    }

    public static byte[] H0(int i7) {
        return new byte[]{(byte) (i7 >>> 24), (byte) (i7 >>> 16), (byte) (i7 >>> 8), (byte) i7};
    }

    public static boolean I0() {
        return J0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J0(WifiManager wifiManager) {
        try {
            return ((Integer) Class.forName("android.net.wifi.WifiManager").getMethod("getWifiApState", new Class[0]).invoke(wifiManager, new Object[0])).intValue() == 13;
        } catch (ClassNotFoundException e7) {
            L.d(N0, "ClassNotFoundException :" + e7.getMessage());
            return false;
        } catch (IllegalAccessException e8) {
            L.d(N0, "IllegalAccessException :" + e8.getMessage());
            return false;
        } catch (NoSuchMethodException e9) {
            L.d(N0, "NoSuchMethodException :" + e9.getMessage());
            return false;
        } catch (InvocationTargetException e10) {
            L.d(N0, "InvocationTargetException :" + e10.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void K0() {
        L.d(N0, "onReceiveCheckEcUpdate() m5xOtaUpdateCallback:" + f58582j1);
        i iVar = f58582j1;
        if (iVar == null) {
            f58581i1.set(true);
        } else {
            iVar.a();
        }
    }

    public static void L0(i iVar) {
        L.d(N0, "set5xOtaUpdateCallback() before m5xOtaUpdateCallback:" + f58582j1);
        f58582j1 = iVar;
        if (iVar != null) {
            AtomicBoolean atomicBoolean = f58581i1;
            if (atomicBoolean.get()) {
                atomicBoolean.set(false);
                L.d(N0, "set5xOtaUpdateCallback() callback m5xOtaUpdateCallback:" + f58582j1);
                f58582j1.a();
            }
        }
    }

    public static void M0(h4.f.a aVar) {
        K0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N0(WifiManager wifiManager) {
        try {
            Class<?> cls = Class.forName("android.net.wifi.WifiManager");
            Method method = cls.getMethod("setWifiApEnabled", Class.forName("android.net.wifi.WifiConfiguration"), Boolean.TYPE);
            if (((Integer) cls.getMethod("getWifiApState", new Class[0]).invoke(wifiManager, new Object[0])).intValue() == 12) {
                return true;
            }
            return ((Boolean) method.invoke(wifiManager, null, Boolean.TRUE)).booleanValue();
        } catch (ClassNotFoundException e7) {
            L.d(N0, "ClassNotFoundException :" + e7.getMessage());
            return false;
        } catch (IllegalAccessException e8) {
            L.d(N0, "IllegalAccessException :" + e8.getMessage());
            return false;
        } catch (NoSuchMethodException e9) {
            L.d(N0, "NoSuchMethodException :" + e9.getMessage());
            return false;
        } catch (InvocationTargetException e10) {
            L.d(N0, "InvocationTargetException :" + e10.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O0(Context context, boolean z6, String str) {
        L.d(N0, "showUpdateDialog() mEcDialog: " + f58583k1);
        MirrorStandardDialog mirrorStandardDialog = f58583k1;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            Context applicationContext = context.getApplicationContext();
            if (str != null && str.contains("-")) {
                str = str.split("-")[0];
            }
            MirrorStandardDialog mirrorStandardDialog2 = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.c(context, MirrorStandardDialog.class);
            f58583k1 = mirrorStandardDialog2;
            if (mirrorStandardDialog2 != null) {
                mirrorStandardDialog2.setContent(str);
                f58583k1.setCancelable(false);
                f58583k1.setCanceledOnTouchOutside(false);
                f58583k1.setTitle(net.easyconn.carman.common.R.string.ec_update_title);
                f58583k1.setEnterText(net.easyconn.carman.common.R.string.auto_dialog_ok);
                f58583k1.setCancelText(net.easyconn.carman.common.R.string.auto_dialog_cancel);
                f58583k1.setActionListener(new f(z6, applicationContext, context));
                f58583k1.setOnDismissListener(new g());
                f58583k1.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0(String str, String str2, String str3, String str4, String str5) {
        if (l2.g.m(this)) {
            Intent intent = new Intent();
            intent.setAction("net.easyconn.carman.action.home");
            intent.addFlags(268435456);
            l2.g.u(x.a(), intent);
            return;
        }
        Intent intent2 = new Intent("android.intent.action.MAIN");
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.addFlags(268435456);
        intent2.setAction("net.easyconn.carman.home");
        intent2.putExtra("startMode", str2);
        intent2.putExtra("m", str3);
        intent2.putExtra(bc.aL, str4);
        intent2.putExtra("o", str5);
        intent2.setComponent(new ComponentName(str, "net.easyconn.carman.MainActivity"));
        l2.g.u(this, intent2);
    }

    public static void Q0(Context context, int i7, Class cls, String str, String[] strArr) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setAction(str);
        if (strArr != null) {
            intent.putExtra("HardwareIds", strArr);
        }
        long j7 = i7 * 1000;
        alarmManager.setRepeating(3, SystemClock.elapsedRealtime() + j7, j7, PendingIntentUtil.getService(context, 0, intent, 134217728));
    }

    private void R0() {
        if (this.f58584b == null || !this.f58584b.isAlive()) {
            this.f58584b = new l("ServerThread");
            this.f58584b.start();
        }
    }

    public static void S0(Context context, Class cls, String str) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setAction(str);
        PendingIntent service = PendingIntentUtil.getService(context, 0, intent, 134217728);
        if (service != null) {
            alarmManager.cancel(service);
        }
    }

    private void T0() {
        this.f58584b = null;
    }

    public static boolean a(int i7) {
        InetSocketAddress inetSocketAddress = new InetSocketAddress(Protocol.DEFAULT_HOST, 5900);
        Socket socket = new Socket();
        try {
            socket.connect(inetSocketAddress, 5000);
            OutputStream outputStream = socket.getOutputStream();
            outputStream.write(H0(com.umeng.commonsdk.internal.a.A));
            outputStream.write(H0(i7));
            outputStream.flush();
            int iS = net.easyconn.server.l.s(socket.getInputStream());
            Integer numValueOf = Integer.valueOf(iS);
            L.d(N0, "[wifi]Auth rst ==" + numValueOf);
            return iS == 1;
        } catch (IOException e7) {
            L.e(N0, e7);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        PackageService packageService = I0;
        return packageService != null && l2.g.l(packageService, packageService.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() throws Throwable {
        String str;
        HashMap map = this.f58604y0;
        if (map == null || map.size() == 0) {
            return;
        }
        try {
            for (String str2 : this.f58604y0.keySet()) {
                String str3 = (String) this.f58604y0.get(str2);
                L.d(N0, "  OnlineCheckTimerTask:" + str2 + ", rst:" + str3);
                if (!"1".equalsIgnoreCase(str3)) {
                    try {
                        String[] strArrSplit = str2.split(":");
                        if (strArrSplit.length == 1) {
                            str = "cmd=checkstatus&hardware_id=" + URLEncoder.encode(str2, "UTF-8") + "&password=" + URLEncoder.encode(U0, "UTF-8");
                        } else {
                            String str4 = strArrSplit[0];
                            String deviceId = "";
                            TelephonyManager telephonyManager = (TelephonyManager) I0.getSystemService(PalaceGridItemLocal.KEY_PHONE);
                            if (ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") == 0) {
                                deviceId = telephonyManager.getDeviceId();
                            }
                            str = "cmd=onlinecheck&sn=" + URLEncoder.encode(str4, "UTF-8") + "&conn_phone_imei=" + URLEncoder.encode(deviceId, "UTF-8") + "&conn_phone_model=" + URLEncoder.encode(v0(), "UTF-8");
                        }
                        L.d(N0, "Start  HTTP:" + str);
                        String strX0 = x0(str);
                        L.d(N0, "GOT HTTP:" + strX0);
                        String strT0 = t0(strX0);
                        L.d(N0, "Sert state:" + strT0);
                        if (strT0 != null) {
                            if (!"1".equalsIgnoreCase(strT0)) {
                                S0 = false;
                            }
                            this.f58604y0.put(str2, strT0);
                            L.d(N0, "  OnlineCheckTimerTask:" + str2 + ", new rst:" + strT0);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Exception e7) {
            L.e(N0, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        File file = new File(this.f58586g0 + "/net_easyconn_blacklist.json");
        L.d(N0, "OnlineGetBlackListFile start");
        try {
            if (!file.exists()) {
                t5.a aVar = f58574b1;
                if (aVar != null) {
                    JSONObject jSONObjectD = aVar.d();
                    if ("0".equals(jSONObjectD.optString("code"))) {
                        L.d(N0, "get BlackListFile ok");
                        t5.c.h(file, jSONObjectD.toString(), false);
                        return;
                    }
                    return;
                }
                return;
            }
            L.d(N0, "BlackListFile local file exist!");
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar.setTimeInMillis(file.lastModified());
            calendar2.setTimeInMillis(System.currentTimeMillis());
            if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
                L.d(N0, "BlackListFile is same day.");
            }
        } catch (Exception e7) {
            L.e(N0, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        File file = new File(this.f58586g0 + "/net_easyconn_machinecfg.json");
        L.d(N0, "OnlineGetMachineCfg start");
        try {
            if (!file.exists()) {
                t5.a aVar = f58574b1;
                if (aVar != null) {
                    JSONObject jSONObjectH = aVar.h();
                    if ("0".equals(jSONObjectH.optString("code"))) {
                        L.d(N0, "get MachineCfg file  OK！");
                        t5.c.h(file, jSONObjectH.toString(), false);
                        return;
                    }
                    return;
                }
                return;
            }
            L.d(N0, "local MachineCfg file exist.");
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar.setTimeInMillis(file.lastModified());
            calendar2.setTimeInMillis(System.currentTimeMillis());
            if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
                L.d(N0, "MachineCfg file is same day.");
                return;
            }
            t5.a aVar2 = f58574b1;
            if (aVar2 != null) {
                JSONObject jSONObjectH2 = aVar2.h();
                if ("0".equals(jSONObjectH2.optString("code"))) {
                    L.d(N0, "get MachineCfg file  OK");
                    t5.c.h(file, jSONObjectH2.toString(), false);
                }
            }
        } catch (Exception e7) {
            L.e(N0, e7);
        }
    }

    public static String f() {
        return Q0 + "/index.php";
    }

    public static void q0(Context context, boolean z6) {
        if (Config.isMoto()) {
            L.e(N0, "motofun not check ec update");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (!net.easyconn.server.c.b(applicationContext)) {
            if (z6) {
                v.f(context, net.easyconn.carman.common.R.string.network_error);
            }
            L.e(N0, "network error");
        } else if (p.f58678b.get()) {
            if (z6) {
                v.f(context, net.easyconn.carman.common.R.string.ec_update_doing);
            }
            L.e(N0, "on downing");
        } else if (f58580h1.get()) {
            L.e(N0, "in checked");
        } else {
            f58580h1.set(true);
            net.easyconn.carman.j.i().f(new e(applicationContext, z6, context));
        }
    }

    public static String r0(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i7 = inputStream.read(bArr);
                if (i7 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i7);
            } catch (IOException e7) {
                L.e(N0, e7);
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject s0(String str, String str2) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setRequestMethod("POST");
        try {
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setRequestProperty("X-BIZ", "yl");
            httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, "close");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            outputStreamWriter.write(str2);
            outputStreamWriter.close();
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                return (JSONObject) new JSONTokener(r0(httpURLConnection.getInputStream())).nextValue();
            }
            return null;
        } catch (Exception e7) {
            L.e(N0, e7);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t0(String str) {
        try {
            NodeList nodeList = (NodeList) XPathFactory.newInstance().newXPath().evaluate("/Doc/state", new InputSource(new ByteArrayInputStream(str.getBytes())), XPathConstants.NODESET);
            if (nodeList == null || nodeList.getLength() <= 0) {
                return null;
            }
            return nodeList.item(0).getTextContent();
        } catch (Exception e7) {
            L.e(N0, e7);
            return null;
        }
    }

    public static String u0(Context context, double d7, double d8) {
        String str = "";
        try {
            List<Address> fromLocation = new Geocoder(context).getFromLocation(d7, d8, 1);
            if (fromLocation != null) {
                for (int i7 = 0; i7 < fromLocation.size(); i7++) {
                    str = str + fromLocation.get(i7).getLocality();
                    L.d(N0, "area is " + str);
                }
            }
        } catch (IOException unused) {
        }
        return str;
    }

    private String x0(String str) throws Throwable {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                String str2 = new String(Base64.encode(net.easyconn.server.i.b(str.getBytes()), 2), "UTF8");
                String str3 = Q0;
                if (str3 == null || str3.length() == 0) {
                    F0();
                }
                String str4 = Q0;
                if (str4 != null && str4.length() != 0) {
                    URL url = new URL(f());
                    L.d(N0, "url:" + url);
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                    try {
                        httpURLConnection2.setReadTimeout(10000);
                        httpURLConnection2.setConnectTimeout(15000);
                        httpURLConnection2.setRequestMethod("POST");
                        httpURLConnection2.setDoInput(true);
                        httpURLConnection2.setDoOutput(true);
                        ArrayMap arrayMap = new ArrayMap();
                        arrayMap.put("q", str2);
                        OutputStream outputStream = httpURLConnection2.getOutputStream();
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                        bufferedWriter.write(C0(arrayMap));
                        bufferedWriter.close();
                        outputStream.close();
                        httpURLConnection2.connect();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                String string = sb.toString();
                                L.d(N0, "=====================> getHttpResponse2：" + string);
                                httpURLConnection2.disconnect();
                                return string;
                            }
                            sb.append(line + '\n');
                        }
                    } catch (Exception e7) {
                        httpURLConnection = httpURLConnection2;
                        e = e7;
                        L.e(N0, e);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return "REQUEST ERROR!";
                    } catch (Throwable th) {
                        httpURLConnection = httpURLConnection2;
                        th = th;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                return "";
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y0() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String z0(byte[] bArr) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            L.e(N0, "[wifi]getMD5 error!");
            messageDigest = null;
        }
        if (messageDigest == null) {
            return null;
        }
        messageDigest.reset();
        messageDigest.update(bArr);
        String string = new BigInteger(1, messageDigest.digest()).toString(16);
        L.d(N0, "=====================> getMD5： " + string);
        while (string.length() < 32) {
            string = "0" + string;
        }
        return string;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return !intent.getBooleanExtra("AIDL", true) ? this.F0 : this.F0;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f58605z0 = getPackageName();
        I0 = this;
        L.d(N0, net.easyconn.server.l.a() + " onCreate OK!");
        a aVar = null;
        Q0(this, 86400, PackageService.class, "Polling", null);
        if (M0 == null) {
            M0 = (NotificationManager) getSystemService(StepManeuver.NOTIFICATION);
        }
        L.d(N0, net.easyconn.server.l.a() + " onCreate OK!");
        ReceiveConnectGetStatus receiveConnectGetStatus = new ReceiveConnectGetStatus();
        this.f58591l0 = receiveConnectGetStatus;
        receiveConnectGetStatus.a(I0);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        this.f58600u0 = defaultSharedPreferences;
        this.f58589j0 = defaultSharedPreferences.getBoolean("mLandScapeEnable", false);
        f58577e1 = this.f58600u0.getInt("mPlatformType", 0);
        this.f58598s0 = true;
        P0 = false;
        f58578f1 = 0;
        Timer timer = new Timer("ReleaseWakeLock");
        this.f58594o0 = timer;
        timer.schedule(new k(this, aVar), WorkRequest.MIN_BACKOFF_MILLIS);
        f58579g1 = new h(this);
        this.f58586g0 = I0.getDir("my-bins", 0).getAbsolutePath();
        L.d(N0, "myBinsPath: " + this.f58586g0);
        File file = new File(this.f58586g0 + "/net_easyconn_devicesInfo.json");
        this.f58603x0 = file;
        if (file.exists()) {
            try {
                X0 = new JSONObject(t5.c.g(this.f58586g0 + "/net_easyconn_devicesInfo.json")).getInt("channel");
            } catch (Exception unused) {
                X0 = 0;
            }
        } else {
            X0 = 0;
        }
        if (f58574b1 == null) {
            f58574b1 = new t5.a(this);
        }
        net.easyconn.carman.j.i().f(new a());
        try {
            L.d(N0, "new ServerSocket 5903");
            ServerSocket serverSocket = this.f58585f0;
            if (serverSocket == null || serverSocket.isClosed()) {
                this.f58585f0 = new ServerSocket(5903, 1000);
            }
        } catch (IOException e7) {
            L.e(N0, e7);
            this.f58585f0 = null;
            L.e(N0, e7, "binding socket error ");
        }
        if (this.f58585f0 != null) {
            R0();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        L.d(N0, "onDestroy start");
        T0();
        ReceiveScreenStatus receiveScreenStatus = this.f58590k0;
        if (receiveScreenStatus != null) {
            receiveScreenStatus.a(I0);
            this.f58590k0 = null;
        }
        ReceiveConnectGetStatus receiveConnectGetStatus = this.f58591l0;
        if (receiveConnectGetStatus != null) {
            receiveConnectGetStatus.b(I0);
            this.f58591l0 = null;
        }
        S0(this, PackageService.class, "Polling");
        try {
            ServerSocket serverSocket = this.f58585f0;
            if (serverSocket != null && !serverSocket.isClosed()) {
                this.f58585f0.close();
            }
        } catch (IOException e7) {
            L.e(N0, e7);
        }
        t5.a aVar = f58574b1;
        if (aVar != null) {
            aVar.p();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        String action;
        HashMap map;
        super.onStartCommand(intent, i7, i8);
        L.d(N0, net.easyconn.server.l.a() + " onStartCommand OK!");
        if (intent == null || (action = intent.getAction()) == null || !action.equalsIgnoreCase("Polling")) {
            return 1;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("HardwareIds");
        if (stringArrayExtra != null && (map = this.f58604y0) != null && map.size() == 0) {
            for (String str : stringArrayExtra) {
                this.f58604y0.put(str, "");
            }
        }
        new d("Online check").start();
        return 1;
    }

    void p0(String str, int i7, String str2) {
        synchronized (this.D0) {
            int iBeginBroadcast = this.D0.beginBroadcast();
            L.d(N0, " callback start mCallbacks.beginBroadcast() :" + iBeginBroadcast);
            L.d(N0, " callback pkgName = " + str);
            L.d(N0, " callback startId = " + i7);
            for (int i8 = 0; i8 < iBeginBroadcast; i8++) {
                try {
                    ((ITaskCallback) this.D0.getBroadcastItem(i8)).clientTackCallBack(str, i7, str2);
                } catch (RemoteException e7) {
                    L.e(N0, e7);
                }
            }
            this.D0.finishBroadcast();
        }
    }

    public String v0() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.startsWith(str)) {
            return str2;
        }
        return str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2;
    }

    public String w0(String str) throws Throwable {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        Exception e7;
        String str2 = "";
        InputStreamReader inputStreamReader2 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(getResources().getAssets().open(str));
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                str2 = str2 + line;
                            } catch (Exception e8) {
                                e7 = e8;
                                L.e(N0, e7);
                                inputStreamReader.close();
                                bufferedReader.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStreamReader2 = inputStreamReader;
                            try {
                                inputStreamReader2.close();
                                bufferedReader.close();
                            } catch (IOException e9) {
                                L.e(N0, e9);
                            }
                            throw th;
                        }
                    }
                    inputStreamReader.close();
                    bufferedReader.close();
                } catch (Exception e10) {
                    e7 = e10;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                    inputStreamReader2 = inputStreamReader;
                    inputStreamReader2.close();
                    bufferedReader.close();
                    throw th;
                }
            } catch (IOException e11) {
                L.e(N0, e11);
            }
        } catch (Exception e12) {
            inputStreamReader = null;
            e7 = e12;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            inputStreamReader2.close();
            bufferedReader.close();
            throw th;
        }
        return str2;
    }
}
