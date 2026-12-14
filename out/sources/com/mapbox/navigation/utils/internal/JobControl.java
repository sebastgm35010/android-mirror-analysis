package com.mapbox.navigation.utils.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0003\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0004R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/utils/internal/JobControl;", "", "Lkotlinx/coroutines/z1;", "component1", "()Lkotlinx/coroutines/z1;", "Lkotlinx/coroutines/n0;", "component2", "()Lkotlinx/coroutines/n0;", "job", "scope", "copy", "(Lkotlinx/coroutines/z1;Lkotlinx/coroutines/n0;)Lcom/mapbox/navigation/utils/internal/JobControl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/z1;", "getJob", "Lkotlinx/coroutines/n0;", "getScope", "<init>", "(Lkotlinx/coroutines/z1;Lkotlinx/coroutines/n0;)V", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1})
public final /* data */ class JobControl {

    @NotNull
    private final z1 job;

    @NotNull
    private final n0 scope;

    public JobControl(@NotNull z1 job, @NotNull n0 scope) {
        Intrinsics.j(job, "job");
        Intrinsics.j(scope, "scope");
        this.job = job;
        this.scope = scope;
    }

    public static /* synthetic */ JobControl copy$default(JobControl jobControl, z1 z1Var, n0 n0Var, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z1Var = jobControl.job;
        }
        if ((i7 & 2) != 0) {
            n0Var = jobControl.scope;
        }
        return jobControl.copy(z1Var, n0Var);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final z1 getJob() {
        return this.job;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final n0 getScope() {
        return this.scope;
    }

    @NotNull
    public final JobControl copy(@NotNull z1 job, @NotNull n0 scope) {
        Intrinsics.j(job, "job");
        Intrinsics.j(scope, "scope");
        return new JobControl(job, scope);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JobControl)) {
            return false;
        }
        JobControl jobControl = (JobControl) other;
        return Intrinsics.e(this.job, jobControl.job) && Intrinsics.e(this.scope, jobControl.scope);
    }

    @NotNull
    public final z1 getJob() {
        return this.job;
    }

    @NotNull
    public final n0 getScope() {
        return this.scope;
    }

    public int hashCode() {
        return (this.job.hashCode() * 31) + this.scope.hashCode();
    }

    @NotNull
    public String toString() {
        return "JobControl(job=" + this.job + ", scope=" + this.scope + ')';
    }
}
