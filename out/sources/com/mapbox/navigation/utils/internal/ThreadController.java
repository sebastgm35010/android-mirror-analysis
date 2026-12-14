package com.mapbox.navigation.utils.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0014\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/utils/internal/ThreadController;", "", "", "cancelAllNonUICoroutines", "()V", "cancelAllUICoroutines", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getIOScopeAndRootJob", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainScopeAndRootJob", "Lkotlinx/coroutines/b0;", "ioRootJob", "Lkotlinx/coroutines/b0;", "getIoRootJob$libnavigation_util_release", "()Lkotlinx/coroutines/b0;", "setIoRootJob$libnavigation_util_release", "(Lkotlinx/coroutines/b0;)V", "mainRootJob", "getMainRootJob$libnavigation_util_release", "setMainRootJob$libnavigation_util_release", "<init>", "Companion", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1})
public final class ThreadController {

    @NotNull
    private b0 ioRootJob = x2.b(null, 1, null);

    @NotNull
    private b0 mainRootJob = x2.b(null, 1, null);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final j0 IODispatcher = d1.b();

    @NotNull
    private static final j0 DefaultDispatcher = d1.a();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/utils/internal/ThreadController$Companion;", "", "Lkotlinx/coroutines/j0;", "IODispatcher", "Lkotlinx/coroutines/j0;", "getIODispatcher", "()Lkotlinx/coroutines/j0;", "DefaultDispatcher", "getDefaultDispatcher", "<init>", "()V", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final j0 getDefaultDispatcher() {
            return ThreadController.DefaultDispatcher;
        }

        @NotNull
        public final j0 getIODispatcher() {
            return ThreadController.IODispatcher;
        }

        private Companion() {
        }
    }

    public final void cancelAllNonUICoroutines() {
        f2.f(this.ioRootJob, null, 1, null);
    }

    public final void cancelAllUICoroutines() {
        f2.f(this.mainRootJob, null, 1, null);
    }

    @NotNull
    public final JobControl getIOScopeAndRootJob() {
        b0 b0VarA = x2.a(this.ioRootJob);
        return new JobControl(b0VarA, o0.a(b0VarA.plus(IODispatcher)));
    }

    @NotNull
    /* JADX INFO: renamed from: getIoRootJob$libnavigation_util_release, reason: from getter */
    public final b0 getIoRootJob() {
        return this.ioRootJob;
    }

    @NotNull
    /* JADX INFO: renamed from: getMainRootJob$libnavigation_util_release, reason: from getter */
    public final b0 getMainRootJob() {
        return this.mainRootJob;
    }

    @NotNull
    public final JobControl getMainScopeAndRootJob() {
        b0 b0VarA = x2.a(this.mainRootJob);
        return new JobControl(b0VarA, o0.a(b0VarA.plus(d1.c())));
    }

    public final void setIoRootJob$libnavigation_util_release(@NotNull b0 b0Var) {
        Intrinsics.j(b0Var, "<set-?>");
        this.ioRootJob = b0Var;
    }

    public final void setMainRootJob$libnavigation_util_release(@NotNull b0 b0Var) {
        Intrinsics.j(b0Var, "<set-?>");
        this.mainRootJob = b0Var;
    }
}
