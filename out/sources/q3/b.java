package q3;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f60010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f60011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f60012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f60013d;

    public b(boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f60010a = z6;
        this.f60011b = z7;
        this.f60012c = z8;
        this.f60013d = z9;
    }

    public boolean a() {
        return this.f60011b;
    }

    public boolean b() {
        return this.f60010a;
    }

    public boolean c() {
        return this.f60012c;
    }

    public boolean d() {
        return this.f60013d;
    }

    public String toString() {
        return "AppInfoConfig{supportSms=" + this.f60010a + ", supportQQ=" + this.f60011b + ", supportWechat=" + this.f60012c + ", supportWhatsApp=" + this.f60013d + '}';
    }
}
