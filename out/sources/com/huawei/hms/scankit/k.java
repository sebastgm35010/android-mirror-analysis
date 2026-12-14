package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderCreator;
import com.huawei.hms.hmsscankit.api.IRemoteFrameDecoderDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import com.huawei.hms.scankit.p.C0575e;
import com.huawei.hms.scankit.p.C0591i;
import com.huawei.hms.scankit.p.C0593ib;
import com.huawei.hms.scankit.p.C0595j;
import com.huawei.hms.scankit.p.C0603l;
import com.huawei.hms.scankit.p.Fb;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class k extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f43905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f43906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f43907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0591i f43908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HandlerC0545a f43909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f43910f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f43911g = 50;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Rect f43912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f43913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private IRemoteFrameDecoderDelegate f43914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f43915k;

    private static class a extends AsyncTask<Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<k> f43916a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<C0595j.a> f43920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<C0595j.a> f43921f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f43917b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f43918c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f43919d = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f43922g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f43923h = 0;

        public a(k kVar) {
            this.f43916a = new WeakReference<>(kVar);
        }

        public void b(int i7) {
            this.f43923h = i7;
            k kVar = this.f43916a.get();
            if (kVar != null) {
                try {
                    kVar.a(this.f43923h, this.f43921f);
                    StringBuilder sb = new StringBuilder();
                    sb.append("ScanCode handle global value");
                    sb.append(this.f43923h);
                    com.huawei.hms.scankit.util.a.c("DecodeHandler", sb.toString());
                } catch (RuntimeException e7) {
                    com.huawei.hms.scankit.util.a.b("DecodeHandler", "RuntimeException: " + e7.getMessage());
                } catch (Exception unused) {
                    com.huawei.hms.scankit.util.a.b("DecodeHandler", "Exception");
                }
            }
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            Log.i("ScankitDecode", "doInBackground: ");
            if (k.f43905a.isCancelled()) {
                return null;
            }
            while (!this.f43918c) {
                if (this.f43917b) {
                    try {
                        Thread.sleep(400L);
                    } catch (InterruptedException unused) {
                        com.huawei.hms.scankit.util.a.c("ScankitDecode", "doInBackground  get InterruptedException  error!!!");
                    }
                    this.f43917b = false;
                } else {
                    k kVar = this.f43916a.get();
                    int i7 = this.f43922g;
                    if (i7 == 0) {
                        this.f43917b = true;
                    } else if (kVar != null) {
                        try {
                            kVar.a(this.f43919d / i7, this.f43920e);
                            StringBuilder sb = new StringBuilder();
                            sb.append("ScanCode handle auto value");
                            sb.append(this.f43919d / this.f43922g);
                            com.huawei.hms.scankit.util.a.c("DecodeHandler", sb.toString());
                            a();
                            this.f43917b = true;
                        } catch (RuntimeException e7) {
                            com.huawei.hms.scankit.util.a.b("DecodeHandler", "RuntimeException: " + e7.getMessage());
                        } catch (Exception unused2) {
                            com.huawei.hms.scankit.util.a.b("DecodeHandler", "Exception");
                        }
                    }
                }
            }
            return null;
        }

        public void a(int i7) {
            this.f43919d += i7;
            this.f43922g++;
        }

        public void a(List<Rect> list, int i7, int i8, boolean z6) {
            if (list == null) {
                com.huawei.hms.scankit.util.a.a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.f43921f = Collections.singletonList(new C0595j.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.f43921f = new ArrayList();
            for (Rect rect : list) {
                int iCenterX = ((rect.centerX() * 2000) / i7) - 1000;
                int iCenterY = ((rect.centerY() * 2000) / i8) - 1000;
                int iWidth = ((rect.width() * 2000) / i7) / 2;
                int iHeight = ((rect.height() * 2000) / i8) / 2;
                this.f43921f.add(new C0595j.a(new Rect(iCenterX - (iWidth / 2), iCenterY - (iHeight / 2), iCenterX + iWidth, iCenterY + iHeight), 1000 / list.size()));
            }
            list.clear();
        }

        public void b(List<Rect> list, int i7, int i8, boolean z6) {
            if (list == null) {
                com.huawei.hms.scankit.util.a.a("ScankitDecode", "areas is null");
                return;
            }
            if (list.size() == 0) {
                this.f43920e = Collections.singletonList(new C0595j.a(new Rect(-100, -100, 100, 100), 1000));
                return;
            }
            this.f43920e = new ArrayList();
            if (z6) {
                int i9 = (i8 > i7 ? i8 - i7 : i7 - i8) >> 1;
                for (Rect rect : list) {
                    int iCenterY = (((rect.centerY() + i9) * 2000) / i7) - 1000;
                    int iCenterX = ((rect.centerX() * 2000) / i8) - 1000;
                    int iHeight = ((rect.height() * 2000) / i7) / 2;
                    int iWidth = ((rect.width() * 2000) / i8) / 2;
                    this.f43920e.add(new C0595j.a(new Rect(iCenterY - (iHeight / 2), iCenterX - (iWidth / 2), iCenterY + iHeight, iCenterX + iWidth), 1000 / list.size()));
                }
                return;
            }
            for (Rect rect2 : list) {
                int iCenterX2 = ((rect2.centerX() * 2000) / i7) - 1000;
                int iCenterY2 = ((rect2.centerY() * 2000) / i8) - 1000;
                int iWidth2 = ((rect2.width() * 2000) / i7) / 2;
                int iHeight2 = ((rect2.height() * 2000) / i8) / 2;
                this.f43920e.add(new C0595j.a(new Rect(iCenterX2 - (iWidth2 / 2), iCenterY2 - (iHeight2 / 2), iCenterX2 + iWidth2, iCenterY2 + iHeight2), 1000 / list.size()));
            }
            list.clear();
        }

        private void a() {
            this.f43919d = 0;
            this.f43922g = 0;
        }
    }

    k(Context context, C0591i c0591i, HandlerC0545a handlerC0545a, Map<EnumC0549d, Object> map, Rect rect, boolean z6) {
        this.f43915k = false;
        this.f43907c = context;
        this.f43908d = c0591i;
        this.f43909e = handlerC0545a;
        this.f43912h = rect;
        if (f43905a == null) {
            a aVar = new a(this);
            f43905a = aVar;
            aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        }
        this.f43913i = 0;
        this.f43915k = z6;
        a(context);
    }

    private boolean d() {
        Context context = this.f43907c;
        if (context == null) {
            return true;
        }
        Object systemService = context.getSystemService("window");
        if (!(systemService instanceof WindowManager)) {
            com.huawei.hms.scankit.util.a.c("ScankitDecode", "isScreenPortrait  getSystemService  WINDOW_SERVICE  error!!!");
            return true;
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x < point.y;
    }

    public boolean b(float f7) {
        boolean z6;
        HandlerC0545a handlerC0545a = this.f43909e;
        if (handlerC0545a != null && handlerC0545a.a()) {
            return false;
        }
        try {
            C0603l c0603lG = this.f43908d.g();
            if (c0603lG == null) {
                com.huawei.hms.scankit.util.a.c("ScankitDecode", "Zoom not supported,data is null");
                return false;
            }
            int iC = c0603lG.c();
            int iB = c0603lG.b();
            List<Integer> listA = c0603lG.a();
            float fIntValue = ((listA.get(iB).intValue() * 1.0f) / 100.0f) * f7;
            if (((int) (fIntValue * 100.0f)) > listA.get(iC).intValue()) {
                fIntValue = (iC * 1.0f) / 100.0f;
            }
            if (!this.f43908d.j()) {
                com.huawei.hms.scankit.util.a.c("ScankitDecode", "Zoom not supported");
                return false;
            }
            int iA = a(fIntValue);
            if (iA > iB) {
                this.f43908d.c(iA);
                z6 = true;
            } else {
                this.f43908d.c(iB);
                z6 = false;
            }
            this.f43908d.a(Collections.singletonList(new C0595j.a(new Rect(-150, -150, 150, 150), 1000)));
            return z6;
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b("ScankitDecode", "Zoom not supported,RuntimeException happen");
            return false;
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("ScankitDecode", "Zoom not supported,Exception happen");
            return false;
        }
    }

    public float c() {
        List<Integer> listB = b();
        if (listB == null) {
            return 1.0f;
        }
        return Math.round(listB.get(listB.size() - 1).intValue() / 100.0f);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws RemoteException {
        if (message == null || !this.f43910f) {
            return;
        }
        int i7 = message.what;
        if (i7 == R.id.scankit_decode) {
            int i8 = this.f43913i;
            if (i8 <= 1) {
                this.f43913i = i8 + 1;
                this.f43909e.sendEmptyMessage(R.id.scankit_decode_failed);
                return;
            } else {
                Object obj = message.obj;
                if (obj instanceof byte[]) {
                    a((byte[]) obj, d());
                    return;
                }
                return;
            }
        }
        if (i7 != R.id.scankit_quit) {
            com.huawei.hms.scankit.util.a.c("ScankitDecode", "handleMessage  message.what:" + message.what);
            return;
        }
        this.f43910f = false;
        a aVar = f43905a;
        if (aVar != null) {
            aVar.f43918c = true;
            f43905a.cancel(true);
        }
        Looper.myLooper().quit();
    }

    private void a(Context context) {
        Object objNewInstance;
        try {
            if (this.f43915k) {
                Log.d("ScankitDecode", "use local decoder");
                objNewInstance = DecoderCreator.class.newInstance();
            } else {
                Log.d("ScankitDecode", "use remote decoder");
                try {
                    context = com.huawei.hms.hmsscankit.j.d(context);
                } catch (NoSuchMethodException | InvocationTargetException unused) {
                }
                Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.hms.scankit.DecoderCreator");
                context.getClassLoader().loadClass("com.huawei.hms.scankit.aiscan.common.BarcodeFormat");
                objNewInstance = clsLoadClass.newInstance();
            }
        } catch (ClassNotFoundException unused2) {
            com.huawei.hms.scankit.util.a.a("ScankitDecode", "ClassNotFoundException");
            objNewInstance = null;
        } catch (IllegalAccessException unused3) {
            com.huawei.hms.scankit.util.a.a("ScankitDecode", "IllegalAccessException");
            objNewInstance = null;
        } catch (InstantiationException unused4) {
            com.huawei.hms.scankit.util.a.a("ScankitDecode", "InstantiationException");
            objNewInstance = null;
        }
        try {
            if (objNewInstance instanceof IBinder) {
                this.f43914j = IRemoteDecoderCreator.Stub.asInterface((IBinder) objNewInstance).newRemoteFrameDecoderDelegate();
            } else if (this.f43914j == null) {
                this.f43914j = t.a();
            }
        } catch (RemoteException unused5) {
            com.huawei.hms.scankit.util.a.a("ScankitDecode", "RemoteException");
        }
    }

    public List<Integer> b() {
        return this.f43908d.g().a();
    }

    private void a(byte[] bArr, boolean z6) throws RemoteException {
        com.huawei.hms.scankit.aiscan.common.x[] xVarArrDecode;
        int i7 = this.f43908d.e().x;
        int i8 = this.f43908d.e().y;
        Context context = this.f43907c;
        int rotation = (context == null || !(context instanceof Activity)) ? 0 : ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        if (this.f43909e != null) {
            C0593ib.a aVarA = C0556f.f43872b != null ? C0556f.f43872b.a(false, i7 * i8) : null;
            Bundle bundle = new Bundle();
            bundle.putParcelable("Rect", this.f43912h);
            Point pointB = com.huawei.hms.scankit.util.c.b(this.f43907c);
            if (pointB != null) {
                bundle.putParcelable("Screen", pointB);
            }
            try {
                xVarArrDecode = this.f43914j.decode(bArr, i7, i8, rotation, this.f43909e.b(), ObjectWrapper.wrap(bundle));
            } catch (RemoteException unused) {
                Log.e("ScankitDecode", "RemoteException");
                xVarArrDecode = null;
            }
            if (xVarArrDecode != null && xVarArrDecode.length > 0 && xVarArrDecode[0] != null) {
                if (this.f43909e.d() && xVarArrDecode[0].j() != 1.0f && System.currentTimeMillis() - f43906b > 1000) {
                    com.huawei.hms.scankit.util.a.c("ScankitDecode", "need to zoom" + xVarArrDecode[0].j());
                    if (a(xVarArrDecode[0].j(), xVarArrDecode, aVarA)) {
                        f43906b = System.currentTimeMillis();
                        return;
                    }
                }
                if (xVarArrDecode[0].i() == null) {
                    if (xVarArrDecode[0].k()) {
                        com.huawei.hms.scankit.util.a.c("ScankitDecode", "ScanCode need to globalexposure" + xVarArrDecode[0].f());
                        f43905a.a(xVarArrDecode[0].e(), i7, i8, false);
                        f43905a.b(xVarArrDecode[0].f());
                    } else {
                        com.huawei.hms.scankit.util.a.c("ScankitDecode", "ScanCode need to exposure" + xVarArrDecode[0].d());
                        f43905a.a(xVarArrDecode[0].d());
                        f43905a.b(xVarArrDecode[0].c(), i7, i8, z6);
                    }
                }
                a(xVarArrDecode, bArr, i7, i8, aVarA);
                return;
            }
            this.f43909e.sendEmptyMessage(R.id.scankit_decode_failed);
            if (C0556f.f43872b != null) {
                C0556f.f43872b.a((HmsScan[]) null, aVarA);
            }
        }
    }

    private boolean a(float f7, com.huawei.hms.scankit.aiscan.common.x[] xVarArr, C0593ib.a aVar) {
        if (!b(f7)) {
            return false;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = R.id.scankit_decode_succeeded;
        HmsScan[] hmsScanArrA = Fb.a(xVarArr);
        messageObtain.obj = hmsScanArrA;
        if (C0556f.f43872b != null) {
            C0556f.f43872b.a(hmsScanArrA, aVar);
        }
        this.f43909e.sendMessage(messageObtain);
        return true;
    }

    private void a(com.huawei.hms.scankit.aiscan.common.x[] xVarArr, byte[] bArr, int i7, int i8, C0593ib.a aVar) {
        if (this.f43909e != null) {
            HmsScan[] hmsScanArrA = Fb.a(xVarArr);
            Message messageObtain = Message.obtain(this.f43909e, R.id.scankit_decode_succeeded, hmsScanArrA);
            Log.d("ScankitDecode", "scankit decode succeed msg");
            if (C0556f.f43872b != null) {
                C0556f.f43872b.a(hmsScanArrA, aVar);
            }
            if (this.f43909e.c()) {
                Bundle bundle = new Bundle();
                a(bArr, i7, i8, bundle);
                messageObtain.setData(bundle);
            }
            messageObtain.sendToTarget();
        }
    }

    private static void a(byte[] bArr, int i7, int i8, Bundle bundle) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, i7, i8, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i7, i8), 100, byteArrayOutputStream);
        bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
        bundle.putFloat("barcode_scaled_factor", 1.0f);
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
            Log.e("ScankitDecode", "RemoteException");
        }
    }

    public void a(int i7, List<C0595j.a> list) {
        C0575e c0575eB = this.f43908d.b();
        int iB = c0575eB.b();
        int iC = c0575eB.c();
        int iA = c0575eB.a();
        if (i7 == 0) {
            return;
        }
        int i8 = iA + i7;
        if (i8 <= iB) {
            iB = i8 < iC ? iC : i8;
        }
        this.f43908d.b(iB);
        C0595j c0595jC = this.f43908d.c();
        Rect rectB = c0595jC.b();
        if (c0595jC.a() > 0) {
            if (c0595jC.a() == 1) {
                int iCenterX = rectB.centerX();
                int iCenterY = rectB.centerY();
                if (Math.sqrt(((iCenterX - list.get(0).f44464a.centerX()) * (iCenterX - list.get(0).f44464a.centerX())) + (iCenterY - list.get(0).f44464a.centerY()) + (iCenterY - list.get(0).f44464a.centerY())) > this.f43911g) {
                    list.set(0, new C0595j.a(list.get(0).f44464a, 1000));
                    this.f43908d.a(list.subList(0, 1));
                    return;
                }
                return;
            }
            this.f43908d.a(list);
        }
    }

    public int a(float f7) {
        List<Integer> listB = b();
        if (listB == null) {
            return -3;
        }
        if (listB.size() <= 0) {
            return -4;
        }
        if (Math.abs(f7 - 1.0f) < 1.0E-6f) {
            return 0;
        }
        if (f7 == c()) {
            return listB.size() - 1;
        }
        for (int i7 = 1; i7 < listB.size(); i7++) {
            float f8 = 100.0f * f7;
            if (listB.get(i7).intValue() >= f8 && listB.get(i7 - 1).intValue() <= f8) {
                return i7;
            }
        }
        return -1;
    }
}
