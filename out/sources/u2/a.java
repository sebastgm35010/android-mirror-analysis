package u2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements v2.a {
    public abstract void a();

    public abstract void b();

    public abstract void c();

    public abstract void d();

    @Override // v2.a
    public void onError(int i7, String str) {
        if (i7 == -100) {
            d();
        } else {
            b();
        }
    }

    @Override // v2.a
    public void onSuccess() {
        c();
    }
}
