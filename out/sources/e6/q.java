package e6;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {

    public static abstract class a {
        public abstract a a(String str, String str2);

        public abstract a b();

        public abstract q c();

        public abstract a d(String str);

        public abstract a e(o oVar, Executor executor);
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(ByteBuffer byteBuffer);

    public abstract void d();

    public static abstract class b {
        public abstract void onFailed(q qVar, r rVar, c cVar);

        public abstract void onReadCompleted(q qVar, r rVar, ByteBuffer byteBuffer);

        public abstract void onRedirectReceived(q qVar, r rVar, String str);

        public abstract void onResponseStarted(q qVar, r rVar);

        public abstract void onSucceeded(q qVar, r rVar);

        public void onCanceled(q qVar, r rVar) {
        }
    }
}
