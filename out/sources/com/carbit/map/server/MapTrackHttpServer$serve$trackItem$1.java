package com.carbit.map.server;

import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.TrackDao;
import com.carbit.map.sdk.db.entity.TrackEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/carbit/map/sdk/db/entity/TrackEntity;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$trackItem$1", f = "MapTrackHttpServer.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
final class MapTrackHttpServer$serve$trackItem$1 extends SuspendLambda implements Function2<n0, Continuation<? super TrackEntity>, Object> {
    final /* synthetic */ String $id;
    int label;

    /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$trackItem$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/carbit/map/sdk/db/entity/TrackEntity;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$trackItem$1$1", f = "MapTrackHttpServer.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super TrackEntity>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                String str = this.$id;
                this.label = 1;
                obj = trackDao.selectById(str, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super TrackEntity> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapTrackHttpServer$serve$trackItem$1(String str, Continuation<? super MapTrackHttpServer$serve$trackItem$1> continuation) {
        super(2, continuation);
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapTrackHttpServer$serve$trackItem$1(this.$id, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            u0 u0VarB = l.b(o0.a(d1.b()), null, null, new AnonymousClass1(this.$id, null), 3, null);
            this.label = 1;
            obj = u0VarB.c(this);
            if (obj == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super TrackEntity> continuation) {
        return ((MapTrackHttpServer$serve$trackItem$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
