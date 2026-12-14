package kotlin.coroutines.jvm.internal;

import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"", "primitive", "Ljava/lang/Boolean;", bc.aB, "(Z)Ljava/lang/Boolean;", "", "Ljava/lang/Integer;", "d", "(I)Ljava/lang/Integer;", "", "Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "", "Ljava/lang/Float;", bc.aL, "(F)Ljava/lang/Float;", "", "Ljava/lang/Double;", "b", "(D)Ljava/lang/Double;", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
@JvmName(name = "Boxing")
public final class Boxing {
    public static final Boolean a(boolean z6) {
        return Boolean.valueOf(z6);
    }

    public static final Double b(double d7) {
        return new Double(d7);
    }

    public static final Float c(float f7) {
        return new Float(f7);
    }

    public static final Integer d(int i7) {
        return new Integer(i7);
    }

    public static final Long e(long j7) {
        return new Long(j7);
    }
}
