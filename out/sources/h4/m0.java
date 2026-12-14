package h4;

/* JADX INFO: loaded from: classes8.dex */
public class m0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f47846h;

    public m0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
        this.f47846h = false;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67136;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        this.f47846h = true;
        this.f57083g.c0();
        return 0;
    }
}
