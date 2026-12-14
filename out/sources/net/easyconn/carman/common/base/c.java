package net.easyconn.carman.common.base;

import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends Vector {
    public c() {
        g();
    }

    private void g() {
        int iB = l2.i.b(x.a(), n(), -1);
        if (o() != iB) {
            u(iB, o());
            l2.i.f(x.a(), n(), Integer.valueOf(o()));
        }
    }

    public abstract String n();

    public abstract int o();

    public abstract void u(int i7, int i8);
}
