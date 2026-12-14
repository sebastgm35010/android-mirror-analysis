package com.google.android.libraries.navigation.internal.aag;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MotionEvent f7069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MotionEvent f7070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f7071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7078k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7079l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7080m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7081n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f7082o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f7083p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7084q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7085r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7086s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f f7087t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final i f7088u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f7089v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final LinkedList f7090w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f7091x;

    public j(Context context, i iVar, boolean z6) {
        ArrayList arrayList = new ArrayList();
        this.f7089v = arrayList;
        this.f7071d = new ArrayList();
        this.f7090w = new LinkedList();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f7068a = context;
        this.f7088u = iVar;
        this.f7082o = viewConfiguration.getScaledEdgeSlop();
        arrayList.add(new o(iVar));
        if (z6) {
            arrayList.add(new k(iVar));
        } else {
            arrayList.add(new n(iVar));
        }
        arrayList.add(new m(iVar));
        arrayList.add(new q(iVar));
        f fVar = new f(context, iVar, new Handler(Looper.getMainLooper()));
        this.f7087t = fVar;
        fVar.f7064w = true;
        fVar.f7052k = iVar;
    }

    public static float a(MotionEvent motionEvent, int i7) {
        return motionEvent.getX(i7) + (motionEvent.getRawX() - motionEvent.getX());
    }

    public static float b(MotionEvent motionEvent, int i7) {
        return motionEvent.getY(i7) + (motionEvent.getRawY() - motionEvent.getY());
    }

    public final void c() {
        for (c cVar : this.f7071d) {
            s.c(cVar.f7037b);
            cVar.b(this);
        }
    }

    public final void d() {
        this.f7069b = null;
        this.f7070c = null;
        this.f7085r = false;
        this.f7086s = false;
        this.f7071d.clear();
        Iterator it = this.f7090w.iterator();
        while (it.hasNext()) {
            ((g) it.next()).g();
        }
        this.f7090w.clear();
        for (c cVar : this.f7089v) {
            if (cVar.f7037b) {
                cVar.b(this);
            }
        }
    }

    public final void e(MotionEvent motionEvent) {
        this.f7070c = MotionEvent.obtain(motionEvent);
        this.f7078k = -1.0f;
        this.f7079l = -1.0f;
        MotionEvent motionEvent2 = this.f7069b;
        float x6 = motionEvent2.getX(0);
        float y6 = motionEvent2.getY(0);
        float x7 = motionEvent2.getX(motionEvent2.getPointerCount() - 1);
        float y7 = motionEvent2.getY(motionEvent2.getPointerCount() - 1);
        float x8 = motionEvent.getX(0);
        float y8 = motionEvent.getY(0);
        float f7 = x7 - x6;
        float x9 = motionEvent.getX(motionEvent.getPointerCount() - 1) - x8;
        float y9 = motionEvent.getY(motionEvent.getPointerCount() - 1) - y8;
        this.f7074g = f7;
        this.f7075h = y7 - y6;
        this.f7076i = x9;
        this.f7077j = y9;
        this.f7072e = x8 + (x9 * 0.5f);
        this.f7073f = y8 + (y9 * 0.5f);
        motionEvent.getEventTime();
        motionEvent2.getEventTime();
        this.f7080m = motionEvent.getPressure(0) + motionEvent.getPressure(motionEvent.getPointerCount() - 1);
        this.f7081n = motionEvent2.getPressure(0) + motionEvent2.getPressure(motionEvent2.getPointerCount() - 1);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    public final void f(MotionEvent motionEvent) {
        boolean z6;
        int i7;
        int action = motionEvent.getAction();
        if (this.f7090w.isEmpty()) {
            this.f7091x = motionEvent.getEventTime();
        }
        this.f7090w.addLast(new a(motionEvent));
        if (this.f7090w.size() > 20) {
            ((g) this.f7090w.removeFirst()).g();
        }
        while (((g) this.f7090w.getLast()).f() - ((g) this.f7090w.getFirst()).f() >= 250 && this.f7090w.size() > 3) {
            ((g) this.f7090w.removeFirst()).g();
        }
        if (action == 1) {
            z6 = true;
        } else {
            if (action == 3) {
                this.f7086s = false;
            } else if (action == 6 || action == 262) {
                z6 = true;
            }
            z6 = false;
        }
        if (this.f7086s) {
            for (c cVar : this.f7089v) {
                if (!cVar.f7037b) {
                    long j7 = this.f7091x;
                    LinkedList linkedList = this.f7090w;
                    List list = this.f7071d;
                    if (cVar.e() && !list.isEmpty()) {
                        i7 = 1;
                        break;
                    }
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            if (z6 == cVar.g()) {
                                i7 = cVar.i(j7, linkedList, list);
                                break;
                            }
                            break;
                        } else if (((c) it.next()).e()) {
                            s.c(list.size() == 1);
                        }
                        i7 = 1;
                        break;
                    }
                    int i8 = i7 - 1;
                    if (i8 == 1) {
                        break;
                    }
                    if (i8 != 2) {
                        continue;
                    } else {
                        if (cVar.f7037b) {
                            throw new IllegalStateException("Gesture already active: ".concat(cVar.getClass().getName()));
                        }
                        boolean zD = cVar.d(this);
                        cVar.f7037b = zD;
                        if (zD) {
                            this.f7071d.add(cVar);
                        }
                    }
                }
            }
        }
        if (z6) {
            c();
            this.f7086s = false;
        }
    }
}
