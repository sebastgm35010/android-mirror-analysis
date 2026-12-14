package com.mapbox.search.ui.adapter.autofill;

import com.mapbox.search.autofill.AddressAutofillOptions;
import com.mapbox.search.autofill.Query;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.search.ui.adapter.autofill.AddressAutofillUiAdapter$1$onErrorItemClick$1", f = "AddressAutofillUiAdapter.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
final class AddressAutofillUiAdapter$1$onErrorItemClick$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AddressAutofillUiAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddressAutofillUiAdapter$1$onErrorItemClick$1(AddressAutofillUiAdapter addressAutofillUiAdapter, Continuation<? super AddressAutofillUiAdapter$1$onErrorItemClick$1> continuation) {
        super(2, continuation);
        this.this$0 = addressAutofillUiAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AddressAutofillUiAdapter$1$onErrorItemClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            Pair pair = this.this$0.latestQueryOptions;
            if (pair != null) {
                AddressAutofillUiAdapter addressAutofillUiAdapter = this.this$0;
                Query query = (Query) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                AddressAutofillOptions addressAutofillOptions = (AddressAutofillOptions) pair.getSecond();
                this.label = 1;
                if (addressAutofillUiAdapter.search(query, addressAutofillOptions, this) == objC) {
                    return objC;
                }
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
        return ((AddressAutofillUiAdapter$1$onErrorItemClick$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
