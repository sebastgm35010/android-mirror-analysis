package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ObjectArrays;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class SimpleTimeLimiter implements TimeLimiter {
    private final ExecutorService executor;

    private SimpleTimeLimiter(ExecutorService executorService) {
        this.executor = (ExecutorService) Preconditions.checkNotNull(executorService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T callWithTimeout(Callable<T> callable, long j7, TimeUnit timeUnit, boolean z6) throws Exception {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j7);
        Future<T> futureSubmit = this.executor.submit(callable);
        try {
            if (!z6) {
                return (T) Uninterruptibles.getUninterruptibly(futureSubmit, j7, timeUnit);
            }
            try {
                return futureSubmit.get(j7, timeUnit);
            } catch (InterruptedException e7) {
                futureSubmit.cancel(true);
                throw e7;
            }
        } catch (ExecutionException e8) {
            throw throwCause(e8, true);
        } catch (TimeoutException e9) {
            futureSubmit.cancel(true);
            throw new UncheckedTimeoutException(e9);
        }
    }

    private static void checkPositiveTimeout(long j7) {
        Preconditions.checkArgument(j7 > 0, "timeout must be positive: %s", j7);
    }

    public static SimpleTimeLimiter create(ExecutorService executorService) {
        return new SimpleTimeLimiter(executorService);
    }

    private static boolean declaresInterruptedEx(Method method) {
        for (Class<?> cls : method.getExceptionTypes()) {
            if (cls == InterruptedException.class) {
                return true;
            }
        }
        return false;
    }

    private static Set<Method> findInterruptibleMethods(Class<?> cls) {
        HashSet hashSetNewHashSet = Sets.newHashSet();
        for (Method method : cls.getMethods()) {
            if (declaresInterruptedEx(method)) {
                hashSetNewHashSet.add(method);
            }
        }
        return hashSetNewHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Exception throwCause(Exception exc, boolean z6) throws Exception {
        Throwable cause = exc.getCause();
        if (cause == null) {
            throw exc;
        }
        if (z6) {
            cause.setStackTrace((StackTraceElement[]) ObjectArrays.concat(cause.getStackTrace(), exc.getStackTrace(), StackTraceElement.class));
        }
        if (cause instanceof Exception) {
            throw ((Exception) cause);
        }
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        throw exc;
    }

    private void wrapAndThrowExecutionExceptionOrError(Throwable th) throws ExecutionException {
        if (th instanceof Error) {
            throw new ExecutionError((Error) th);
        }
        if (!(th instanceof RuntimeException)) {
            throw new ExecutionException(th);
        }
        throw new UncheckedExecutionException(th);
    }

    private void wrapAndThrowRuntimeExecutionExceptionOrError(Throwable th) {
        if (!(th instanceof Error)) {
            throw new UncheckedExecutionException(th);
        }
        throw new ExecutionError((Error) th);
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    @CanIgnoreReturnValue
    public <T> T callUninterruptiblyWithTimeout(Callable<T> callable, long j7, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j7);
        Future<T> futureSubmit = this.executor.submit(callable);
        try {
            return (T) Uninterruptibles.getUninterruptibly(futureSubmit, j7, timeUnit);
        } catch (ExecutionException e7) {
            wrapAndThrowExecutionExceptionOrError(e7.getCause());
            throw new AssertionError();
        } catch (TimeoutException e8) {
            futureSubmit.cancel(true);
            throw e8;
        }
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public <T> T newProxy(final T t6, Class<T> cls, final long j7, final TimeUnit timeUnit) {
        Preconditions.checkNotNull(t6);
        Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j7);
        Preconditions.checkArgument(cls.isInterface(), "interfaceType must be an interface type");
        final Set<Method> setFindInterruptibleMethods = findInterruptibleMethods(cls);
        return (T) newProxy(cls, new InvocationHandler() { // from class: com.google.common.util.concurrent.SimpleTimeLimiter.1
            @Override // java.lang.reflect.InvocationHandler
            @CheckForNull
            public Object invoke(Object obj, final Method method, @CheckForNull final Object[] objArr) throws Throwable {
                return SimpleTimeLimiter.this.callWithTimeout(new Callable<Object>() { // from class: com.google.common.util.concurrent.SimpleTimeLimiter.1.1
                    @Override // java.util.concurrent.Callable
                    @CheckForNull
                    public Object call() throws Exception {
                        try {
                            return method.invoke(t6, objArr);
                        } catch (InvocationTargetException e7) {
                            throw SimpleTimeLimiter.throwCause(e7, false);
                        }
                    }
                }, j7, timeUnit, setFindInterruptibleMethods.contains(method));
            }
        });
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public void runUninterruptiblyWithTimeout(Runnable runnable, long j7, TimeUnit timeUnit) throws TimeoutException {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j7);
        Future<?> futureSubmit = this.executor.submit(runnable);
        try {
            Uninterruptibles.getUninterruptibly(futureSubmit, j7, timeUnit);
        } catch (ExecutionException e7) {
            wrapAndThrowRuntimeExecutionExceptionOrError(e7.getCause());
            throw new AssertionError();
        } catch (TimeoutException e8) {
            futureSubmit.cancel(true);
            throw e8;
        }
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public void runWithTimeout(Runnable runnable, long j7, TimeUnit timeUnit) throws Throwable {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j7);
        Future<?> futureSubmit = this.executor.submit(runnable);
        try {
            futureSubmit.get(j7, timeUnit);
        } catch (InterruptedException e7) {
            e = e7;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e8) {
            wrapAndThrowRuntimeExecutionExceptionOrError(e8.getCause());
            throw new AssertionError();
        } catch (TimeoutException e9) {
            e = e9;
            futureSubmit.cancel(true);
            throw e;
        }
    }

    private static <T> T newProxy(Class<T> cls, InvocationHandler invocationHandler) {
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    @CanIgnoreReturnValue
    public <T> T callWithTimeout(Callable<T> callable, long j7, TimeUnit timeUnit) throws Throwable {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j7);
        Future<T> futureSubmit = this.executor.submit(callable);
        try {
            return futureSubmit.get(j7, timeUnit);
        } catch (InterruptedException e7) {
            e = e7;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e8) {
            wrapAndThrowExecutionExceptionOrError(e8.getCause());
            throw new AssertionError();
        } catch (TimeoutException e9) {
            e = e9;
            futureSubmit.cancel(true);
            throw e;
        }
    }
}
