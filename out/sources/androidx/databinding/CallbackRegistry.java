package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CallbackRegistry<C, T, A> implements Cloneable {
    private static final String TAG = "CallbackRegistry";
    private List<C> mCallbacks = new ArrayList();
    private long mFirst64Removed = 0;
    private int mNotificationLevel;
    private final NotifierCallback<C, T, A> mNotifier;
    private long[] mRemainderRemoved;

    public static abstract class NotifierCallback<C, T, A> {
        public abstract void onNotifyCallback(C c7, T t6, int i7, A a7);
    }

    public CallbackRegistry(NotifierCallback<C, T, A> notifierCallback) {
        this.mNotifier = notifierCallback;
    }

    private boolean isRemoved(int i7) {
        int i8;
        if (i7 < 64) {
            return ((1 << i7) & this.mFirst64Removed) != 0;
        }
        long[] jArr = this.mRemainderRemoved;
        if (jArr != null && (i8 = (i7 / 64) - 1) < jArr.length) {
            return ((1 << (i7 % 64)) & jArr[i8]) != 0;
        }
        return false;
    }

    private void notifyFirst64(T t6, int i7, A a7) {
        notifyCallbacks(t6, i7, a7, 0, Math.min(64, this.mCallbacks.size()), this.mFirst64Removed);
    }

    private void notifyRecurse(T t6, int i7, A a7) {
        int size = this.mCallbacks.size();
        long[] jArr = this.mRemainderRemoved;
        int length = jArr == null ? -1 : jArr.length - 1;
        notifyRemainder(t6, i7, a7, length);
        notifyCallbacks(t6, i7, a7, (length + 2) * 64, size, 0L);
    }

    private void notifyRemainder(T t6, int i7, A a7, int i8) {
        if (i8 < 0) {
            notifyFirst64(t6, i7, a7);
            return;
        }
        long j7 = this.mRemainderRemoved[i8];
        int i9 = (i8 + 1) * 64;
        int iMin = Math.min(this.mCallbacks.size(), i9 + 64);
        notifyRemainder(t6, i7, a7, i8 - 1);
        notifyCallbacks(t6, i7, a7, i9, iMin, j7);
    }

    private void removeRemovedCallbacks(int i7, long j7) {
        long j8 = Long.MIN_VALUE;
        for (int i8 = i7 + 63; i8 >= i7; i8--) {
            if ((j7 & j8) != 0) {
                this.mCallbacks.remove(i8);
            }
            j8 >>>= 1;
        }
    }

    private void setRemovalBit(int i7) {
        if (i7 < 64) {
            this.mFirst64Removed = (1 << i7) | this.mFirst64Removed;
            return;
        }
        int i8 = (i7 / 64) - 1;
        long[] jArr = this.mRemainderRemoved;
        if (jArr == null) {
            this.mRemainderRemoved = new long[this.mCallbacks.size() / 64];
        } else if (jArr.length <= i8) {
            long[] jArr2 = new long[this.mCallbacks.size() / 64];
            long[] jArr3 = this.mRemainderRemoved;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.mRemainderRemoved = jArr2;
        }
        long j7 = 1 << (i7 % 64);
        long[] jArr4 = this.mRemainderRemoved;
        jArr4[i8] = j7 | jArr4[i8];
    }

    public synchronized void add(C c7) {
        try {
            if (c7 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.mCallbacks.lastIndexOf(c7);
            if (iLastIndexOf < 0 || isRemoved(iLastIndexOf)) {
                this.mCallbacks.add(c7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clear() {
        try {
            if (this.mNotificationLevel == 0) {
                this.mCallbacks.clear();
            } else if (!this.mCallbacks.isEmpty()) {
                for (int size = this.mCallbacks.size() - 1; size >= 0; size--) {
                    setRemovalBit(size);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized ArrayList<C> copyCallbacks() {
        ArrayList<C> arrayList;
        arrayList = new ArrayList<>(this.mCallbacks.size());
        int size = this.mCallbacks.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!isRemoved(i7)) {
                arrayList.add(this.mCallbacks.get(i7));
            }
        }
        return arrayList;
    }

    public synchronized boolean isEmpty() {
        if (this.mCallbacks.isEmpty()) {
            return true;
        }
        if (this.mNotificationLevel == 0) {
            return false;
        }
        int size = this.mCallbacks.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!isRemoved(i7)) {
                return false;
            }
        }
        return true;
    }

    public synchronized void notifyCallbacks(T t6, int i7, A a7) {
        try {
            this.mNotificationLevel++;
            notifyRecurse(t6, i7, a7);
            int i8 = this.mNotificationLevel - 1;
            this.mNotificationLevel = i8;
            if (i8 == 0) {
                long[] jArr = this.mRemainderRemoved;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j7 = this.mRemainderRemoved[length];
                        if (j7 != 0) {
                            removeRemovedCallbacks((length + 1) * 64, j7);
                            this.mRemainderRemoved[length] = 0;
                        }
                    }
                }
                long j8 = this.mFirst64Removed;
                if (j8 != 0) {
                    removeRemovedCallbacks(0, j8);
                    this.mFirst64Removed = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void remove(C c7) {
        try {
            if (this.mNotificationLevel == 0) {
                this.mCallbacks.remove(c7);
            } else {
                int iLastIndexOf = this.mCallbacks.lastIndexOf(c7);
                if (iLastIndexOf >= 0) {
                    setRemovalBit(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized CallbackRegistry<C, T, A> m13clone() {
        CallbackRegistry<C, T, A> callbackRegistry;
        CloneNotSupportedException e7;
        try {
            callbackRegistry = (CallbackRegistry) super.clone();
            try {
                callbackRegistry.mFirst64Removed = 0L;
                callbackRegistry.mRemainderRemoved = null;
                callbackRegistry.mNotificationLevel = 0;
                callbackRegistry.mCallbacks = new ArrayList();
                int size = this.mCallbacks.size();
                for (int i7 = 0; i7 < size; i7++) {
                    if (!isRemoved(i7)) {
                        callbackRegistry.mCallbacks.add(this.mCallbacks.get(i7));
                    }
                }
            } catch (CloneNotSupportedException e8) {
                e7 = e8;
                e7.printStackTrace();
            }
        } catch (CloneNotSupportedException e9) {
            callbackRegistry = null;
            e7 = e9;
        }
        return callbackRegistry;
    }

    public synchronized void copyCallbacks(List<C> list) {
        list.clear();
        int size = this.mCallbacks.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!isRemoved(i7)) {
                list.add(this.mCallbacks.get(i7));
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void notifyCallbacks(T t6, int i7, A a7, int i8, int i9, long j7) {
        long j8 = 1;
        while (i8 < i9) {
            if ((j7 & j8) == 0) {
                this.mNotifier.onNotifyCallback(this.mCallbacks.get(i8), t6, i7, a7);
            }
            j8 <<= 1;
            i8++;
        }
    }
}
