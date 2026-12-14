package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class b3 extends CancellationException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient z1 f52810b;

    public b3(String str, z1 z1Var) {
        super(str);
        this.f52810b = z1Var;
    }
}
