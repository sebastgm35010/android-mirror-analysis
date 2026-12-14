package u0;

/* JADX INFO: loaded from: classes7.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f60323a = {"CONNECT", "DISCONNECT", "EVENT", "ACK", "ERROR", "BINARY_EVENT", "BINARY_ACK"};

    public interface a {

        /* JADX INFO: renamed from: u0.e$a$a, reason: collision with other inner class name */
        public interface InterfaceC0367a {
            void a(d dVar);
        }

        void a(InterfaceC0367a interfaceC0367a);

        void add(String str);

        void add(byte[] bArr);

        void destroy();
    }

    public interface b {

        public interface a {
            void call(Object[] objArr);
        }

        void a(d dVar, a aVar);
    }
}
