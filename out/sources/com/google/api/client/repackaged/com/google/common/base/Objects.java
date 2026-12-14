package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.Beta;
import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
public final class Objects {

    public static final class ToStringHelper {
        private final String className;
        private boolean omitNullValues;
        private final List<ValueHolder> valueHolders;

        private static final class ValueHolder {
            final StringBuilder builder;
            boolean isNull;

            private ValueHolder() {
                this.builder = new StringBuilder();
            }
        }

        private ValueHolder addHolder() {
            ValueHolder valueHolder = new ValueHolder();
            this.valueHolders.add(valueHolder);
            return valueHolder;
        }

        private StringBuilder checkNameAndAppend(String str) {
            Preconditions.checkNotNull(str);
            StringBuilder sb = addHolder().builder;
            sb.append(str);
            sb.append('=');
            return sb;
        }

        public ToStringHelper add(String str, @Nullable Object obj) {
            Preconditions.checkNotNull(str);
            StringBuilder sb = addHolder(obj).builder;
            sb.append(str);
            sb.append('=');
            sb.append(obj);
            return this;
        }

        public ToStringHelper addValue(@Nullable Object obj) {
            addHolder(obj).builder.append(obj);
            return this;
        }

        @Beta
        public ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        public String toString() {
            boolean z6 = this.omitNullValues;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.className);
            sb.append('{');
            boolean z7 = false;
            for (ValueHolder valueHolder : this.valueHolders) {
                if (!z6 || !valueHolder.isNull) {
                    if (z7) {
                        sb.append(SearchAddress.SEPARATOR);
                    } else {
                        z7 = true;
                    }
                    sb.append((CharSequence) valueHolder.builder);
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private ToStringHelper(String str) {
            this.valueHolders = new LinkedList();
            this.omitNullValues = false;
            this.className = (String) Preconditions.checkNotNull(str);
        }

        public ToStringHelper addValue(boolean z6) {
            addHolder().builder.append(z6);
            return this;
        }

        private ValueHolder addHolder(@Nullable Object obj) {
            ValueHolder valueHolderAddHolder = addHolder();
            valueHolderAddHolder.isNull = obj == null;
            return valueHolderAddHolder;
        }

        public ToStringHelper add(String str, boolean z6) {
            checkNameAndAppend(str).append(z6);
            return this;
        }

        public ToStringHelper addValue(char c7) {
            addHolder().builder.append(c7);
            return this;
        }

        public ToStringHelper add(String str, char c7) {
            checkNameAndAppend(str).append(c7);
            return this;
        }

        public ToStringHelper addValue(double d7) {
            addHolder().builder.append(d7);
            return this;
        }

        public ToStringHelper add(String str, double d7) {
            checkNameAndAppend(str).append(d7);
            return this;
        }

        public ToStringHelper addValue(float f7) {
            addHolder().builder.append(f7);
            return this;
        }

        public ToStringHelper add(String str, float f7) {
            checkNameAndAppend(str).append(f7);
            return this;
        }

        public ToStringHelper addValue(int i7) {
            addHolder().builder.append(i7);
            return this;
        }

        public ToStringHelper add(String str, int i7) {
            checkNameAndAppend(str).append(i7);
            return this;
        }

        public ToStringHelper addValue(long j7) {
            addHolder().builder.append(j7);
            return this;
        }

        public ToStringHelper add(String str, long j7) {
            checkNameAndAppend(str).append(j7);
            return this;
        }
    }

    private Objects() {
    }

    public static boolean equal(@Nullable Object obj, @Nullable Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <T> T firstNonNull(@Nullable T t6, @Nullable T t7) {
        return t6 != null ? t6 : (T) Preconditions.checkNotNull(t7);
    }

    public static int hashCode(@Nullable Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    private static String simpleName(Class<?> cls) {
        String strReplaceAll = cls.getName().replaceAll("\\$[0-9]+", "\\$");
        int iLastIndexOf = strReplaceAll.lastIndexOf(36);
        if (iLastIndexOf == -1) {
            iLastIndexOf = strReplaceAll.lastIndexOf(46);
        }
        return strReplaceAll.substring(iLastIndexOf + 1);
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(simpleName(obj.getClass()));
    }

    public static ToStringHelper toStringHelper(Class<?> cls) {
        return new ToStringHelper(simpleName(cls));
    }

    public static ToStringHelper toStringHelper(String str) {
        return new ToStringHelper(str);
    }
}
