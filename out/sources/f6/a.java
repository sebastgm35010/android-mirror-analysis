package f6;

import org.joda.time.p;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends c implements p {
    protected a() {
    }

    public int f() {
        return O().I().b(G());
    }

    public int g() {
        return O().N().b(G());
    }

    public String i(String str) {
        return str == null ? toString() : org.joda.time.format.a.b(str).e(this);
    }

    @Override // f6.c
    public String toString() {
        return super.toString();
    }
}
