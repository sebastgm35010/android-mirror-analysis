package com.huawei.hms.scankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import com.huawei.hms.scankit.p.C0591i;
import com.huawei.hms.scankit.p.Fb;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class HandlerC0545a extends Handler implements com.huawei.hms.scankit.aiscan.common.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f43639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f43640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumC0153a f43642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f43643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0591i f43644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewfinderView f43645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f43646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f43647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f43648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private A f43649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f43650l;

    /* JADX INFO: renamed from: com.huawei.hms.scankit.a$a, reason: collision with other inner class name */
    private enum EnumC0153a {
        PREVIEW,
        SUCCESS,
        DONE
    }

    HandlerC0545a(Context context, ViewfinderView viewfinderView, B b7, Collection<BarcodeFormat> collection, Map<EnumC0549d, ?> map, String str, C0591i c0591i, Rect rect, int i7, boolean z6, boolean z7) {
        this.f43645g = viewfinderView;
        this.f43639a = b7;
        this.f43641c = i7;
        this.f43643e = context;
        n nVar = new n(context, c0591i, this, collection, map, str, this);
        this.f43640b = nVar;
        nVar.a(rect);
        this.f43640b.a(z7);
        this.f43640b.start();
        this.f43650l = z6;
        c0591i.a(new C(this.f43640b));
        this.f43642d = EnumC0153a.SUCCESS;
        this.f43644f = c0591i;
        c0591i.p();
        com.huawei.hms.scankit.util.a.a("scan-time", "start preview time:" + System.currentTimeMillis());
        f();
        Fb.c(null);
    }

    public void a(A a7) {
        this.f43649k = a7;
    }

    public int b() {
        return this.f43641c;
    }

    public void c(boolean z6) {
        this.f43646h = z6;
    }

    public boolean d() {
        return this.f43648j;
    }

    public void e() {
        this.f43642d = EnumC0153a.DONE;
        this.f43644f.q();
        Message.obtain(this.f43640b.a(), R.id.scankit_quit).sendToTarget();
        try {
            this.f43640b.b();
            this.f43640b.join(50L);
        } catch (InterruptedException unused) {
            com.huawei.hms.scankit.util.a.d("CaptureHandler", "quitSynchronously   wait interrupt");
        }
        this.f43640b = null;
        removeMessages(R.id.scankit_decode_succeeded);
        removeMessages(R.id.scankit_decode_failed);
    }

    public void f() {
        if (this.f43642d == EnumC0153a.SUCCESS) {
            this.f43642d = EnumC0153a.PREVIEW;
            this.f43644f.o();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        HmsScan hmsScan;
        int i7 = message.what;
        if (i7 == R.id.scankit_restart_preview) {
            f();
            return;
        }
        if (i7 != R.id.scankit_decode_succeeded) {
            if (i7 == R.id.scankit_decode_failed) {
                this.f43642d = EnumC0153a.PREVIEW;
                this.f43644f.o();
                return;
            }
            return;
        }
        this.f43642d = EnumC0153a.SUCCESS;
        Object obj = message.obj;
        if (obj instanceof HmsScan[]) {
            HmsScan[] hmsScanArr = (HmsScan[]) obj;
            if (hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.isEmpty(hmsScan.originalValue)) {
                com.huawei.hms.scankit.util.a.c("CaptureHandler", "retrieve  HmsScan lenth is 0");
            } else {
                com.huawei.hms.scankit.util.a.c("CaptureHandler", "scan successful");
                Bitmap bitmapDecodeByteArray = null;
                float f7 = 0.0f;
                if (this.f43647i) {
                    com.huawei.hms.scankit.util.a.c("CaptureHandler", "scan successful & return bitmap");
                    Bundle data = message.getData();
                    if (data != null) {
                        byte[] byteArray = data.getByteArray("barcode_bitmap");
                        f7 = data.getFloat("barcode_scaled_factor", 0.0f);
                        if (byteArray != null && byteArray.length > 0) {
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        }
                    }
                    this.f43639a.a(hmsScanArr, bitmapDecodeByteArray, f7);
                } else {
                    this.f43639a.a(hmsScanArr, null, 0.0f);
                }
                if (!this.f43650l) {
                    return;
                }
            }
            f();
        }
    }

    private com.huawei.hms.scankit.aiscan.common.z b(com.huawei.hms.scankit.aiscan.common.z zVar) {
        float fB;
        float fC;
        int iMax;
        Point pointB = com.huawei.hms.scankit.util.c.b(this.f43643e);
        Point pointE = this.f43644f.e();
        int i7 = pointB.x;
        int i8 = pointB.y;
        if (i7 < i8) {
            float f7 = (i7 * 1.0f) / pointE.y;
            float f8 = (i8 * 1.0f) / pointE.x;
            fB = (zVar.b() * f7) - (Math.max(pointB.x, pointE.y) / 2.0f);
            fC = zVar.c() * f8;
            iMax = Math.min(pointB.y, pointE.x);
        } else {
            float f9 = (i7 * 1.0f) / pointE.x;
            float f10 = (i8 * 1.0f) / pointE.y;
            fB = (zVar.b() * f9) - (Math.min(pointB.y, pointE.y) / 2.0f);
            fC = zVar.c() * f10;
            iMax = Math.max(pointB.x, pointE.x);
        }
        return new com.huawei.hms.scankit.aiscan.common.z(fB, fC - (iMax / 2.0f));
    }

    public boolean a() {
        A a7 = this.f43649k;
        if (a7 != null) {
            return a7.a();
        }
        return false;
    }

    public boolean c() {
        return this.f43647i;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.A
    public void a(com.huawei.hms.scankit.aiscan.common.z zVar) {
        if (this.f43645g != null) {
            this.f43645g.a(b(zVar));
        }
    }

    public void a(boolean z6) {
        this.f43647i = z6;
    }

    public void b(boolean z6) {
        this.f43648j = z6;
    }
}
