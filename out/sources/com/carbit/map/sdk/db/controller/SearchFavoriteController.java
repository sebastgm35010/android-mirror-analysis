package com.carbit.map.sdk.db.controller;

import android.content.Context;
import com.blankj.utilcode.util.GsonUtils;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.SearchFavoriteDao;
import com.carbit.map.sdk.db.entity.SearchFavoriteEntity;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.Boxing;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/carbit/map/sdk/db/controller/SearchFavoriteController;", "", "()V", "FAVORITE_COMPANY_ID", "", "FAVORITE_HOME_ID", EasyDriveProp.APP_ADD, "", "item", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "addCompany", "addDefaultCompany", "context", "Landroid/content/Context;", "addDefaultHome", "addHome", "getAll", "", "isCollected", "", "id", "remove", "update", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchFavoriteController {

    @NotNull
    public static final String FAVORITE_COMPANY_ID = "2";

    @NotNull
    public static final String FAVORITE_HOME_ID = "1";

    @NotNull
    public static final SearchFavoriteController INSTANCE = new SearchFavoriteController();

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.SearchFavoriteController$add$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchFavoriteController$add$1", f = "SearchFavoriteController.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SearchResultItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SearchResultItem searchResultItem, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = searchResultItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                SearchFavoriteDao searchFavoriteDao = DatabaseManager.INSTANCE.getDb().getSearchFavoriteDao();
                String id = this.$item.getId();
                Intrinsics.g(id);
                long time = new Date().getTime();
                String json = GsonUtils.toJson(this.$item);
                Intrinsics.i(json, "toJson(item)");
                SearchFavoriteEntity[] searchFavoriteEntityArr = {new SearchFavoriteEntity(id, time, json)};
                this.label = 1;
                if (searchFavoriteDao.insert(searchFavoriteEntityArr, this) == objC) {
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

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.SearchFavoriteController$addCompany$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchFavoriteController$addCompany$1", f = "SearchFavoriteController.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    static final class C04691 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SearchResultItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04691(SearchResultItem searchResultItem, Continuation<? super C04691> continuation) {
            super(2, continuation);
            this.$item = searchResultItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04691(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                SearchFavoriteDao searchFavoriteDao = DatabaseManager.INSTANCE.getDb().getSearchFavoriteDao();
                String id = this.$item.getId();
                Intrinsics.g(id);
                String json = GsonUtils.toJson(this.$item);
                Intrinsics.i(json, "toJson(item)");
                SearchFavoriteEntity[] searchFavoriteEntityArr = {new SearchFavoriteEntity(id, TimestampAdjuster.MODE_SHARED, json)};
                this.label = 1;
                if (searchFavoriteDao.insert(searchFavoriteEntityArr, this) == objC) {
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
            return ((C04691) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.SearchFavoriteController$addHome$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchFavoriteController$addHome$1", f = "SearchFavoriteController.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    static final class C04701 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SearchResultItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04701(SearchResultItem searchResultItem, Continuation<? super C04701> continuation) {
            super(2, continuation);
            this.$item = searchResultItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04701(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                SearchFavoriteDao searchFavoriteDao = DatabaseManager.INSTANCE.getDb().getSearchFavoriteDao();
                String id = this.$item.getId();
                Intrinsics.g(id);
                String json = GsonUtils.toJson(this.$item);
                Intrinsics.i(json, "toJson(item)");
                SearchFavoriteEntity[] searchFavoriteEntityArr = {new SearchFavoriteEntity(id, Long.MAX_VALUE, json)};
                this.label = 1;
                if (searchFavoriteDao.insert(searchFavoriteEntityArr, this) == objC) {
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
            return ((C04701) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.SearchFavoriteController$getAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchFavoriteController$getAll$1", f = "SearchFavoriteController.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    static final class C04711 extends SuspendLambda implements Function2<n0, Continuation<? super List<SearchResultItem>>, Object> {
        int label;

        C04711(Continuation<? super C04711> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04711(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                SearchFavoriteDao searchFavoriteDao = DatabaseManager.INSTANCE.getDb().getSearchFavoriteDao();
                this.label = 1;
                obj = searchFavoriteDao.selectAll(this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(g.v(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add((SearchResultItem) GsonUtils.fromJson(((SearchFavoriteEntity) it.next()).getData(), SearchResultItem.class));
            }
            return CollectionsKt___CollectionsKt.U0(arrayList);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<SearchResultItem>> continuation) {
            return ((C04711) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.SearchFavoriteController$isCollected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchFavoriteController$isCollected$1", f = "SearchFavoriteController.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    static final class C04721 extends SuspendLambda implements Function2<n0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04721(String str, Continuation<? super C04721> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04721(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                SearchFavoriteDao searchFavoriteDao = DatabaseManager.INSTANCE.getDb().getSearchFavoriteDao();
                String str = this.$id;
                this.label = 1;
                obj = searchFavoriteDao.selectFromId(str, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Boxing.a(!((Collection) obj).isEmpty());
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Boolean> continuation) {
            return ((C04721) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.SearchFavoriteController$remove$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchFavoriteController$remove$1", f = "SearchFavoriteController.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class C04731 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SearchResultItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04731(SearchResultItem searchResultItem, Continuation<? super C04731> continuation) {
            super(2, continuation);
            this.$item = searchResultItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04731(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                SearchFavoriteDao searchFavoriteDao = DatabaseManager.INSTANCE.getDb().getSearchFavoriteDao();
                String id = this.$item.getId();
                Intrinsics.g(id);
                long time = new Date().getTime();
                String json = GsonUtils.toJson(this.$item);
                Intrinsics.i(json, "toJson(item)");
                SearchFavoriteEntity[] searchFavoriteEntityArr = {new SearchFavoriteEntity(id, time, json)};
                this.label = 1;
                if (searchFavoriteDao.delete(searchFavoriteEntityArr, this) == objC) {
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
            return ((C04731) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.SearchFavoriteController$update$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchFavoriteController$update$1", f = "SearchFavoriteController.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    static final class C04741 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SearchResultItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04741(SearchResultItem searchResultItem, Continuation<? super C04741> continuation) {
            super(2, continuation);
            this.$item = searchResultItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04741(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                SearchFavoriteDao searchFavoriteDao = DatabaseManager.INSTANCE.getDb().getSearchFavoriteDao();
                SearchFavoriteEntity[] searchFavoriteEntityArr = new SearchFavoriteEntity[1];
                String id = this.$item.getId();
                Intrinsics.g(id);
                String id2 = this.$item.getId();
                Intrinsics.g(id2);
                long j7 = Intrinsics.e(id2, "1") ? Long.MAX_VALUE : TimestampAdjuster.MODE_SHARED;
                String json = GsonUtils.toJson(this.$item);
                Intrinsics.i(json, "toJson(item)");
                searchFavoriteEntityArr[0] = new SearchFavoriteEntity(id, j7, json);
                this.label = 1;
                if (searchFavoriteDao.update(searchFavoriteEntityArr, this) == objC) {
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
            return ((C04741) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private SearchFavoriteController() {
    }

    private final void addCompany(SearchResultItem item) {
        k.b(null, new C04691(item, null), 1, null);
    }

    private final void addHome(SearchResultItem item) {
        k.b(null, new C04701(item, null), 1, null);
    }

    public final void add(@NotNull SearchResultItem item) {
        Intrinsics.j(item, "item");
        k.b(null, new AnonymousClass1(item, null), 1, null);
    }

    public final void addDefaultCompany(@NotNull Context context) {
        Intrinsics.j(context, "context");
        addCompany(new SearchResultItem("2", null, context.getString(R.string.sdk_collection_company), null, null, null, false));
    }

    public final void addDefaultHome(@NotNull Context context) {
        Intrinsics.j(context, "context");
        addHome(new SearchResultItem("1", null, context.getString(R.string.sdk_collection_home), null, null, null, false));
    }

    @NotNull
    public final List<SearchResultItem> getAll() {
        return (List) k.b(null, new C04711(null), 1, null);
    }

    public final boolean isCollected(@NotNull String id) {
        Intrinsics.j(id, "id");
        return ((Boolean) k.b(null, new C04721(id, null), 1, null)).booleanValue();
    }

    public final void remove(@NotNull SearchResultItem item) {
        Intrinsics.j(item, "item");
        k.b(null, new C04731(item, null), 1, null);
    }

    public final void update(@NotNull SearchResultItem item) {
        Intrinsics.j(item, "item");
        k.b(null, new C04741(item, null), 1, null);
    }
}
