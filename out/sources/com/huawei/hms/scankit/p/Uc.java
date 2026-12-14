package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Uc implements Sc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Sc> f44239a = new ArrayList();

    @Override // com.huawei.hms.scankit.p.Sc
    public void a(Pc pc, long j7) {
        Iterator<Sc> it = this.f44239a.iterator();
        while (it.hasNext()) {
            it.next().a(pc, j7);
        }
    }

    public void a(Sc sc) {
        if (this.f44239a == null) {
            this.f44239a = new ArrayList();
        }
        this.f44239a.add(sc);
    }
}
