package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Wc implements Vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Vc> f44269a = new ArrayList();

    @Override // com.huawei.hms.scankit.p.Vc
    public void a(Pc pc) {
        Iterator<Vc> it = this.f44269a.iterator();
        while (it.hasNext()) {
            it.next().a(pc);
        }
    }

    public void a(Vc vc) {
        if (this.f44269a == null) {
            this.f44269a = new ArrayList();
        }
        this.f44269a.add(vc);
    }
}
