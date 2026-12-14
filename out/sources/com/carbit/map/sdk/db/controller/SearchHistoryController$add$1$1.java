package com.carbit.map.sdk.db.controller;

import com.blankj.utilcode.util.GsonUtils;
import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.SearchHistoryDao;
import com.carbit.map.sdk.db.entity.SearchHistoryEntity;
import com.carbit.map.sdk.entity.SearchResultItem;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.db.controller.SearchHistoryController$add$1$1", f = "SearchHistoryController.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
final class SearchHistoryController$add$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ SearchResultItem $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchHistoryController$add$1$1(String str, SearchResultItem searchResultItem, Continuation<? super SearchHistoryController$add$1$1> continuation) {
        super(2, continuation);
        this.$id = str;
        this.$item = searchResultItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SearchHistoryController$add$1$1(this.$id, this.$item, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            SearchHistoryDao searchHistoryDao = DatabaseManager.INSTANCE.getDb().getSearchHistoryDao();
            String str = this.$id;
            long time = new Date().getTime();
            String json = GsonUtils.toJson(this.$item);
            Intrinsics.i(json, "toJson(item)");
            SearchHistoryEntity[] searchHistoryEntityArr = {new SearchHistoryEntity(str, time, json)};
            this.label = 1;
            if (searchHistoryDao.insert(searchHistoryEntityArr, this) == objC) {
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
        return ((SearchHistoryController$add$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
