package m0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0.a f53431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f53432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0.a.InterfaceC0268a f53433c;

        a(n0.a aVar, String str, n0.a.InterfaceC0268a interfaceC0268a) {
            this.f53431a = aVar;
            this.f53432b = str;
            this.f53433c = interfaceC0268a;
        }

        @Override // m0.d.b
        public void destroy() {
            this.f53431a.d(this.f53432b, this.f53433c);
        }
    }

    public interface b {
        void destroy();
    }

    public static b a(n0.a aVar, String str, n0.a.InterfaceC0268a interfaceC0268a) {
        aVar.e(str, interfaceC0268a);
        return new a(aVar, str, interfaceC0268a);
    }
}
