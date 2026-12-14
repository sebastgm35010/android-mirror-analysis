package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class i {

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52889b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f52890f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f52891g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        /* synthetic */ Object f52892h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        int f52893i0;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f52892h0 = obj;
            this.f52893i0 |= Integer.MIN_VALUE;
            return i.c(null, null, false, this);
        }
    }

    public static final Object b(f fVar, c1.v vVar, Continuation continuation) throws Throwable {
        Object objC = c(fVar, vVar, true, continuation);
        return objC == kotlin.coroutines.intrinsics.a.c() ? objC : Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlinx.coroutines.flow.f] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, kotlinx.coroutines.flow.f] */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0095 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(kotlinx.coroutines.flow.f r6, c1.v r7, boolean r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.i.a
            if (r0 == 0) goto L13
            r0 = r9
            kotlinx.coroutines.flow.i$a r0 = (kotlinx.coroutines.flow.i.a) r0
            int r1 = r0.f52893i0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52893i0 = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.i$a r0 = new kotlinx.coroutines.flow.i$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f52892h0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.c()
            int r2 = r0.f52893i0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L57
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            boolean r6 = r0.f52891g0
            java.lang.Object r7 = r0.f52890f0
            c1.v r7 = (c1.v) r7
            java.lang.Object r8 = r0.f52889b
            kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
            kotlin.ResultKt.b(r9)     // Catch: java.lang.Throwable -> L39
        L35:
            r5 = r8
            r8 = r6
            r6 = r5
            goto L5d
        L39:
            r8 = move-exception
            goto L9c
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            boolean r6 = r0.f52891g0
            java.lang.Object r7 = r0.f52890f0
            c1.v r7 = (c1.v) r7
            java.lang.Object r8 = r0.f52889b
            kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.f) r8
            kotlin.ResultKt.b(r9)     // Catch: java.lang.Throwable -> L39
            c1.j r9 = (c1.j) r9     // Catch: java.lang.Throwable -> L39
            java.lang.Object r9 = r9.l()     // Catch: java.lang.Throwable -> L39
            goto L6f
        L57:
            kotlin.ResultKt.b(r9)
            kotlinx.coroutines.flow.g.p(r6)
        L5d:
            r0.f52889b = r6     // Catch: java.lang.Throwable -> L98
            r0.f52890f0 = r7     // Catch: java.lang.Throwable -> L98
            r0.f52891g0 = r8     // Catch: java.lang.Throwable -> L98
            r0.f52893i0 = r4     // Catch: java.lang.Throwable -> L98
            java.lang.Object r9 = r7.p(r0)     // Catch: java.lang.Throwable -> L98
            if (r9 != r1) goto L6c
            return r1
        L6c:
            r5 = r8
            r8 = r6
            r6 = r5
        L6f:
            boolean r2 = c1.j.i(r9)     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L85
            java.lang.Throwable r8 = c1.j.e(r9)     // Catch: java.lang.Throwable -> L39
            if (r8 != 0) goto L84
            if (r6 == 0) goto L81
            r6 = 0
            c1.k.a(r7, r6)
        L81:
            kotlin.Unit r6 = kotlin.Unit.f48771a
            return r6
        L84:
            throw r8     // Catch: java.lang.Throwable -> L39
        L85:
            java.lang.Object r9 = c1.j.g(r9)     // Catch: java.lang.Throwable -> L39
            r0.f52889b = r8     // Catch: java.lang.Throwable -> L39
            r0.f52890f0 = r7     // Catch: java.lang.Throwable -> L39
            r0.f52891g0 = r6     // Catch: java.lang.Throwable -> L39
            r0.f52893i0 = r3     // Catch: java.lang.Throwable -> L39
            java.lang.Object r9 = r8.emit(r9, r0)     // Catch: java.lang.Throwable -> L39
            if (r9 != r1) goto L35
            return r1
        L98:
            r6 = move-exception
            r5 = r8
            r8 = r6
            r6 = r5
        L9c:
            throw r8     // Catch: java.lang.Throwable -> L9d
        L9d:
            r9 = move-exception
            if (r6 == 0) goto La3
            c1.k.a(r7, r8)
        La3:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.i.c(kotlinx.coroutines.flow.f, c1.v, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
