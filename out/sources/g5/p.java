package g5;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class p implements f.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f5.e f47734b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Context f47735f0;

    public p(Context context, f5.e eVar) {
        this.f47734b = eVar;
        this.f47735f0 = context;
    }

    @Override // g5.f.n
    public void A() {
        List listY = f.D().y();
        f5.e eVar = this.f47734b;
        if (eVar != null) {
            eVar.f(listY);
        }
    }

    public void a() {
        if (f.D().y().size() <= 1) {
            f.D().L(this);
        } else {
            A();
        }
    }
}
