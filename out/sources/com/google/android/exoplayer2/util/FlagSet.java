package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class FlagSet {
    private final SparseBooleanArray flags;

    public boolean contains(int i7) {
        return this.flags.get(i7);
    }

    public boolean containsAny(int... iArr) {
        for (int i7 : iArr) {
            if (contains(i7)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagSet)) {
            return false;
        }
        FlagSet flagSet = (FlagSet) obj;
        if (Util.SDK_INT >= 24) {
            return this.flags.equals(flagSet.flags);
        }
        if (size() != flagSet.size()) {
            return false;
        }
        for (int i7 = 0; i7 < size(); i7++) {
            if (get(i7) != flagSet.get(i7)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i7) {
        Assertions.checkIndex(i7, 0, size());
        return this.flags.keyAt(i7);
    }

    public int hashCode() {
        if (Util.SDK_INT >= 24) {
            return this.flags.hashCode();
        }
        int size = size();
        for (int i7 = 0; i7 < size(); i7++) {
            size = (size * 31) + get(i7);
        }
        return size;
    }

    public int size() {
        return this.flags.size();
    }

    public static final class Builder {
        private boolean buildCalled;
        private final SparseBooleanArray flags = new SparseBooleanArray();

        public Builder add(int i7) {
            Assertions.checkState(!this.buildCalled);
            this.flags.append(i7, true);
            return this;
        }

        public Builder addAll(int... iArr) {
            for (int i7 : iArr) {
                add(i7);
            }
            return this;
        }

        public Builder addIf(int i7, boolean z6) {
            return z6 ? add(i7) : this;
        }

        public FlagSet build() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new FlagSet(this.flags);
        }

        public Builder remove(int i7) {
            Assertions.checkState(!this.buildCalled);
            this.flags.delete(i7);
            return this;
        }

        public Builder removeAll(int... iArr) {
            for (int i7 : iArr) {
                remove(i7);
            }
            return this;
        }

        public Builder removeIf(int i7, boolean z6) {
            return z6 ? remove(i7) : this;
        }

        public Builder addAll(FlagSet flagSet) {
            for (int i7 = 0; i7 < flagSet.size(); i7++) {
                add(flagSet.get(i7));
            }
            return this;
        }
    }

    private FlagSet(SparseBooleanArray sparseBooleanArray) {
        this.flags = sparseBooleanArray;
    }
}
