package kotlin.io.path;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, d2 = {"Lkotlin/io/path/PathTreeWalk;", "Lkotlin/sequences/Sequence;", "j$/nio/file/Path", "", "g", "()Ljava/util/Iterator;", "f", "iterator", bc.aB, "Lj$/nio/file/Path;", TtmlNode.START, "", "Lkotlin/io/path/PathWalkOption;", "b", "[Lkotlin/io/path/PathWalkOption;", "options", "", bc.aM, "()Z", "followLinks", "j$/nio/file/LinkOption", "j", "()[Lj$/nio/file/LinkOption;", "linkOptions", bc.aI, "includeDirectories", "k", "isBFS", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 9, 0})
@ExperimentalPathApi
public final class PathTreeWalk implements Sequence<Path> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Path start;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PathWalkOption[] options;

    static final class a extends RestrictedSuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f49055b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f49056f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        Object f49057g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        Object f49058h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        Object f49059i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        int f49060j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private /* synthetic */ Object f49061k0;

        a(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = PathTreeWalk.this.new a(continuation);
            aVar.f49061k0 = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0084  */
        /* JADX WARN: Code duplicated, block: B:15:0x0096  */
        /* JADX WARN: Code duplicated, block: B:20:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:22:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:27:0x00e0 A[PHI: r1 r5 r6 r7 r8 r13
  0x00e0: PHI (r1v3 kotlin.io.path.a) = (r1v5 kotlin.io.path.a), (r1v6 kotlin.io.path.a) binds: [B:26:0x00d9, B:21:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r5v2 kotlin.collections.ArrayDeque) = (r5v4 kotlin.collections.ArrayDeque), (r5v5 kotlin.collections.ArrayDeque) binds: [B:26:0x00d9, B:21:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r6v4 kotlin.sequences.SequenceScope) = (r6v6 kotlin.sequences.SequenceScope), (r6v7 kotlin.sequences.SequenceScope) binds: [B:26:0x00d9, B:21:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r7v2 kotlin.io.path.PathTreeWalk) = (r7v10 kotlin.io.path.PathTreeWalk), (r7v11 kotlin.io.path.PathTreeWalk) binds: [B:26:0x00d9, B:21:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r8v3 j$.nio.file.Path) = (r8v5 j$.nio.file.Path), (r8v6 j$.nio.file.Path) binds: [B:26:0x00d9, B:21:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r13v3 kotlin.io.path.b) = (r13v6 kotlin.io.path.b), (r13v11 kotlin.io.path.b) binds: [B:26:0x00d9, B:21:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:29:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:30:0x0103  */
        /* JADX WARN: Code duplicated, block: B:32:0x010d  */
        /* JADX WARN: Code duplicated, block: B:39:0x011f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x0133 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x007d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f6 -> B:11:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00f8 -> B:11:0x007d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:32:0x010d
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 311
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathTreeWalk.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
            return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    static final class b extends RestrictedSuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f49063b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f49064f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        Object f49065g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        Object f49066h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        Object f49067i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        int f49068j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private /* synthetic */ Object f49069k0;

        b(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = PathTreeWalk.this.new b(continuation);
            bVar.f49069k0 = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x014c  */
        /* JADX WARN: Code duplicated, block: B:45:0x0171  */
        /* JADX WARN: Code duplicated, block: B:50:0x0192  */
        /* JADX WARN: Code duplicated, block: B:52:0x0198  */
        /* JADX WARN: Code duplicated, block: B:54:0x01ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:57:0x01bb A[PHI: r1 r4 r7 r8 r9 r15
  0x01bb: PHI (r1v9 kotlin.io.path.a) = (r1v7 kotlin.io.path.a), (r1v11 kotlin.io.path.a) binds: [B:51:0x0196, B:56:0x01b4] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r4v18 kotlin.collections.ArrayDeque) = (r4v16 kotlin.collections.ArrayDeque), (r4v20 kotlin.collections.ArrayDeque) binds: [B:51:0x0196, B:56:0x01b4] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r7v9 kotlin.sequences.SequenceScope) = (r7v7 kotlin.sequences.SequenceScope), (r7v11 kotlin.sequences.SequenceScope) binds: [B:51:0x0196, B:56:0x01b4] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r8v15 kotlin.io.path.PathTreeWalk) = (r8v13 kotlin.io.path.PathTreeWalk), (r8v25 kotlin.io.path.PathTreeWalk) binds: [B:51:0x0196, B:56:0x01b4] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r9v11 j$.nio.file.Path) = (r9v9 j$.nio.file.Path), (r9v13 j$.nio.file.Path) binds: [B:51:0x0196, B:56:0x01b4] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r15v22 kotlin.io.path.b) = (r15v14 kotlin.io.path.b), (r15v23 kotlin.io.path.b) binds: [B:51:0x0196, B:56:0x01b4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:59:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:60:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:73:0x018c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x015f A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01d1 -> B:39:0x0145). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01d3 -> B:39:0x0145). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 540
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathTreeWalk.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
            return ((b) create(sequenceScope, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private final Iterator f() {
        return SequencesKt__SequenceBuilderKt.a(new a(null));
    }

    private final Iterator g() {
        return SequencesKt__SequenceBuilderKt.a(new b(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h() {
        return ArraysKt___ArraysKt.D(this.options, PathWalkOption.FOLLOW_LINKS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        return ArraysKt___ArraysKt.D(this.options, PathWalkOption.INCLUDE_DIRECTORIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkOption[] j() {
        return LinkFollowing.f49048a.a(h());
    }

    private final boolean k() {
        return ArraysKt___ArraysKt.D(this.options, PathWalkOption.BREADTH_FIRST);
    }

    @Override // kotlin.sequences.Sequence
    /* JADX INFO: renamed from: iterator */
    public Iterator getF52632a() {
        return k() ? f() : g();
    }
}
