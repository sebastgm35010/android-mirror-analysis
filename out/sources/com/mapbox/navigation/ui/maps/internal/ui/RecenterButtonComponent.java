package com.mapbox.navigation.ui.maps.internal.ui;

import android.view.View;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.base.view.MapboxExtendableButton;
import com.mapbox.navigation.ui.utils.internal.Provider;
import com.mapbox.navigation.utils.internal.android.ViewExKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RecenterButtonComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "recenterButton", "Lcom/mapbox/navigation/ui/base/view/MapboxExtendableButton;", "contractProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RecenterButtonComponentContract;", "(Lcom/mapbox/navigation/ui/base/view/MapboxExtendableButton;Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RecenterButtonComponent extends UIComponent {

    @NotNull
    private final Provider<RecenterButtonComponentContract> contractProvider;

    @NotNull
    private final MapboxExtendableButton recenterButton;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.RecenterButtonComponent$onAttached$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RecenterButtonComponent$onAttached$2", f = "RecenterButtonComponent.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecenterButtonComponentContract $contract;
        int label;
        final /* synthetic */ RecenterButtonComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RecenterButtonComponentContract recenterButtonComponentContract, RecenterButtonComponent recenterButtonComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$contract = recenterButtonComponentContract;
            this.this$0 = recenterButtonComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$contract, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                i0 isVisible = this.$contract.getIsVisible();
                final RecenterButtonComponent recenterButtonComponent = this.this$0;
                kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: com.mapbox.navigation.ui.maps.internal.ui.RecenterButtonComponent$onAttached$2$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(Boolean bool, @NotNull Continuation<? super Unit> continuation) {
                        ViewExKt.setVisible(recenterButtonComponent.recenterButton, bool.booleanValue());
                        return Unit.f48771a;
                    }
                };
                this.label = 1;
                if (isVisible.collect(fVar, this) == objC) {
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
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public RecenterButtonComponent(@NotNull MapboxExtendableButton recenterButton, @NotNull Provider<RecenterButtonComponentContract> contractProvider) {
        Intrinsics.j(recenterButton, "recenterButton");
        Intrinsics.j(contractProvider, "contractProvider");
        this.recenterButton = recenterButton;
        this.contractProvider = contractProvider;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        final RecenterButtonComponentContract recenterButtonComponentContract = this.contractProvider.get();
        this.recenterButton.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.navigation.ui.maps.internal.ui.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                recenterButtonComponentContract.onClick(view);
            }
        });
        kotlinx.coroutines.l.d(getCoroutineScope(), null, null, new AnonymousClass2(recenterButtonComponentContract, this, null), 3, null);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        this.recenterButton.setOnClickListener(null);
    }
}
