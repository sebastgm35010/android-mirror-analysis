package g6;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e extends c {
    private static final long serialVersionUID = 8019982251647420015L;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final org.joda.time.g f47739f0;

    public e(org.joda.time.g gVar, org.joda.time.h hVar) {
        super(hVar);
        if (gVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!gVar.l()) {
            throw new IllegalArgumentException("The field must be supported");
        }
        this.f47739f0 = gVar;
    }

    @Override // org.joda.time.g
    public boolean k() {
        return this.f47739f0.k();
    }

    public final org.joda.time.g o() {
        return this.f47739f0;
    }
}
