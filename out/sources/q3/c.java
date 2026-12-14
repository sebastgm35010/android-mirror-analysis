package q3;

/* JADX INFO: loaded from: classes7.dex */
public class c extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f60014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f60015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f60016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f60017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f60018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f60019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f60020k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f60021l;

    public c(int i7) {
        super(i7);
    }

    public int g() {
        return this.f60016g;
    }

    public int h() {
        return this.f60014e;
    }

    public int i() {
        return this.f60017h;
    }

    public void j(int i7) {
        this.f60016g = i7;
    }

    public void k(String str) {
        this.f60019j = str;
    }

    public void l(String str) {
        this.f60021l = str;
    }

    public void m(String str) {
        this.f60020k = str;
    }

    public void n(int i7) {
        this.f60014e = i7;
    }

    public void o(String str) {
        this.f60018i = str;
    }

    public void p(int i7) {
        this.f60015f = i7;
    }

    public void q(int i7) {
        this.f60017h = i7;
    }

    @Override // q3.f
    public String toString() {
        return "BleHandShakeInnerResponse{channel=" + this.f60014e + ", supportFunction=" + this.f60015f + ", blesdk=" + this.f60016g + ", wpn=" + this.f60017h + ", flavor='" + this.f60018i + "', carBrand='" + this.f60019j + "', carModel='" + this.f60020k + "', carConfig='" + this.f60021l + "', uuid='" + this.f60028b + "', pwd='" + this.f60029c + "'}";
    }
}
