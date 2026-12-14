package net.easyconn.carman;

import android.app.Activity;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.utils.ConfigUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.server.IEcServerAidlInterface;
import net.easyconn.server.ITaskCallback;
import net.easyconn.server.PackageService;

/* JADX INFO: loaded from: classes7.dex */
public class SocketService extends Service {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static String f53740p0 = "SocketService";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static int f53741q0 = 5901;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static int f53742r0 = 10590;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static String f53743s0 = "/data/local/tmp/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ServerSocket f53744b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private volatile g f53745f0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private IEcServerAidlInterface f53748i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Handler f53749j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private HandlerThread f53750k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private l2.v f53751l0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private h f53746g0 = new h();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ArrayList f53747h0 = new ArrayList();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    Runnable f53752m0 = new a();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ServiceConnection f53753n0 = new b();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ITaskCallback f53754o0 = new d();

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f53755b = 5;

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SocketService.this.f53748i0 == null) {
                Intent intent = new Intent(SocketService.this, (Class<?>) PackageService.class);
                SocketService socketService = SocketService.this;
                if (!socketService.bindService(intent, socketService.f53753n0, 1)) {
                    L.e(SocketService.f53740p0, "bindService PackageService fail!");
                    return;
                }
            }
            int i7 = this.f53755b;
            this.f53755b = i7 - 1;
            if (i7 > 0) {
                SocketService.this.f53749j0.postDelayed(SocketService.this.f53752m0, 5000L);
            }
        }
    }

    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    if (iBinder.getInterfaceDescriptor() != null) {
                        SocketService.this.f53748i0 = IEcServerAidlInterface.Stub.asInterface(iBinder);
                        try {
                            SocketService.this.f53748i0.registerCallback(SocketService.this.f53754o0);
                        } catch (Throwable unused) {
                        }
                    }
                } catch (RemoteException e7) {
                    L.e(SocketService.f53740p0, e7);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SocketService.this.f53748i0 = null;
            SocketService.this.C();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseActivity f53758b;

        c(BaseActivity baseActivity) {
            this.f53758b = baseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f53758b.p(false);
            this.f53758b.z();
        }
    }

    class d extends ITaskCallback.Stub {
        d() {
        }

        @Override // net.easyconn.server.ITaskCallback.Stub, net.easyconn.server.ITaskCallback
        public void clientTackCallBack(String str, int i7, String str2) {
            if (str == null || !str.equalsIgnoreCase(ConfigUtils.getInstance().getAppId()) || SocketService.this.f53748i0 == null) {
                return;
            }
            if (i7 == 2) {
                SocketService.this.v();
                return;
            }
            if (i7 == 22) {
                SocketService.this.t(str2);
                return;
            }
            if (i7 == 33) {
                SocketService.this.C();
                return;
            }
            if (i7 == 4) {
                SocketService socketService = SocketService.this;
                socketService.u(i7, socketService.f53748i0);
            } else {
                if (i7 != 5) {
                    return;
                }
                SocketService socketService2 = SocketService.this;
                socketService2.z(i7, socketService2.f53748i0);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f53761b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ BaseActivity f53762f0;

        e(String str, BaseActivity baseActivity) {
            this.f53761b = str;
            this.f53762f0 = baseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Integer.parseInt(this.f53761b) == -1) {
                int iJ = c2.a.c(this.f53762f0).j((Context) SocketService.this.f53747h0.get(0));
                L.d(SocketService.f53740p0, "orientation from SettingsDao:" + iJ);
            }
            this.f53762f0.p(true);
            this.f53762f0.B();
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Socket f53764b;

        public f(Socket socket) {
            this.f53764b = socket;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            OutputStream outputStream;
            Throwable th;
            DataInputStream dataInputStream;
            DataOutputStream dataOutputStream;
            IOException e7;
            try {
                try {
                    try {
                        dataInputStream = new DataInputStream(this.f53764b.getInputStream());
                        try {
                            dataOutputStream = new DataOutputStream(this.f53764b.getOutputStream());
                            try {
                                int i7 = dataInputStream.readInt();
                                int i8 = 1;
                                if (i7 == 1) {
                                    dataOutputStream.writeInt(ConfigUtils.getInstance().getVersion_code());
                                    dataOutputStream.writeInt(ConfigUtils.getInstance().getAppId().getBytes().length);
                                    dataOutputStream.write(ConfigUtils.getInstance().getAppId().getBytes());
                                    dataOutputStream.flush();
                                    int unused = SocketService.f53742r0 = dataInputStream.readInt();
                                } else if (i7 == 2) {
                                    int i9 = 0;
                                    while (i9 < SocketService.this.f53747h0.size()) {
                                        try {
                                            ((Activity) SocketService.this.f53747h0.get(i9)).finish();
                                            System.exit(0);
                                        } catch (Exception e8) {
                                            L.e(SocketService.f53740p0, e8);
                                            SocketService.this.f53747h0.remove(i9);
                                            i9--;
                                        }
                                        i9++;
                                    }
                                } else if (i7 != 4) {
                                    if (i7 != 5) {
                                        if (i7 != 6) {
                                            if (i7 == 7) {
                                                if (SocketService.this.f53747h0.size() <= 0 || SocketService.this.x() == null) {
                                                    i8 = 0;
                                                }
                                                dataOutputStream.writeInt(i8);
                                                dataOutputStream.flush();
                                            }
                                        } else if (SocketService.A(SocketService.this)) {
                                            dataOutputStream.writeInt(1);
                                            dataOutputStream.flush();
                                        } else {
                                            dataOutputStream.writeInt(0);
                                            dataOutputStream.flush();
                                        }
                                    } else if (!SocketService.this.B(false, true) || SocketService.this.f53751l0.o() || SocketService.this.f53751l0.p()) {
                                        dataOutputStream.writeInt(0);
                                        dataOutputStream.flush();
                                    } else {
                                        dataOutputStream.writeInt(1);
                                        dataOutputStream.flush();
                                    }
                                } else if (!SocketService.this.B(false, true) || SocketService.this.f53751l0.o() || SocketService.this.f53751l0.p()) {
                                    dataOutputStream.writeInt(0);
                                    dataOutputStream.flush();
                                    BaseActivity baseActivityX = SocketService.this.x();
                                    if (baseActivityX != null) {
                                        baseActivityX.k();
                                    }
                                } else {
                                    dataOutputStream.writeInt(1);
                                    dataOutputStream.flush();
                                }
                                try {
                                    dataInputStream.close();
                                } catch (IOException e9) {
                                    L.e(SocketService.f53740p0, e9);
                                }
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e10) {
                                    L.e(SocketService.f53740p0, e10);
                                }
                                Socket socket = this.f53764b;
                                if (socket == null || socket.isClosed()) {
                                    return;
                                }
                                this.f53764b.close();
                            } catch (IOException e11) {
                                e7 = e11;
                                L.e(SocketService.f53740p0, e7);
                                if (dataInputStream != null) {
                                    try {
                                        dataInputStream.close();
                                    } catch (IOException e12) {
                                        L.e(SocketService.f53740p0, e12);
                                    }
                                }
                                if (dataOutputStream != null) {
                                    try {
                                        dataOutputStream.close();
                                    } catch (IOException e13) {
                                        L.e(SocketService.f53740p0, e13);
                                    }
                                }
                                Socket socket2 = this.f53764b;
                                if (socket2 == null || socket2.isClosed()) {
                                } else {
                                    this.f53764b.close();
                                }
                            }
                        } catch (IOException e14) {
                            dataOutputStream = null;
                            e7 = e14;
                        } catch (Throwable th2) {
                            outputStream = null;
                            th = th2;
                            if (dataInputStream != null) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e15) {
                                    L.e(SocketService.f53740p0, e15);
                                }
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e16) {
                                    L.e(SocketService.f53740p0, e16);
                                }
                            }
                            Socket socket3 = this.f53764b;
                            if (socket3 == null || socket3.isClosed()) {
                                throw th;
                            }
                            try {
                                this.f53764b.close();
                                throw th;
                            } catch (IOException e17) {
                                L.e(SocketService.f53740p0, e17);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e18) {
                    dataOutputStream = null;
                    e7 = e18;
                    dataInputStream = null;
                } catch (Throwable th4) {
                    outputStream = null;
                    th = th4;
                    dataInputStream = null;
                }
            } catch (IOException e19) {
                L.e(SocketService.f53740p0, e19);
            }
        }
    }

    class g extends Thread {
        public g(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Thread threadCurrentThread = Thread.currentThread();
            if (SocketService.this.f53744b == null) {
                return;
            }
            while (SocketService.this.f53745f0 == threadCurrentThread) {
                try {
                    Socket socketAccept = SocketService.this.f53744b.accept();
                    socketAccept.setSoTimeout(60000);
                    new Thread(SocketService.this.new f(socketAccept), "DoComms").start();
                } catch (SocketException e7) {
                    L.e(SocketService.f53740p0, e7);
                } catch (Exception unused) {
                }
            }
        }
    }

    public class h extends Binder {
        public h() {
        }

        public SocketService a() {
            return SocketService.this;
        }
    }

    public static boolean A(Context context) {
        Iterator it = y(context).iterator();
        while (it.hasNext()) {
            if (l2.g.l(context, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B(boolean z6, boolean z7) {
        return !l2.g.l(this, getPackageName());
    }

    private void D() {
        if (this.f53745f0 == null || !this.f53745f0.isAlive()) {
            this.f53745f0 = new g("ServerThread");
            this.f53745f0.start();
        }
    }

    private void E() {
        this.f53745f0 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str) {
        L.d(f53740p0, "CMD_EC_ROI changeOrientation:" + str);
        sendBroadcast(new Intent("easyconn_version_update_last_change"));
        try {
            BaseActivity baseActivityX = x();
            if (baseActivityX != null) {
                baseActivityX.runOnUiThread(new e(str, baseActivityX));
            }
        } catch (Exception e7) {
            L.e(f53740p0, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(int i7, IEcServerAidlInterface iEcServerAidlInterface) {
        try {
            if (B(false, true) && !this.f53751l0.o() && !this.f53751l0.p()) {
                iEcServerAidlInterface.msgControl(i7, "1");
                return;
            }
            iEcServerAidlInterface.msgControl(i7, "0");
            while (this.f53747h0.size() > 1) {
                ArrayList arrayList = this.f53747h0;
                Activity activity = (Activity) arrayList.get(arrayList.size() - 1);
                activity.finish();
                this.f53747h0.remove(activity);
            }
            BaseActivity baseActivityX = x();
            if (baseActivityX != null) {
                baseActivityX.k();
            }
        } catch (RemoteException e7) {
            L.e(f53740p0, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        synchronized (this.f53747h0) {
            int i7 = 0;
            while (i7 < this.f53747h0.size()) {
                try {
                    ((Activity) this.f53747h0.get(i7)).finish();
                    System.exit(0);
                } catch (Exception e7) {
                    L.e(f53740p0, e7);
                    this.f53747h0.remove(i7);
                    i7--;
                }
                i7++;
            }
        }
    }

    private static String w() {
        return f53743s0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseActivity x() {
        synchronized (this.f53747h0) {
            try {
                for (Activity activity : this.f53747h0) {
                    if (activity instanceof HomeActivity) {
                        return (BaseActivity) activity;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static List y(Context context) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().activityInfo.packageName);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(int i7, IEcServerAidlInterface iEcServerAidlInterface) {
        try {
            if (!B(false, true) || this.f53751l0.o() || this.f53751l0.p()) {
                iEcServerAidlInterface.msgControl(i7, "0");
            } else {
                iEcServerAidlInterface.msgControl(i7, "1");
            }
        } catch (RemoteException e7) {
            L.e(f53740p0, e7);
        }
    }

    public void C() {
        try {
            BaseActivity baseActivityX = x();
            if (baseActivityX == null || net.easyconn.carman.common.base.o0.I()) {
                return;
            }
            baseActivityX.runOnUiThread(new c(baseActivityX));
        } catch (Exception e7) {
            L.e(f53740p0, e7);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f53746g0;
    }

    @Override // android.app.Service
    public void onCreate() {
        String line;
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("ESCheckThread");
        this.f53750k0 = handlerThread;
        handlerThread.start();
        this.f53749j0 = new Handler(this.f53750k0.getLooper());
        this.f53751l0 = l2.v.m(this);
        if (this.f53748i0 == null) {
            bindService(new Intent(this, (Class<?>) PackageService.class), this.f53753n0, 1);
        }
        this.f53749j0.postDelayed(this.f53752m0, 5000L);
        try {
            ServerSocket serverSocket = this.f53744b;
            if (serverSocket == null || serverSocket.isClosed()) {
                this.f53744b = new ServerSocket(f53741q0, 1000);
            }
            D();
            String str = w() + "easyconnrv.port";
            if (new File(str).exists()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(str)));
                    do {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            line = line.trim();
                        }
                    } while ("".equals(line));
                    if (line == null || line.equals("")) {
                        return;
                    }
                    f53742r0 = Integer.valueOf(line.trim()).intValue() + 10;
                } catch (Exception e7) {
                    L.e(f53740p0, e7);
                }
            }
        } catch (IOException e8) {
            L.e(f53740p0, e8);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        E();
        HandlerThread handlerThread = this.f53750k0;
        if (handlerThread != null) {
            try {
                handlerThread.interrupt();
            } catch (Throwable th) {
                L.e(f53740p0, th);
            }
        }
        this.f53749j0.removeCallbacks(this.f53752m0);
        ServiceConnection serviceConnection = this.f53753n0;
        if (serviceConnection != null) {
            unbindService(serviceConnection);
            this.f53748i0 = null;
        }
        try {
            ServerSocket serverSocket = this.f53744b;
            if (serverSocket == null || serverSocket.isClosed()) {
                return;
            }
            this.f53744b.close();
        } catch (IOException unused) {
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        return super.onStartCommand(intent, i7, i8);
    }

    public void r(BaseActivity baseActivity) {
        L.v(f53740p0, "bind");
        synchronized (this.f53747h0) {
            this.f53747h0.add(baseActivity);
        }
    }

    public void s() {
        try {
            this.f53748i0.msgControl(22, String.valueOf(getResources().getConfiguration().orientation));
            this.f53748i0.msgControl(23, "");
        } catch (Throwable unused) {
        }
    }
}
