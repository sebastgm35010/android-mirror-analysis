package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@CanIgnoreReturnValue
public final class FakeTimeLimiter implements TimeLimiter {
    @Override // com.google.common.util.concurrent.TimeLimiter
    @ParametricNullness
    public <T> T callUninterruptiblyWithTimeout(Callable<T> callable, long j7, TimeUnit timeUnit) throws ExecutionException {
        return (T) callWithTimeout(callable, j7, timeUnit);
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    @ParametricNullness
    public <T> T callWithTimeout(Callable<T> callable, long j7, TimeUnit timeUnit) throws ExecutionException {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        try {
            return callable.call();
        } catch (Error e7) {
            throw new ExecutionError(e7);
        } catch (RuntimeException e8) {
            throw new UncheckedExecutionException(e8);
        } catch (Exception e9) {
            throw new ExecutionException(e9);
        } catch (Throwable th) {
            throw new ExecutionException(th);
        }
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public <T> T newProxy(T t6, Class<T> cls, long j7, TimeUnit timeUnit) {
        Preconditions.checkNotNull(t6);
        Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(timeUnit);
        return t6;
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public void runUninterruptiblyWithTimeout(Runnable runnable, long j7, TimeUnit timeUnit) {
        runWithTimeout(runnable, j7, timeUnit);
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public void runWithTimeout(Runnable runnable, long j7, TimeUnit timeUnit) {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeUnit);
        try {
            runnable.run();
        } catch (Error e7) {
            throw new ExecutionError(e7);
        } catch (RuntimeException e8) {
            throw new UncheckedExecutionException(e8);
        } catch (Throwable th) {
            throw new UncheckedExecutionException(th);
        }
    }
}
