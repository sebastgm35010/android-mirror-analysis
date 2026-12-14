package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public class bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f46162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final db f46163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cp f46164c;

    public bz() {
        this(new cj.a());
    }

    public byte[] a(bq bqVar) throws bw {
        this.f46162a.reset();
        bqVar.write(this.f46164c);
        return this.f46162a.toByteArray();
    }

    public String b(bq bqVar) throws bw {
        return new String(a(bqVar));
    }

    public bz(cr crVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f46162a = byteArrayOutputStream;
        db dbVar = new db(byteArrayOutputStream);
        this.f46163b = dbVar;
        this.f46164c = crVar.a(dbVar);
    }

    public String a(bq bqVar, String str) throws bw {
        try {
            return new String(a(bqVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new bw("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }
}
