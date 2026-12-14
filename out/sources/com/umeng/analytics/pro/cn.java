package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes7.dex */
public final class cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f46245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46246c;

    public cn() {
        this("", (byte) 0, 0);
    }

    public boolean a(cn cnVar) {
        return this.f46244a.equals(cnVar.f46244a) && this.f46245b == cnVar.f46245b && this.f46246c == cnVar.f46246c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof cn) {
            return a((cn) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f46244a + "' type: " + ((int) this.f46245b) + " seqid:" + this.f46246c + ">";
    }

    public cn(String str, byte b7, int i7) {
        this.f46244a = str;
        this.f46245b = b7;
        this.f46246c = i7;
    }
}
