package com.carbit.map.sdk.db.controller;

import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.WayPointDao;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k;
import kotlinx.coroutines.n0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0004J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/db/controller/WayPointController;", "", "()V", "TAG", "", TrackController.TRACK_INDEX, EasyDriveProp.APP_ADD, "", "entity", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "getAll", "", "getAllVisible", "getEntityById", "id", "getEntityByLogAndPlan", "isLog", "", "isPlan", "remove", "update", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WayPointController {

    @NotNull
    public static final WayPointController INSTANCE = new WayPointController();

    @NotNull
    private static final String TAG = "WayPointController";

    @NotNull
    public static final String TRACK_INDEX = "WAY_POINT_INDEX";

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.WayPointController$add$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.WayPointController$add$1", f = "WayPointController.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WayPointEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WayPointEntity wayPointEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entity = wayPointEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                this.$entity.setUpdateTime(new Date().getTime());
                WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                WayPointEntity[] wayPointEntityArr = {this.$entity};
                this.label = 1;
                if (wayPointDao.insert(wayPointEntityArr, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.WayPointController$getAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.WayPointController$getAll$1", f = "WayPointController.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    static final class C04821 extends SuspendLambda implements Function2<n0, Continuation<? super List<WayPointEntity>>, Object> {
        int label;

        C04821(Continuation<? super C04821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04821(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                this.label = 1;
                obj = wayPointDao.selectAll(this);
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
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<WayPointEntity>> continuation) {
            return ((C04821) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.WayPointController$getAllVisible$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.WayPointController$getAllVisible$1", f = "WayPointController.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class C04831 extends SuspendLambda implements Function2<n0, Continuation<? super List<WayPointEntity>>, Object> {
        int label;

        C04831(Continuation<? super C04831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04831(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                this.label = 1;
                obj = wayPointDao.selectByVisible(true, this);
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
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<WayPointEntity>> continuation) {
            return ((C04831) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.WayPointController$getEntityById$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/carbit/map/sdk/db/entity/WayPointEntity;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.WayPointController$getEntityById$1", f = "WayPointController.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    static final class C04841 extends SuspendLambda implements Function2<n0, Continuation<? super WayPointEntity>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04841(String str, Continuation<? super C04841> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04841(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                String str = this.$id;
                this.label = 1;
                obj = wayPointDao.selectById(str, this);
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
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super WayPointEntity> continuation) {
            return ((C04841) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.WayPointController$getEntityByLogAndPlan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.WayPointController$getEntityByLogAndPlan$1", f = "WayPointController.kt", i = {}, l = {59, 61, 63}, m = "invokeSuspend", n = {}, s = {})
    static final class C04851 extends SuspendLambda implements Function2<n0, Continuation<? super List<WayPointEntity>>, Object> {
        final /* synthetic */ boolean $isLog;
        final /* synthetic */ boolean $isPlan;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04851(boolean z6, boolean z7, Continuation<? super C04851> continuation) {
            super(2, continuation);
            this.$isLog = z6;
            this.$isPlan = z7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04851(this.$isLog, this.$isPlan, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 != 0) {
                if (i7 == 1) {
                    ResultKt.b(obj);
                    return (List) obj;
                }
                if (i7 == 2) {
                    ResultKt.b(obj);
                    return (List) obj;
                }
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return (List) obj;
            }
            ResultKt.b(obj);
            boolean z6 = this.$isLog;
            if (z6 && this.$isPlan) {
                WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                boolean z7 = this.$isLog;
                boolean z8 = this.$isPlan;
                this.label = 1;
                obj = wayPointDao.selectByLogAndPlan(z7, z8, this);
                if (obj == objC) {
                    return objC;
                }
                return (List) obj;
            }
            if (z6) {
                WayPointDao wayPointDao2 = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                boolean z9 = this.$isLog;
                this.label = 2;
                obj = wayPointDao2.selectByLog(z9, this);
                if (obj == objC) {
                    return objC;
                }
                return (List) obj;
            }
            if (!this.$isPlan) {
                return new ArrayList();
            }
            WayPointDao wayPointDao3 = DatabaseManager.INSTANCE.getDb().getWayPointDao();
            boolean z10 = this.$isPlan;
            this.label = 3;
            obj = wayPointDao3.selectByPlan(z10, this);
            if (obj == objC) {
                return objC;
            }
            return (List) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<WayPointEntity>> continuation) {
            return ((C04851) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.WayPointController$remove$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.WayPointController$remove$1", f = "WayPointController.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    static final class C04861 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WayPointEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04861(WayPointEntity wayPointEntity, Continuation<? super C04861> continuation) {
            super(2, continuation);
            this.$entity = wayPointEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04861(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                WayPointEntity[] wayPointEntityArr = {this.$entity};
                this.label = 1;
                if (wayPointDao.delete(wayPointEntityArr, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C04861) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.WayPointController$update$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.WayPointController$update$1", f = "WayPointController.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
    static final class C04871 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WayPointEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04871(WayPointEntity wayPointEntity, Continuation<? super C04871> continuation) {
            super(2, continuation);
            this.$entity = wayPointEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04871(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                this.$entity.setUpdateTime(new Date().getTime());
                WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                WayPointEntity[] wayPointEntityArr = {this.$entity};
                this.label = 1;
                if (wayPointDao.update(wayPointEntityArr, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C04871) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private WayPointController() {
    }

    public final void add(@NotNull WayPointEntity entity) {
        Intrinsics.j(entity, "entity");
        k.b(null, new AnonymousClass1(entity, null), 1, null);
    }

    @NotNull
    public final List<WayPointEntity> getAll() {
        return (List) k.b(null, new C04821(null), 1, null);
    }

    @NotNull
    public final List<WayPointEntity> getAllVisible() {
        return (List) k.b(null, new C04831(null), 1, null);
    }

    @NotNull
    public final WayPointEntity getEntityById(@NotNull String id) {
        Intrinsics.j(id, "id");
        return (WayPointEntity) k.b(null, new C04841(id, null), 1, null);
    }

    @NotNull
    public final List<WayPointEntity> getEntityByLogAndPlan(boolean isLog, boolean isPlan) {
        return (List) k.b(null, new C04851(isLog, isPlan, null), 1, null);
    }

    public final void remove(@NotNull WayPointEntity entity) {
        Intrinsics.j(entity, "entity");
        k.b(null, new C04861(entity, null), 1, null);
    }

    public final void update(@NotNull WayPointEntity entity) {
        Intrinsics.j(entity, "entity");
        k.b(null, new C04871(entity, null), 1, null);
    }
}
