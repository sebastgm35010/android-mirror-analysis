package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;

/* JADX INFO: loaded from: classes8.dex */
public class g implements ILoggerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f59742a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f59743b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LinkedBlockingQueue f59744c = new LinkedBlockingQueue();

    @Override // org.slf4j.ILoggerFactory
    public synchronized i6.a a(String str) {
        f fVar;
        fVar = (f) this.f59743b.get(str);
        if (fVar == null) {
            fVar = new f(str, this.f59744c, this.f59742a);
            this.f59743b.put(str, fVar);
        }
        return fVar;
    }

    public void b() {
        this.f59743b.clear();
        this.f59744c.clear();
    }

    public LinkedBlockingQueue c() {
        return this.f59744c;
    }

    public List d() {
        return new ArrayList(this.f59743b.values());
    }

    public void e() {
        this.f59742a = true;
    }
}
