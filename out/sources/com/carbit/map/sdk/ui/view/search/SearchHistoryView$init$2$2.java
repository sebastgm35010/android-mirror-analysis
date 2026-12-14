package com.carbit.map.sdk.ui.view.search;

import com.blankj.utilcode.util.GsonUtils;
import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.SearchHistoryDao;
import com.carbit.map.sdk.db.entity.SearchHistoryEntity;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.ui.view.search.SearchHistoryView$init$2$2", f = "SearchHistoryView.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
final class SearchHistoryView$init$2$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SearchResultItem $searchResultItem;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchHistoryView$init$2$2(SearchResultItem searchResultItem, Continuation<? super SearchHistoryView$init$2$2> continuation) {
        super(2, continuation);
        this.$searchResultItem = searchResultItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SearchHistoryView$init$2$2(this.$searchResultItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            SearchHistoryDao searchHistoryDao = DatabaseManager.INSTANCE.getDb().getSearchHistoryDao();
            String id = this.$searchResultItem.getId();
            Intrinsics.g(id);
            long time = new Date().getTime();
            String json = GsonUtils.toJson(this.$searchResultItem);
            Intrinsics.i(json, "toJson(searchResultItem)");
            SearchHistoryEntity[] searchHistoryEntityArr = {new SearchHistoryEntity(id, time, json)};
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
        EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_HISTORY_CHANGE));
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((SearchHistoryView$init$2$2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
