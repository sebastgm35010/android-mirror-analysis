package net.easyconn.custom.home.staggered_grid;

import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import net.easyconn.custom.home.b;
import org.json.JSONException;
import org.json.JSONObject;
import q5.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class StaggeredGridItem {

    @NonNull
    public final String key;

    @Nullable
    public a mStaggeredActionListener;

    public StaggeredGridItem(@NonNull String str) {
        this.key = str;
    }

    public abstract /* synthetic */ int getItemLayout();

    public abstract /* synthetic */ int getItemType();

    @NonNull
    public String getKey() {
        return this.key;
    }

    public int hashCode() {
        return Objects.hash(this.key);
    }

    public boolean isSingleLine() {
        return false;
    }

    public void notifyItemChanged() {
        a aVar = this.mStaggeredActionListener;
        if (aVar != null) {
            aVar.a();
        }
    }

    public abstract /* synthetic */ void onBindViewHolder(@NonNull r5.a aVar, int i7);

    public void onCreate(@NonNull r5.a aVar) {
        b.f58460a.a(this.key, "onCreate()");
    }

    public void onDestroy() {
        b.f58460a.a(this.key, "onDestroy()");
    }

    public boolean onReceiveMessage(@NonNull Message message) {
        b.f58460a.a(this.key, "onReceiveMessage()");
        return true;
    }

    public void setStaggeredActionListener(a aVar) {
        this.mStaggeredActionListener = aVar;
    }

    @NonNull
    public JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.key);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    @NonNull
    public String toString() {
        return toJSONObject().toString();
    }
}
