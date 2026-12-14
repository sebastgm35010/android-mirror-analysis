package net.easyconn.carman.common.base;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f54339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f54340g;

    public boolean a() {
        double dSqrt = Math.sqrt(Math.pow(this.f54339f, 2.0d) + Math.pow(this.f54340g, 2.0d));
        L.d("MCUDataConfig", "isSimpleLayout(): " + dSqrt);
        return dSqrt < 4.5d;
    }
}
