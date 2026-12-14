package no.nordicsemi.android.support.v18.scanner;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f58944a = new HashSet();

    m() {
    }

    private void b() {
        LinkedList linkedList = new LinkedList();
        for (b.a aVar : this.f58944a) {
            z5.l lVar = aVar.f58916h;
            if ((lVar instanceof o) && ((o) lVar).e()) {
                linkedList.add(aVar);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            this.f58944a.remove((b.a) it.next());
        }
    }

    void a(b.a aVar) {
        this.f58944a.add(aVar);
    }

    boolean c(z5.l lVar) {
        Iterator it = this.f58944a.iterator();
        while (it.hasNext()) {
            z5.l lVar2 = ((b.a) it.next()).f58916h;
            if (lVar2 == lVar) {
                return true;
            }
            if ((lVar2 instanceof o) && ((o) lVar2).d() == lVar) {
                return true;
            }
        }
        return false;
    }

    b.a d(z5.l lVar) {
        for (b.a aVar : this.f58944a) {
            z5.l lVar2 = aVar.f58916h;
            if (lVar2 == lVar) {
                return aVar;
            }
            if ((lVar2 instanceof o) && ((o) lVar2).d() == lVar) {
                this.f58944a.remove(aVar);
                return aVar;
            }
        }
        b();
        return null;
    }
}
