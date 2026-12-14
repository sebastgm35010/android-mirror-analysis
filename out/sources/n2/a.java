package n2;

import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00010\u00052\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ln2/a;", "", "Lj3/b;", "Ln2/c;", "data", "Lretrofit2/Call;", "Ln2/d;", bc.aB, "(Lj3/b;)Lretrofit2/Call;", "module_ecconfig_release"}, k = 1, mv = {1, 5, 1})
public interface a {
    @POST("/sdk/distribution/get")
    @NotNull
    Call<Object> a(@Body @NotNull j3.b data);
}
