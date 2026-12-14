package net.easyconn.carman;

import android.content.Context;
import java.nio.ByteBuffer;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class g2 implements f4.a.InterfaceC0209a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f55318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b0 f55319b;

    public g2(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f55318a = applicationContext;
        this.f55319b = net.easyconn.carman.sdk_communication.h0.k(applicationContext).m();
    }

    @Override // f4.a.InterfaceC0209a
    public void a(ByteBuffer byteBuffer, int i7, int i8, int i9, int i10) {
        net.easyconn.carman.common.base.o0.z().x(0).m(null, byteBuffer, i7, i8, i9, i10, w.n(0).h(), false, 0, "thirdapp");
    }

    @Override // f4.a.InterfaceC0209a
    public void b() {
    }

    @Override // f4.a.InterfaceC0209a
    public boolean isNeutral() {
        return false;
    }

    @Override // f4.a.InterfaceC0209a
    public void log(String str, String str2) {
        L.d(str, str2);
    }

    @Override // f4.a.InterfaceC0209a
    public void logE(String str, String str2) {
        L.e(str, str2);
    }
}
