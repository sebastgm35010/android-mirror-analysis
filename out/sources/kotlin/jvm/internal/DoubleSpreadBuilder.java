package kotlin.jvm.internal;

import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lkotlin/jvm/internal/DoubleSpreadBuilder;", "Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", "", bc.aM, "([D)I", "", EasyDriveProp.VALUE, "", "g", "(D)V", bc.aI, "()[D", "d", "[D", "values", "size", "<init>", "(I)V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public final class DoubleSpreadBuilder extends PrimitiveSpreadBuilder<double[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final double[] values;

    public DoubleSpreadBuilder(int i7) {
        super(i7);
        this.values = new double[i7];
    }

    public final void g(double value) {
        double[] dArr = this.values;
        int position = getPosition();
        d(position + 1);
        dArr[position] = value;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int c(double[] dArr) {
        Intrinsics.j(dArr, "<this>");
        return dArr.length;
    }

    public final double[] i() {
        return (double[]) f(this.values, new double[e()]);
    }
}
