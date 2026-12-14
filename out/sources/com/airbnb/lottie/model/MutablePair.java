package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MutablePair<T> {

    @Nullable
    T first;

    @Nullable
    T second;

    private static boolean objectsEqual(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return objectsEqual(pair.first, this.first) && objectsEqual(pair.second, this.second);
    }

    public int hashCode() {
        T t6 = this.first;
        int iHashCode = t6 == null ? 0 : t6.hashCode();
        T t7 = this.second;
        return iHashCode ^ (t7 != null ? t7.hashCode() : 0);
    }

    public void set(T t6, T t7) {
        this.first = t6;
        this.second = t7;
    }

    public String toString() {
        return "Pair{" + this.first + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.second + "}";
    }
}
