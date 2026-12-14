package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001aO\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "iterator", "", "size", "step", "", "partialWindows", "reuseBuffer", "", bc.aB, "(Ljava/util/Iterator;IIZZ)Ljava/util/Iterator;", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
public final class SlidingWindowKt {

    static final class a extends RestrictedSuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f48855b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f48856f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f48857g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f48858h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private /* synthetic */ Object f48859i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        final /* synthetic */ int f48860j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        final /* synthetic */ int f48861k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        final /* synthetic */ Iterator f48862l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        final /* synthetic */ boolean f48863m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        final /* synthetic */ boolean f48864n0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i7, int i8, Iterator it, boolean z6, boolean z7, Continuation continuation) {
            super(2, continuation);
            this.f48860j0 = i7;
            this.f48861k0 = i8;
            this.f48862l0 = it;
            this.f48863m0 = z6;
            this.f48864n0 = z7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.f48860j0, this.f48861k0, this.f48862l0, this.f48863m0, this.f48864n0, continuation);
            aVar.f48859i0 = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:54:0x0105  */
        /* JADX WARN: Code duplicated, block: B:55:0x0107  */
        /* JADX WARN: Code duplicated, block: B:58:0x011a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:80:0x00f4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x0101 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:16:0x0055). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0118 -> B:59:0x011b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0146 -> B:72:0x0149). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 360
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.SlidingWindowKt.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
            return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static final Iterator a(Iterator iterator, int i7, int i8, boolean z6, boolean z7) {
        Intrinsics.j(iterator, "iterator");
        return !iterator.hasNext() ? EmptyIterator.f48833b : SequencesKt__SequenceBuilderKt.a(new a(i7, i8, iterator, z7, z6, null));
    }
}
