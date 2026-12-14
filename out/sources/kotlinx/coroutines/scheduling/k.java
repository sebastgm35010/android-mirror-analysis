package kotlinx.coroutines.scheduling;

import com.mapbox.search.result.SearchAddress;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends h {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Runnable f53193g0;

    public k(Runnable runnable, long j7, i iVar) {
        super(j7, iVar);
        this.f53193g0 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f53193g0.run();
        } finally {
            this.f53191f0.a();
        }
    }

    public String toString() {
        return "Task[" + r0.a(this.f53193g0) + '@' + r0.b(this.f53193g0) + SearchAddress.SEPARATOR + this.f53190b + SearchAddress.SEPARATOR + this.f53191f0 + ']';
    }
}
