package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes7.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i7, Class cls, String str, String str2, int i8) {
        super(i7, CallableReference.NO_RECEIVER, cls, str, str2, i8);
    }

    public FunctionReferenceImpl(int i7, Object obj, Class cls, String str, String str2, int i8) {
        super(i7, obj, cls, str, str2, i8);
    }
}
