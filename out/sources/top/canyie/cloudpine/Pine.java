package top.canyie.cloudpine;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import top.canyie.cloudpine.callback.MethodHook;
import top.canyie.cloudpine.callback.MethodHook.Unhook;
import top.canyie.cloudpine.entry.Arm64MarshmallowEntry;

/* JADX INFO: loaded from: classes8.dex */
public final class Pine {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ARCH_ARM = 1;
    private static final int ARCH_ARM64 = 2;
    private static final int ARCH_X86 = 3;
    private static final String TAG = "Pine";
    private static int arch;
    public static long closeElf;
    public static long findElfSymbol;
    public static long getMethodDeclaringClass;
    private static volatile int hookMode;
    private static volatile boolean initialized;
    public static long openElf;
    private static HookListener sHookListener;
    public static long syncMethodEntry;
    public static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];
    private static final Map<String, Method> sBridgeMethods = new HashMap(8, 2.0f);
    private static final Map<Long, HookRecord> sHookRecords = new ConcurrentHashMap();
    private static final Object sHookLock = new Object();
    private static HookHandler sHookHandler = new HookHandler() { // from class: top.canyie.cloudpine.Pine.1
        @Override // top.canyie.cloudpine.Pine.HookHandler
        public MethodHook.Unhook handleHook(HookRecord hookRecord, MethodHook methodHook, int i7, boolean z6, boolean z7) {
            if (z6) {
                Pine.hookNewMethod(hookRecord, i7, z7);
            }
            if (methodHook == null) {
                return null;
            }
            hookRecord.addCallback(methodHook);
            return methodHook.new Unhook(hookRecord);
        }

        @Override // top.canyie.cloudpine.Pine.HookHandler
        public void handleUnhook(HookRecord hookRecord, MethodHook methodHook) {
            hookRecord.removeCallback(methodHook);
        }
    };

    public static class CallFrame {
        public Object[] args;
        private HookRecord hookRecord;
        public final Member method;
        private Object result;
        boolean returnEarly;
        public Object thisObject;
        private Throwable throwable;

        public CallFrame(HookRecord hookRecord, Object obj, Object[] objArr) {
            this.hookRecord = hookRecord;
            this.method = hookRecord.target;
            this.thisObject = obj;
            this.args = objArr;
        }

        public Object getResult() {
            return this.result;
        }

        public Object getResultOrThrowable() throws Throwable {
            Throwable th = this.throwable;
            if (th == null) {
                return this.result;
            }
            throw th;
        }

        public Throwable getThrowable() {
            return this.throwable;
        }

        public boolean hasThrowable() {
            return this.throwable != null;
        }

        public Object invokeOriginalMethod() throws IllegalAccessException, InvocationTargetException {
            return Pine.callBackupMethod(this.hookRecord, this.thisObject, this.args);
        }

        public void resetResult() {
            this.result = null;
            this.throwable = null;
            this.returnEarly = false;
        }

        public void setResult(Object obj) {
            this.result = obj;
            this.throwable = null;
            this.returnEarly = true;
        }

        public void setResultIfNoException(Object obj) {
            if (this.throwable == null) {
                this.result = obj;
                this.returnEarly = true;
            }
        }

        public void setThrowable(Throwable th) {
            this.throwable = th;
            this.result = null;
            this.returnEarly = true;
        }

        public Object invokeOriginalMethod(Object obj, Object... objArr) throws IllegalAccessException, InvocationTargetException {
            return Pine.callBackupMethod(this.hookRecord, obj, objArr);
        }
    }

    public interface HookHandler {
        MethodHook.Unhook handleHook(HookRecord hookRecord, MethodHook methodHook, int i7, boolean z6, boolean z7);

        void handleUnhook(HookRecord hookRecord, MethodHook methodHook);
    }

    public interface HookListener {
        void afterHook(Member member, MethodHook.Unhook unhook);

        void beforeHook(Member member, MethodHook methodHook);
    }

    public interface HookMode {
        public static final int AUTO = 0;

        @Deprecated
        public static final int INLINE = 1;
        public static final int INLINE_WITHOUT_JIT = 3;
        public static final int REPLACEMENT = 2;
    }

    public static final class HookRecord {
        public final long artMethod;
        public Method backup;
        public Method bridge;
        private Set<MethodHook> callbacks = new HashSet();
        public boolean isStatic;
        public int paramNumber;
        public String[] paramStringTypes;
        public Class<?>[] paramTypes;
        public volatile Object paramTypesCache;
        public boolean skipUpdateDeclaringClass;
        public final Member target;
        public long trampoline;

        public HookRecord(Member member, long j7) {
            this.target = member;
            this.artMethod = j7;
        }

        public synchronized void addCallback(MethodHook methodHook) {
            this.callbacks.add(methodHook);
        }

        public Object callBackup(Object obj, Object... objArr) throws IllegalAccessException, InvocationTargetException {
            return Pine.callBackupMethod(this, obj, objArr);
        }

        public synchronized boolean emptyCallbacks() {
            return this.callbacks.isEmpty();
        }

        public synchronized MethodHook[] getCallbacks() {
            Set<MethodHook> set;
            set = this.callbacks;
            return (MethodHook[]) set.toArray(new MethodHook[set.size()]);
        }

        public boolean isPending() {
            return this.backup == null;
        }

        public synchronized void removeCallback(MethodHook methodHook) {
            this.callbacks.remove(methodHook);
        }
    }

    public interface LibLoader {
        void loadLib();
    }

    private Pine() {
        throw new RuntimeException("Use static methods");
    }

    static Object callBackupMethod(HookRecord hookRecord, Object obj, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        Member member = hookRecord.target;
        Method method = hookRecord.backup;
        Class<?> declaringClass = member.getDeclaringClass();
        syncMethodInfo(member, method, hookRecord.skipUpdateDeclaringClass);
        Object objInvoke = method.invoke(obj, objArr);
        declaringClass.getClass();
        return objInvoke;
    }

    public static boolean compile(Member member) {
        int modifiers = member.getModifiers();
        Class<?> declaringClass = member.getDeclaringClass();
        if (!(member instanceof Method) && !(member instanceof Constructor)) {
            throw new IllegalArgumentException("Only methods and constructors can be compiled: " + member);
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new IllegalArgumentException("Cannot compile abstract methods: " + member);
        }
        if (Modifier.isNative(modifiers) || Proxy.isProxyClass(declaringClass)) {
            return false;
        }
        ensureInitialized();
        return compile0(currentArtThread0(), member);
    }

    private static native boolean compile0(long j7, Member member);

    public static native long currentArtThread0();

    public static boolean decompile(Member member, boolean z6) {
        int modifiers = member.getModifiers();
        Class<?> declaringClass = member.getDeclaringClass();
        if (!(member instanceof Method) && !(member instanceof Constructor)) {
            throw new IllegalArgumentException("Only methods and constructors can be decompiled: " + member);
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new IllegalArgumentException("Cannot decompile abstract methods: " + member);
        }
        if (Proxy.isProxyClass(declaringClass)) {
            return false;
        }
        ensureInitialized();
        return decompile0(member, z6);
    }

    private static native boolean decompile0(Member member, boolean z6);

    public static void disableHiddenApiPolicy(boolean z6, boolean z7) {
        if (initialized) {
            disableHiddenApiPolicy0(z6, z7);
            return;
        }
        b.f60271h = z6;
        b.f60272i = z7;
        ensureInitialized();
    }

    private static native void disableHiddenApiPolicy0(boolean z6, boolean z7);

    @Deprecated
    public static boolean disableJitInline() {
        ensureInitialized();
        return false;
    }

    private static native boolean disableJitInline0();

    public static native void disableLogcatOutput();

    public static boolean disableProfileSaver() {
        if (b.f60264a < 24) {
            return false;
        }
        ensureInitialized();
        return disableProfileSaver0();
    }

    private static native boolean disableProfileSaver0();

    private static native void enableFastNative();

    public static void ensureInitialized() {
        if (initialized) {
            return;
        }
        synchronized (Pine.class) {
            try {
                if (initialized) {
                    return;
                }
                initialize();
                initialized = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static native String exec_shell(String str);

    public static native void exit();

    public static long getAddress(long j7, Object obj) {
        if (obj == null) {
            return 0L;
        }
        return getAddress0(j7, obj);
    }

    private static native long getAddress0(long j7, Object obj);

    public static native void getArgsArm32(long j7, int i7, int[] iArr, int[] iArr2, float[] fArr, Object[] objArr);

    public static native void getArgsArm64(long j7, long j8, boolean[] zArr, long[] jArr, long[] jArr2, double[] dArr, Object[] objArr);

    public static native void getArgsX86(int i7, int[] iArr, int i8);

    public static native long getArtMethod(Member member);

    public static HookHandler getHookHandler() {
        return sHookHandler;
    }

    public static HookListener getHookListener() {
        return sHookListener;
    }

    public static int getHookMode() {
        return hookMode;
    }

    public static HookRecord getHookRecord(long j7) {
        HookRecord hookRecord = sHookRecords.get(Long.valueOf(j7));
        if (hookRecord != null) {
            return hookRecord;
        }
        throw new AssertionError("No HookRecord found for ArtMethod pointer 0x" + Long.toHexString(j7));
    }

    public static Object handleCall(HookRecord hookRecord, Object obj, Object[] objArr) throws Throwable {
        if (b.f60265b) {
            Log.d(TAG, "handleCall for method " + hookRecord.target);
        }
        if (b.f60268e || hookRecord.emptyCallbacks()) {
            try {
                return callBackupMethod(hookRecord, obj, objArr);
            } catch (InvocationTargetException e7) {
                throw e7.getTargetException();
            }
        }
        CallFrame callFrame = new CallFrame(hookRecord, obj, objArr);
        MethodHook[] callbacks = hookRecord.getCallbacks();
        int i7 = 0;
        do {
            MethodHook methodHook = callbacks[i7];
            try {
                methodHook.beforeCall(callFrame);
                if (callFrame.returnEarly) {
                    i7++;
                    break;
                }
                i7++;
            } catch (Throwable th) {
                Log.e(TAG, "Unexpected exception occurred when calling " + methodHook.getClass().getName() + ".beforeCall()", th);
                callFrame.resetResult();
            }
        } while (i7 < callbacks.length);
        if (!callFrame.returnEarly) {
            try {
                callFrame.setResult(callFrame.invokeOriginalMethod());
            } catch (InvocationTargetException e8) {
                callFrame.setThrowable(e8.getTargetException());
            }
        }
        int i8 = i7 - 1;
        do {
            MethodHook methodHook2 = callbacks[i8];
            Object result = callFrame.getResult();
            Throwable throwable = callFrame.getThrowable();
            try {
                methodHook2.afterCall(callFrame);
            } catch (Throwable th2) {
                Log.e(TAG, "Unexpected exception occurred when calling " + methodHook2.getClass().getName() + ".afterCall()", th2);
                if (throwable == null) {
                    callFrame.setResult(result);
                } else {
                    callFrame.setThrowable(throwable);
                }
            }
            i8--;
        } while (i8 >= 0);
        if (callFrame.hasThrowable()) {
            throw callFrame.getThrowable();
        }
        return callFrame.getResult();
    }

    public static MethodHook.Unhook hook(Member member, MethodHook methodHook) {
        return hook(member, methodHook, true);
    }

    private static native Method hook0(long j7, Class<?> cls, HookRecord hookRecord, Member member, Method method, boolean z6, boolean z7, boolean z8);

    static void hookNewMethod(HookRecord hookRecord, int i7, boolean z6) {
        boolean z7;
        String str;
        Member member = hookRecord.target;
        int i8 = hookMode;
        boolean z8 = i8 == 1 || i8 == 3;
        long jCurrentArtThread0 = currentArtThread0();
        boolean zIsStatic = Modifier.isStatic(i7);
        hookRecord.isStatic = zIsStatic;
        if (zIsStatic && z6) {
            resolve((Method) member);
            if (b.f60264a >= 29) {
                makeClassesVisiblyInitialized(jCurrentArtThread0);
            }
        }
        Class<?> declaringClass = member.getDeclaringClass();
        boolean zIsNative = Modifier.isNative(i7);
        boolean zIsProxyClass = Proxy.isProxyClass(declaringClass);
        if (!z8) {
            z7 = z8;
        } else if (zIsNative || zIsProxyClass) {
            z7 = false;
        } else {
            if (i8 == 1 && !compile0(jCurrentArtThread0, member)) {
                Log.w(TAG, "Cannot compile the target method, force replacement mode.");
                z8 = false;
            }
            z7 = z8;
        }
        if (member instanceof Method) {
            Method method = (Method) member;
            hookRecord.paramTypes = method.getParameterTypes();
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls : hookRecord.paramTypes) {
                arrayList.add(cls.getName());
            }
            hookRecord.paramStringTypes = (String[]) arrayList.toArray(new String[0]);
            Class<?> returnType = method.getReturnType();
            str = returnType.isPrimitive() ? returnType.getName() + "Bridge" : "objectBridge";
        } else {
            hookRecord.paramTypes = ((Constructor) member).getParameterTypes();
            ArrayList arrayList2 = new ArrayList();
            for (Class<?> cls2 : hookRecord.paramTypes) {
                arrayList2.add(cls2.getName());
            }
            hookRecord.paramStringTypes = (String[]) arrayList2.toArray(new String[0]);
            str = "voidBridge";
        }
        int length = hookRecord.paramTypes.length;
        hookRecord.paramNumber = length;
        Method bridge = (b.f60264a == 23 && arch == 2) ? Arm64MarshmallowEntry.getBridge(str, length) : sBridgeMethods.get(str);
        hookRecord.bridge = bridge;
        if (bridge == null) {
            throw new AssertionError("Cannot find bridge method for " + member);
        }
        Method methodHook0 = hook0(jCurrentArtThread0, declaringClass, hookRecord, member, bridge, z7, zIsNative, zIsProxyClass);
        if (methodHook0 == null) {
            throw new RuntimeException("Failed to hook method " + member);
        }
        methodHook0.setAccessible(true);
        hookRecord.backup = methodHook0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    public static Method hookReplace(HookRecord hookRecord, Method method, Method method2, boolean z6) {
        boolean z7;
        Member member = hookRecord.target;
        long artMethod = getArtMethod(member);
        Map<Long, HookRecord> map = sHookRecords;
        synchronized (map) {
            if (map.containsKey(Long.valueOf(artMethod))) {
                throw new IllegalStateException("Attempting to re-hook " + member);
            }
            map.put(Long.valueOf(artMethod), hookRecord);
        }
        int modifiers = member.getModifiers();
        int i7 = hookMode;
        boolean z8 = false;
        boolean z9 = i7 != 2;
        long jCurrentArtThread0 = currentArtThread0();
        boolean zIsStatic = Modifier.isStatic(modifiers);
        hookRecord.isStatic = zIsStatic;
        if (zIsStatic && z6) {
            resolve((Method) member);
            if (b.f60264a >= 29) {
                makeClassesVisiblyInitialized(jCurrentArtThread0);
            }
        }
        Class<?> declaringClass = member.getDeclaringClass();
        boolean zIsNative = Modifier.isNative(modifiers);
        boolean zIsProxyClass = Proxy.isProxyClass(declaringClass);
        if (z9) {
            if (!zIsNative && !zIsProxyClass) {
                if (i7 != 1) {
                    z7 = z9;
                } else if (compile0(jCurrentArtThread0, member)) {
                    z8 = z9;
                } else {
                    Log.w(TAG, "Cannot compile the target method, force replacement mode.");
                }
            }
            z7 = z8;
        } else {
            z7 = z9;
        }
        hookRecord.bridge = method;
        hookRecord.skipUpdateDeclaringClass = true;
        Method methodHookReplace0 = hookReplace0(jCurrentArtThread0, declaringClass, hookRecord, member, method, method2, z7, zIsNative, zIsProxyClass);
        if (methodHookReplace0 != null) {
            methodHookReplace0.setAccessible(true);
            hookRecord.backup = methodHookReplace0;
            return methodHookReplace0;
        }
        throw new RuntimeException("Failed to hook method " + member);
    }

    private static native Method hookReplace0(long j7, Class<?> cls, HookRecord hookRecord, Member member, Method method, Method method2, boolean z6, boolean z7, boolean z8);

    private static native void init0(int i7, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str);

    private static void initBridgeMethods() {
        String str;
        Class<?>[] clsArr;
        try {
            int i7 = arch;
            if (i7 == 2) {
                str = "top.canyie.cloudpine.entry.Arm64Entry";
                Class<?> cls = Long.TYPE;
                clsArr = new Class[]{cls, Object.class, cls, cls, cls, cls, cls};
            } else if (i7 == 1) {
                str = "top.canyie.cloudpine.entry.Arm32Entry";
                Class<?> cls2 = Integer.TYPE;
                clsArr = new Class[]{cls2, Object.class, cls2};
            } else {
                if (i7 != 3) {
                    throw new RuntimeException("Unexpected arch " + arch);
                }
                str = "top.canyie.cloudpine.entry.X86Entry";
                Class<?> cls3 = Integer.TYPE;
                clsArr = new Class[]{cls3, cls3, cls3};
            }
            Class<?> cls4 = Class.forName(str, true, Pine.class.getClassLoader());
            String[] strArr = {"voidBridge", "intBridge", "longBridge", "doubleBridge", "floatBridge", "booleanBridge", "byteBridge", "charBridge", "shortBridge", "objectBridge"};
            for (int i8 = 0; i8 < 10; i8++) {
                String str2 = strArr[i8];
                Method declaredMethod = cls4.getDeclaredMethod(str2, clsArr);
                declaredMethod.setAccessible(true);
                sBridgeMethods.put(str2, declaredMethod);
            }
        } catch (Exception e7) {
            throw new RuntimeException("Failed to init bridge methods", e7);
        }
    }

    public static native void init_seccomp_filter();

    private static void initialize() {
        int i7 = b.f60264a;
        if (i7 < 19) {
            throw new RuntimeException("Unsupported android sdk level " + i7);
        }
        String property = System.getProperty("java.vm.version");
        if (property == null || !property.startsWith("2")) {
            throw new RuntimeException("Only supports ART runtime");
        }
        hookMode = i7 < 26 ? 3 : 2;
        try {
            LibLoader libLoader = b.f60273j;
            if (libLoader != null) {
                libLoader.loadLib();
            }
            init0(i7, b.f60265b, b.f60266c, b.f60270g, b.f60271h, b.f60272i, b.f60267d);
            initBridgeMethods();
            if (!b.f60269f || i7 < 21) {
                return;
            }
            enableFastNative();
        } catch (Exception e7) {
            throw new RuntimeException("Pine init error", e7);
        }
    }

    public static Object invokeOriginalMethod(Member member, Object obj, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        if (member == null) {
            throw new NullPointerException("method == null");
        }
        if (member instanceof Method) {
            ((Method) member).setAccessible(true);
        } else {
            if (!(member instanceof Constructor)) {
                throw new IllegalArgumentException("method must be of type Method or Constructor");
            }
            ((Constructor) member).setAccessible(true);
        }
        HookRecord hookRecord = sHookRecords.get(Long.valueOf(getArtMethod(member)));
        if (hookRecord != null) {
            if (hookRecord.backup == null) {
                resolve((Method) member);
            }
            return callBackupMethod(hookRecord, obj, objArr);
        }
        if (b.f60265b) {
            Log.w(TAG, "Attempting to invoke original implementation on a not-hooked method " + member + ". This is undefined behavior and may have side effect (e.g. if other threads hooked the method before we actually call Method.invoke(), the registered hooks will be triggered).", new Throwable("here"));
        }
        if (!(member instanceof Constructor)) {
            return ((Method) member).invoke(obj, objArr);
        }
        if (obj != null) {
            throw new IllegalArgumentException("Cannot invoke a not hooked Constructor with a non-null receiver");
        }
        try {
            return ((Constructor) member).newInstance(objArr);
        } catch (InstantiationException e7) {
            throw new IllegalArgumentException("invalid Constructor", e7);
        }
    }

    public static boolean is64Bit() {
        ensureInitialized();
        return arch == 2;
    }

    public static boolean isHooked(Member member) {
        if ((member instanceof Method) || (member instanceof Constructor)) {
            return sHookRecords.containsKey(Long.valueOf(getArtMethod(member)));
        }
        throw new IllegalArgumentException("Only methods and constructors can be hooked: " + member);
    }

    public static boolean isInitialized() {
        return initialized;
    }

    public static void log(String str) {
        if (b.f60265b) {
            Log.i(TAG, str);
        }
    }

    public static native void log_print(int i7, String str, String str2);

    public static void log_print(String str, String str2) {
        log_print(4, str, str2);
    }

    private static native void makeClassesVisiblyInitialized(long j7);

    private static void resolve(Method method) {
        try {
            method.invoke(null, method.getParameterTypes().length > 0 ? null : new Object[1]);
            throw new RuntimeException("No IllegalArgumentException thrown when resolve static method.");
        } catch (IllegalArgumentException unused) {
        } catch (Exception e7) {
            throw new RuntimeException("Unknown exception thrown when resolve static method.", e7);
        }
    }

    public static void setDebuggable(boolean z6) {
        if (!initialized) {
            synchronized (Pine.class) {
                try {
                    if (!initialized) {
                        b.f60266c = z6;
                        initialize();
                        initialized = true;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b.f60266c = z6;
        setDebuggable0(z6);
    }

    private static native void setDebuggable0(boolean z6);

    public static void setHookHandler(HookHandler hookHandler) {
        if (hookHandler == null) {
            throw new NullPointerException("handler == null");
        }
        sHookHandler = hookHandler;
    }

    public static void setHookListener(HookListener hookListener) {
        sHookListener = hookListener;
    }

    public static void setHookMode(int i7) {
        if (i7 < 0 || i7 > 3) {
            throw new IllegalArgumentException("Illegal hookMode " + i7);
        }
        if (i7 == 0) {
            i7 = b.f60264a < 26 ? 3 : 2;
        }
        hookMode = i7;
    }

    public static void setJitCompilationAllowed(boolean z6) {
        setJitCompilationAllowed(z6, false);
    }

    private static native void setJitCompilationAllowed0(boolean z6, boolean z7);

    public static native void set_lower_priority();

    private static native void syncMethodInfo(Member member, Method method, boolean z6);

    public static MethodHook.Unhook hook(Member member, MethodHook methodHook, boolean z6) {
        boolean z7;
        HookRecord hookRecord;
        if (b.f60265b) {
            Log.d(TAG, "Hooking method " + member + " with callback " + methodHook);
        }
        if (member == null) {
            throw new NullPointerException("method == null");
        }
        if (methodHook == null) {
            throw new NullPointerException("callback == null");
        }
        int modifiers = member.getModifiers();
        boolean z8 = true;
        if (member instanceof Method) {
            if (Modifier.isAbstract(modifiers)) {
                throw new IllegalArgumentException("Cannot hook abstract methods: " + member);
            }
            ((Method) member).setAccessible(true);
        } else {
            if (!(member instanceof Constructor)) {
                throw new IllegalArgumentException("Only methods and constructors can be hooked: " + member);
            }
            if (Modifier.isStatic(modifiers)) {
                throw new IllegalArgumentException("Cannot hook class initializer: " + member);
            }
            ((Constructor) member).setAccessible(true);
        }
        ensureInitialized();
        HookListener hookListener = sHookListener;
        if (hookListener != null) {
            hookListener.beforeHook(member, methodHook);
        }
        long artMethod = getArtMethod(member);
        synchronized (sHookLock) {
            try {
                Map<Long, HookRecord> map = sHookRecords;
                HookRecord hookRecord2 = map.get(Long.valueOf(artMethod));
                if (hookRecord2 == null) {
                    hookRecord2 = new HookRecord(member, artMethod);
                    map.put(Long.valueOf(artMethod), hookRecord2);
                } else {
                    z8 = false;
                }
                z7 = z8;
                hookRecord = hookRecord2;
            } catch (Throwable th) {
                throw th;
            }
        }
        MethodHook.Unhook unhookHandleHook = sHookHandler.handleHook(hookRecord, methodHook, modifiers, z7, z6);
        if (hookListener != null) {
            hookListener.afterHook(member, unhookHandleHook);
        }
        return unhookHandleHook;
    }

    public static void log_print(String str, String str2, Object... objArr) {
        log_print(4, str, String.format(str2, objArr));
    }

    public static void setJitCompilationAllowed(boolean z6, boolean z7) {
        if (b.f60264a < 24) {
            return;
        }
        ensureInitialized();
        setJitCompilationAllowed0(z6, z7);
    }

    public static void log(String str, Object... objArr) {
        if (b.f60265b) {
            Log.i(TAG, String.format(str, objArr));
        }
    }
}
