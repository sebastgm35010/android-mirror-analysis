package com.mapbox.navigation.utils.internal;

import kotlin.Metadata;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/utils/internal/InternalJobControlFactory;", "", "()V", "createDefaultScopeJobControl", "Lcom/mapbox/navigation/utils/internal/JobControl;", "createIOScopeJobControl", "createImmediateMainScopeJobControl", "createMainScopeJobControl", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InternalJobControlFactory {

    @NotNull
    public static final InternalJobControlFactory INSTANCE = new InternalJobControlFactory();

    private InternalJobControlFactory() {
    }

    @NotNull
    public final JobControl createDefaultScopeJobControl() {
        b0 b0VarB = x2.b(null, 1, null);
        return new JobControl(b0VarB, o0.a(b0VarB.plus(d1.a())));
    }

    @NotNull
    public final JobControl createIOScopeJobControl() {
        b0 b0VarB = x2.b(null, 1, null);
        return new JobControl(b0VarB, o0.a(b0VarB.plus(ThreadController.INSTANCE.getIODispatcher())));
    }

    @NotNull
    public final JobControl createImmediateMainScopeJobControl() {
        b0 b0VarB = x2.b(null, 1, null);
        return new JobControl(b0VarB, o0.a(b0VarB.plus(d1.c().p())));
    }

    @NotNull
    public final JobControl createMainScopeJobControl() {
        b0 b0VarB = x2.b(null, 1, null);
        return new JobControl(b0VarB, o0.a(b0VarB.plus(d1.c())));
    }
}
