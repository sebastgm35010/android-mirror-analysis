package com.carbit.map.sdk.db.controller;

import com.carbit.group.bean.Group;
import com.carbit.group.bean.JoinType;
import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.GroupHistoryDao;
import com.carbit.map.sdk.db.entity.GroupHistoryEntity;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\u0004J\u0016\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011¨\u0006\u0016"}, d2 = {"Lcom/carbit/map/sdk/db/controller/GroupHistoryController;", "", "()V", EasyDriveProp.APP_ADD, "", "group", "Lcom/carbit/group/bean/Group;", "getAll", "", "getHistoryCount", "", "remove", "removeAll", "updateName", "id", "", "name", "", "updatePassword", "joinType", "Lcom/carbit/group/bean/JoinType;", "password", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupHistoryController {

    @NotNull
    public static final GroupHistoryController INSTANCE = new GroupHistoryController();

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.GroupHistoryController$add$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.GroupHistoryController$add$1", f = "GroupHistoryController.kt", i = {}, l = {17}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Group $group;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Group group, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$group = group;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$group, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            String joinPasswd;
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                GroupHistoryDao groupHistoryDao = DatabaseManager.INSTANCE.getDb().getGroupHistoryDao();
                GroupHistoryEntity[] groupHistoryEntityArr = new GroupHistoryEntity[1];
                long roomId = this.$group.getRoomId();
                String name = this.$group.getName();
                JoinType joinType = this.$group.getJoinType();
                String joinPasswd2 = this.$group.getJoinPasswd();
                if (joinPasswd2 == null || joinPasswd2.length() == 0) {
                    joinPasswd = "";
                } else {
                    joinPasswd = this.$group.getJoinPasswd();
                    Intrinsics.g(joinPasswd);
                }
                groupHistoryEntityArr[0] = new GroupHistoryEntity(roomId, name, joinType, joinPasswd, new Date().getTime());
                this.label = 1;
                if (groupHistoryDao.insert(groupHistoryEntityArr, this) == objC) {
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

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.GroupHistoryController$getAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/group/bean/Group;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.GroupHistoryController$getAll$1", f = "GroupHistoryController.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class C04631 extends SuspendLambda implements Function2<n0, Continuation<? super List<Group>>, Object> {
        int label;

        C04631(Continuation<? super C04631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04631(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                GroupHistoryDao groupHistoryDao = DatabaseManager.INSTANCE.getDb().getGroupHistoryDao();
                this.label = 1;
                obj = groupHistoryDao.selectAll(this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            Iterable<GroupHistoryEntity> iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(g.v(iterable, 10));
            for (GroupHistoryEntity groupHistoryEntity : iterable) {
                arrayList.add(new Group(groupHistoryEntity.getId(), groupHistoryEntity.getName(), groupHistoryEntity.getJoinType(), groupHistoryEntity.getPassword(), null, 16, null));
            }
            return CollectionsKt___CollectionsKt.U0(arrayList);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<Group>> continuation) {
            return ((C04631) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.GroupHistoryController$getHistoryCount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)I"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.GroupHistoryController$getHistoryCount$1", f = "GroupHistoryController.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class C04641 extends SuspendLambda implements Function2<n0, Continuation<? super Integer>, Object> {
        int label;

        C04641(Continuation<? super C04641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04641(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                GroupHistoryDao groupHistoryDao = DatabaseManager.INSTANCE.getDb().getGroupHistoryDao();
                this.label = 1;
                obj = groupHistoryDao.countAll(this);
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
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Integer> continuation) {
            return ((C04641) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.GroupHistoryController$remove$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.GroupHistoryController$remove$1", f = "GroupHistoryController.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    static final class C04651 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Group $group;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04651(Group group, Continuation<? super C04651> continuation) {
            super(2, continuation);
            this.$group = group;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04651(this.$group, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            String joinPasswd;
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                GroupHistoryDao groupHistoryDao = DatabaseManager.INSTANCE.getDb().getGroupHistoryDao();
                GroupHistoryEntity[] groupHistoryEntityArr = new GroupHistoryEntity[1];
                long roomId = this.$group.getRoomId();
                String name = this.$group.getName();
                JoinType joinType = this.$group.getJoinType();
                String joinPasswd2 = this.$group.getJoinPasswd();
                if (joinPasswd2 == null || joinPasswd2.length() == 0) {
                    joinPasswd = "";
                } else {
                    joinPasswd = this.$group.getJoinPasswd();
                    Intrinsics.g(joinPasswd);
                }
                groupHistoryEntityArr[0] = new GroupHistoryEntity(roomId, name, joinType, joinPasswd, new Date().getTime());
                this.label = 1;
                if (groupHistoryDao.delete(groupHistoryEntityArr, this) == objC) {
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
            return ((C04651) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.GroupHistoryController$removeAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.GroupHistoryController$removeAll$1", f = "GroupHistoryController.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    static final class C04661 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        C04661(Continuation<? super C04661> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04661(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                GroupHistoryDao groupHistoryDao = DatabaseManager.INSTANCE.getDb().getGroupHistoryDao();
                this.label = 1;
                if (groupHistoryDao.deleteAll(this) == objC) {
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
            return ((C04661) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.GroupHistoryController$updateName$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.GroupHistoryController$updateName$1", f = "GroupHistoryController.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    static final class C04671 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $id;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04671(long j7, String str, Continuation<? super C04671> continuation) {
            super(2, continuation);
            this.$id = j7;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04671(this.$id, this.$name, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                GroupHistoryDao groupHistoryDao = DatabaseManager.INSTANCE.getDb().getGroupHistoryDao();
                long j7 = this.$id;
                String str = this.$name;
                this.label = 1;
                if (groupHistoryDao.updateName(j7, str, this) == objC) {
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
            return ((C04671) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.GroupHistoryController$updatePassword$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.GroupHistoryController$updatePassword$1", f = "GroupHistoryController.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    static final class C04681 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $id;
        final /* synthetic */ JoinType $joinType;
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04681(long j7, JoinType joinType, String str, Continuation<? super C04681> continuation) {
            super(2, continuation);
            this.$id = j7;
            this.$joinType = joinType;
            this.$password = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04681(this.$id, this.$joinType, this.$password, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                GroupHistoryDao groupHistoryDao = DatabaseManager.INSTANCE.getDb().getGroupHistoryDao();
                long j7 = this.$id;
                JoinType joinType = this.$joinType;
                String str = this.$password;
                String str2 = (str == null || str.length() == 0) ? "" : this.$password;
                this.label = 1;
                if (groupHistoryDao.updatePassword(j7, joinType, str2, this) == objC) {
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
            return ((C04681) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private GroupHistoryController() {
    }

    public final void add(@NotNull Group group) {
        Intrinsics.j(group, "group");
        k.b(null, new AnonymousClass1(group, null), 1, null);
    }

    @NotNull
    public final List<Group> getAll() {
        return (List) k.b(null, new C04631(null), 1, null);
    }

    public final int getHistoryCount() {
        return ((Number) k.b(null, new C04641(null), 1, null)).intValue();
    }

    public final void remove(@NotNull Group group) {
        Intrinsics.j(group, "group");
        k.b(null, new C04651(group, null), 1, null);
    }

    public final void removeAll() {
        k.b(null, new C04661(null), 1, null);
    }

    public final void updateName(long id, @NotNull String name) {
        Intrinsics.j(name, "name");
        k.b(null, new C04671(id, name, null), 1, null);
    }

    public final void updatePassword(long id, @NotNull JoinType joinType, @Nullable String password) {
        Intrinsics.j(joinType, "joinType");
        k.b(null, new C04681(id, joinType, password, null), 1, null);
    }
}
