package net.easyconn.carman.sdk_communication;

import android.content.Context;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes8.dex */
public class a0 extends z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f56888q = "PXCForAutoTest";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f56889p;

    public a0(Context context, q qVar, o oVar) {
        super(context, "PXCForAutoTest", qVar);
        w(new m4.e(qVar));
        w(new h4.j(qVar, oVar));
        w(new h4.r(qVar, oVar));
        w(new h4.o0(qVar, oVar));
        w(new h4.m(qVar, oVar));
    }

    public boolean D() {
        return this.f56889p;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public boolean o(b bVar) {
        return Protocol.DEFAULT_HOST.equalsIgnoreCase(bVar.c());
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void s() {
        super.s();
        L.enableLogcat(true);
    }

    public String toString() {
        return f56888q;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void v() {
        super.v();
        L.enableLogcat(false);
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void x() {
        super.x();
    }
}
