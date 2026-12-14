package com.huawei.hianalytics.mn.no.op.mn;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class op {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f42974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f42977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f42978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f42979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f42980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f42981h;
    private boolean mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private boolean f42982no;
    private String op;
    private String pq;
    private String qr;
    private String rs;
    private no st;
    private String tu;
    private Map<String, String> uv;

    public op() {
        this.qr = "";
        this.rs = "";
        this.st = new no();
        this.tu = "";
        this.f42974a = "";
        this.f42975b = 10;
        this.f42976c = 7;
        this.f42977d = true;
        this.f42978e = true;
        this.f42979f = false;
        this.f42981h = 0L;
    }

    public String a() {
        return this.rs;
    }

    public String b() {
        return this.tu;
    }

    public String c() {
        return this.f42974a;
    }

    public boolean d() {
        return this.f42977d;
    }

    public boolean e() {
        return this.f42978e;
    }

    public boolean f() {
        return this.f42979f;
    }

    public String g() {
        return this.f42980g;
    }

    public long h() {
        return this.f42981h;
    }

    public Map<String, String> mn() {
        return this.uv;
    }

    public no no() {
        return this.st;
    }

    public int op() {
        return this.f42976c;
    }

    public int pq() {
        return this.f42975b;
    }

    public void qr(String str) {
        this.tu = str;
    }

    public void rs(String str) {
        this.f42974a = str;
    }

    public String st() {
        return this.op;
    }

    public String tu() {
        return this.pq;
    }

    public String uv() {
        return this.qr;
    }

    public op(op opVar) {
        this.qr = "";
        this.rs = "";
        this.st = new no();
        this.tu = "";
        this.f42974a = "";
        this.f42975b = 10;
        this.f42976c = 7;
        this.f42977d = true;
        this.f42978e = true;
        this.f42979f = false;
        this.f42981h = 0L;
        this.st = opVar.st;
        no(opVar.mn);
        mn(opVar.op);
        no(opVar.pq);
        op(opVar.qr);
        pq(opVar.rs);
        qr(opVar.tu);
        rs(opVar.f42974a);
        mn(opVar.f42982no);
        no(opVar.f42975b);
        mn(opVar.f42976c);
        op(opVar.f42977d);
        pq(opVar.f42978e);
        qr(opVar.f42979f);
        mn(opVar.uv);
        st(opVar.f42980g);
        mn(opVar.f42981h);
    }

    public void mn(int i7) {
        this.f42976c = i7;
    }

    public void no(int i7) {
        this.f42975b = i7;
    }

    public void op(String str) {
        this.qr = str;
    }

    public void pq(String str) {
        this.rs = str;
    }

    public void qr(boolean z6) {
        this.f42979f = z6;
    }

    public boolean rs() {
        return this.mn;
    }

    public void st(String str) {
        this.f42980g = str;
    }

    public void mn(long j7) {
        this.f42981h = j7;
    }

    public void no(String str) {
        this.pq = str;
    }

    public void op(boolean z6) {
        this.f42977d = z6;
    }

    public void pq(boolean z6) {
        this.f42978e = z6;
    }

    public boolean qr() {
        return this.f42982no;
    }

    public void mn(String str) {
        this.op = str;
    }

    public void no(boolean z6) {
        this.mn = z6;
    }

    public void mn(Map<String, String> map) {
        this.uv = map;
    }

    public void mn(boolean z6) {
        this.f42982no = z6;
    }
}
