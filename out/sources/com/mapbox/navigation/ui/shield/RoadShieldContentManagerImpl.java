package com.mapbox.navigation.ui.shield;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.q;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0016J1\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015H\u0002J1\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eR\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\u000b\u001a6\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\fj\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/shield/RoadShieldContentManagerImpl;", "Lcom/mapbox/navigation/ui/shield/RoadShieldContentManager;", "shieldResultCache", "Lcom/mapbox/navigation/ui/shield/ShieldResultCache;", "(Lcom/mapbox/navigation/ui/shield/ShieldResultCache;)V", "awaitingCallbacks", "", "Lkotlin/Function0;", "", "mainJob", "Lcom/mapbox/navigation/utils/internal/JobControl;", "resultMap", "Ljava/util/HashMap;", "Lcom/mapbox/navigation/ui/shield/ShieldRequest;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "Lkotlin/collections/HashMap;", "cancelAll", "", "getShields", "", "shieldsToDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidate", "prepareShields", "", "waitForShields", "requests", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadShieldContentManagerImpl implements RoadShieldContentManager {

    @NotNull
    public static final String CANCELED_MESSAGE = "canceled";

    @NotNull
    private final List<Function0<Boolean>> awaitingCallbacks;

    @NotNull
    private final JobControl mainJob;

    @NotNull
    private final HashMap<ShieldRequest, Expected<RouteShieldError, RouteShieldResult>> resultMap;

    @NotNull
    private final ShieldResultCache shieldResultCache;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.shield.RoadShieldContentManagerImpl$getShields$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.shield.RoadShieldContentManagerImpl", f = "RoadShieldContentManagerImpl.kt", i = {0, 0}, l = {87}, m = "getShields", n = {"this", "requests"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoadShieldContentManagerImpl.this.getShields(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoadShieldContentManagerImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidate() {
        Iterator<Function0<Boolean>> it = this.awaitingCallbacks.iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next().invoke()).booleanValue()) {
                it.remove();
            }
        }
    }

    private final Set<ShieldRequest> prepareShields(List<? extends RouteShieldToDownload> shieldsToDownload) {
        List<? extends RouteShieldToDownload> list = shieldsToDownload;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (RouteShieldToDownload routeShieldToDownload : list) {
            ShieldRequest shieldRequest = new ShieldRequest(routeShieldToDownload);
            l.d(this.mainJob.getScope(), null, null, new RoadShieldContentManagerImpl$prepareShields$1$1(routeShieldToDownload, this, shieldRequest, null), 3, null);
            arrayList.add(shieldRequest);
        }
        return CollectionsKt___CollectionsKt.W0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object waitForShields(final Set<ShieldRequest> set, Continuation<? super List<? extends Expected<RouteShieldError, RouteShieldResult>>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.mapbox.navigation.ui.shield.RoadShieldContentManagerImpl$waitForShields$2$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0048 A[LOOP:0: B:16:0x0042->B:18:0x0048, LOOP_END] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                ArrayList arrayList;
                RoadShieldContentManagerImpl roadShieldContentManagerImpl;
                Iterator<T> it;
                boolean z6 = true;
                if (!(!qVar.isCancelled())) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                Set<ShieldRequest> set2 = set;
                RoadShieldContentManagerImpl roadShieldContentManagerImpl2 = this;
                if ((set2 instanceof Collection) && set2.isEmpty()) {
                    arrayList = new ArrayList();
                    Set<ShieldRequest> set3 = set;
                    roadShieldContentManagerImpl = this;
                    it = set3.iterator();
                    while (it.hasNext()) {
                        Object objRemove = roadShieldContentManagerImpl.resultMap.remove((ShieldRequest) it.next());
                        Intrinsics.g(objRemove);
                        Intrinsics.i(objRemove, "resultMap.remove(it)!!");
                        arrayList.add(objRemove);
                    }
                    qVar.resumeWith(Result.b(arrayList));
                } else {
                    Iterator<T> it2 = set2.iterator();
                    while (it2.hasNext()) {
                        if (!roadShieldContentManagerImpl2.resultMap.containsKey((ShieldRequest) it2.next())) {
                            z6 = false;
                        }
                    }
                    arrayList = new ArrayList();
                    Set<ShieldRequest> set4 = set;
                    roadShieldContentManagerImpl = this;
                    it = set4.iterator();
                    while (it.hasNext()) {
                        Object objRemove2 = roadShieldContentManagerImpl.resultMap.remove((ShieldRequest) it.next());
                        Intrinsics.g(objRemove2);
                        Intrinsics.i(objRemove2, "resultMap.remove(it)!!");
                        arrayList.add(objRemove2);
                    }
                    qVar.resumeWith(Result.b(arrayList));
                }
                return Boolean.valueOf(z6);
            }
        };
        if (!((Boolean) function0.invoke()).booleanValue()) {
            this.awaitingCallbacks.add(function0);
            qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.shield.RoadShieldContentManagerImpl$waitForShields$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@Nullable Throwable th) {
                    this.this$0.awaitingCallbacks.remove(function0);
                }
            });
        }
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Override // com.mapbox.navigation.ui.shield.RoadShieldContentManager
    public void cancelAll() {
        Iterator f52632a = this.mainJob.getJob().getChildren().getF52632a();
        while (f52632a.hasNext()) {
            z1.a.a((z1) f52632a.next(), null, 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3 A[LOOP:2: B:37:0x009d->B:39:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[LOOP:3: B:41:0x00ca->B:43:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mapbox.navigation.ui.shield.RoadShieldContentManager
    @Nullable
    public Object getShields(@NotNull List<? extends RouteShieldToDownload> list, @NotNull Continuation<? super List<? extends Expected<RouteShieldError, RouteShieldResult>>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Set<ShieldRequest> setPrepareShields;
        RoadShieldContentManagerImpl roadShieldContentManagerImpl;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it;
        ArrayList arrayList4;
        Iterator it2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWaitForShields = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objWaitForShields);
            setPrepareShields = prepareShields(list);
            try {
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = setPrepareShields;
                anonymousClass1.label = 1;
                objWaitForShields = waitForShields(setPrepareShields, anonymousClass1);
                if (objWaitForShields == objC) {
                    return objC;
                }
                roadShieldContentManagerImpl = this;
            } catch (CancellationException unused) {
                roadShieldContentManagerImpl = this;
                arrayList = new ArrayList();
                for (Object obj : setPrepareShields) {
                    if (roadShieldContentManagerImpl.resultMap.containsKey((ShieldRequest) obj)) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = new ArrayList();
                for (Object obj2 : setPrepareShields) {
                    if (!arrayList.contains((ShieldRequest) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList3 = new ArrayList();
                it = arrayList.iterator();
                while (it.hasNext()) {
                    Expected<RouteShieldError, RouteShieldResult> expectedRemove = roadShieldContentManagerImpl.resultMap.remove((ShieldRequest) it.next());
                    Intrinsics.g(expectedRemove);
                    Intrinsics.i(expectedRemove, "resultMap.remove(it)!!");
                    arrayList3.add(expectedRemove);
                }
                arrayList4 = new ArrayList(kotlin.collections.g.v(arrayList2, 10));
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(ExpectedFactory.createError(new RouteShieldError(((ShieldRequest) it2.next()).getToDownload().getUrl(), "canceled")));
                }
                arrayList3.addAll(arrayList4);
                return arrayList3;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            setPrepareShields = (Set) anonymousClass1.L$1;
            roadShieldContentManagerImpl = (RoadShieldContentManagerImpl) anonymousClass1.L$0;
            try {
                ResultKt.b(objWaitForShields);
            } catch (CancellationException unused2) {
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (roadShieldContentManagerImpl.resultMap.containsKey((ShieldRequest) obj)) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = new ArrayList();
                while (r6.hasNext()) {
                    if (!arrayList.contains((ShieldRequest) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList3 = new ArrayList();
                it = arrayList.iterator();
                while (it.hasNext()) {
                    Expected<RouteShieldError, RouteShieldResult> expectedRemove2 = roadShieldContentManagerImpl.resultMap.remove((ShieldRequest) it.next());
                    Intrinsics.g(expectedRemove2);
                    Intrinsics.i(expectedRemove2, "resultMap.remove(it)!!");
                    arrayList3.add(expectedRemove2);
                }
                arrayList4 = new ArrayList(kotlin.collections.g.v(arrayList2, 10));
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(ExpectedFactory.createError(new RouteShieldError(((ShieldRequest) it2.next()).getToDownload().getUrl(), "canceled")));
                }
                arrayList3.addAll(arrayList4);
                return arrayList3;
            }
        }
        return (List) objWaitForShields;
    }

    public RoadShieldContentManagerImpl(@NotNull ShieldResultCache shieldResultCache) {
        Intrinsics.j(shieldResultCache, "shieldResultCache");
        this.shieldResultCache = shieldResultCache;
        this.resultMap = new HashMap<>();
        this.mainJob = InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
        this.awaitingCallbacks = new ArrayList();
    }

    public /* synthetic */ RoadShieldContentManagerImpl(ShieldResultCache shieldResultCache, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new ShieldResultCache(null, null, 3, null) : shieldResultCache);
    }
}
