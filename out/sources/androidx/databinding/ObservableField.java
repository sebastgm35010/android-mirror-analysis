package androidx.databinding;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableField<T> extends BaseObservableField implements Serializable {
    static final long serialVersionUID = 1;
    private T mValue;

    public ObservableField(T t6) {
        this.mValue = t6;
    }

    @Nullable
    public T get() {
        return this.mValue;
    }

    public void set(T t6) {
        if (t6 != this.mValue) {
            this.mValue = t6;
            notifyChange();
        }
    }

    public ObservableField() {
    }

    public ObservableField(Observable... observableArr) {
        super(observableArr);
    }
}
