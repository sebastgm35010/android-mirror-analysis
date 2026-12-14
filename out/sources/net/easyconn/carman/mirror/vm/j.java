package net.easyconn.carman.mirror.vm;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static j f56180b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f56181a;

    public static j a() {
        if (f56180b == null) {
            synchronized (j.class) {
                try {
                    if (f56180b == null) {
                        f56180b = new j();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f56180b;
    }

    public void b(String str, boolean z6) {
        List list = this.f56181a;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (u3.i iVar : this.f56181a) {
            if (iVar != null) {
                iVar.a(str, z6);
            }
        }
    }

    public void c(u3.i iVar) {
        if (this.f56181a == null) {
            this.f56181a = new ArrayList();
        }
        if (iVar == null || this.f56181a.contains(iVar)) {
            return;
        }
        this.f56181a.add(iVar);
    }

    public void d(u3.i iVar) {
        List list = this.f56181a;
        if (list == null || iVar == null) {
            return;
        }
        list.remove(iVar);
    }
}
