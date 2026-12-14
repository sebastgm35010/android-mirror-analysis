package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
final class i1 implements u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f53051b;

    public i1(boolean z6) {
        this.f53051b = z6;
    }

    @Override // kotlinx.coroutines.u1
    public m2 c() {
        return null;
    }

    @Override // kotlinx.coroutines.u1
    public boolean isActive() {
        return this.f53051b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(isActive() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
