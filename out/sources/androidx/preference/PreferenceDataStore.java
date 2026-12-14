package androidx.preference;

import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceDataStore {
    public boolean getBoolean(String str, boolean z6) {
        return z6;
    }

    public float getFloat(String str, float f7) {
        return f7;
    }

    public int getInt(String str, int i7) {
        return i7;
    }

    public long getLong(String str, long j7) {
        return j7;
    }

    @Nullable
    public String getString(String str, @Nullable String str2) {
        return str2;
    }

    @Nullable
    public Set<String> getStringSet(String str, @Nullable Set<String> set) {
        return set;
    }

    public void putBoolean(String str, boolean z6) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putFloat(String str, float f7) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putInt(String str, int i7) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putLong(String str, long j7) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putString(String str, @Nullable String str2) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putStringSet(String str, @Nullable Set<String> set) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }
}
