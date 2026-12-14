package kotlin.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0013\u0010\u0004\u001a\u00020\u0003*\u00028\u0000H$¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00168\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u0012\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", ExifInterface.GPS_DIRECTION_TRUE, "", bc.aL, "(Ljava/lang/Object;)I", "spreadArgument", "", bc.aB, "(Ljava/lang/Object;)V", "e", "()I", "values", "result", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "I", "size", "b", "d", "(I)V", "position", "", "[Ljava/lang/Object;", "getSpreads$annotations", "()V", "spreads", "<init>", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public abstract class PrimitiveSpreadBuilder<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object[] spreads;

    public PrimitiveSpreadBuilder(int i7) {
        this.size = i7;
        this.spreads = new Object[i7];
    }

    public final void a(Object spreadArgument) {
        Intrinsics.j(spreadArgument, "spreadArgument");
        Object[] objArr = this.spreads;
        int i7 = this.position;
        this.position = i7 + 1;
        objArr[i7] = spreadArgument;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    protected final int getPosition() {
        return this.position;
    }

    protected abstract int c(Object obj);

    protected final void d(int i7) {
        this.position = i7;
    }

    protected final int e() {
        int i7 = this.size - 1;
        int iC = 0;
        if (i7 >= 0) {
            int i8 = 0;
            while (true) {
                Object obj = this.spreads[i8];
                iC += obj != null ? c(obj) : 1;
                if (i8 == i7) {
                    break;
                }
                i8++;
            }
        }
        return iC;
    }

    protected final Object f(Object values, Object result) {
        int i7;
        Intrinsics.j(values, "values");
        Intrinsics.j(result, "result");
        int i8 = this.size - 1;
        int i9 = 0;
        if (i8 >= 0) {
            int i10 = 0;
            int i11 = 0;
            i7 = 0;
            while (true) {
                Object obj = this.spreads[i10];
                if (obj != null) {
                    if (i11 < i10) {
                        int i12 = i10 - i11;
                        System.arraycopy(values, i11, result, i7, i12);
                        i7 += i12;
                    }
                    int iC = c(obj);
                    System.arraycopy(obj, 0, result, i7, iC);
                    i7 += iC;
                    i11 = i10 + 1;
                }
                if (i10 == i8) {
                    break;
                }
                i10++;
            }
            i9 = i11;
        } else {
            i7 = 0;
        }
        int i13 = this.size;
        if (i9 < i13) {
            System.arraycopy(values, i9, result, i7, i13 - i9);
        }
        return result;
    }
}
