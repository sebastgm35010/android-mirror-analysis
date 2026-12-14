package com.mapbox.navigation.ui.base.lifecycle;

import android.view.ViewGroup;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00032\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/mapbox/navigation/ui/base/lifecycle/UIBinder;", "Lcom/mapbox/navigation/ui/base/lifecycle/Binder;", "Landroid/view/ViewGroup;", "Companion", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface UIBinder extends Binder<ViewGroup> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/base/lifecycle/UIBinder$Companion;", "", "()V", "USE_DEFAULT", "Lcom/mapbox/navigation/ui/base/lifecycle/UIBinder;", "getUSE_DEFAULT", "()Lcom/mapbox/navigation/ui/base/lifecycle/UIBinder;", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final UIBinder USE_DEFAULT = new UIBinder() { // from class: com.mapbox.navigation.ui.base.lifecycle.a
            @Override // com.mapbox.navigation.ui.base.lifecycle.Binder
            public final MapboxNavigationObserver bind(ViewGroup viewGroup) {
                return UIBinder.Companion.m2078USE_DEFAULT$lambda0(viewGroup);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: USE_DEFAULT$lambda-0, reason: not valid java name */
        public static final MapboxNavigationObserver m2078USE_DEFAULT$lambda0(ViewGroup it) {
            Intrinsics.j(it, "it");
            return NoOpMapboxNavigationObserver.INSTANCE;
        }

        @NotNull
        public final UIBinder getUSE_DEFAULT() {
            return USE_DEFAULT;
        }
    }
}
