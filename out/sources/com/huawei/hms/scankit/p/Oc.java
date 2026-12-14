package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
public final class Oc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Va f44128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Pa f44129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Ya f44130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44131d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Ic f44132e;

    public static boolean a(int i7) {
        return i7 >= 0 && i7 < 8;
    }

    public void b(int i7) {
        this.f44131d = i7;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f44128a);
        sb.append("\n ecLevel: ");
        sb.append(this.f44129b);
        sb.append("\n version: ");
        sb.append(this.f44130c);
        sb.append("\n maskPattern: ");
        sb.append(this.f44131d);
        sb.append(">>\n");
        return sb.toString();
    }

    public Ic a() {
        return this.f44132e;
    }

    public void a(Va va) {
        this.f44128a = va;
    }

    public void a(Pa pa) {
        this.f44129b = pa;
    }

    public void a(Ya ya) {
        this.f44130c = ya;
    }

    public void a(Ic ic) {
        this.f44132e = ic;
    }
}
