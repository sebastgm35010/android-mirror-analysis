package com.mapbox.search.base.result;

import com.mapbox.search.internal.bindgen.Error;
import com.mapbox.search.internal.bindgen.SearchResponse;
import com.mapbox.search.internal.bindgen.SearchResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"mapToBase", "Lcom/mapbox/search/base/result/BaseSearchResponse;", "Lcom/mapbox/search/internal/bindgen/SearchResponse;", "Lcom/mapbox/search/base/core/CoreSearchResponse;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BaseSearchResponseKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Error.Type.values().length];
            iArr[Error.Type.CONNECTION_ERROR.ordinal()] = 1;
            iArr[Error.Type.HTTP_ERROR.ordinal()] = 2;
            iArr[Error.Type.INTERNAL_ERROR.ordinal()] = 3;
            iArr[Error.Type.REQUEST_CANCELLED.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final BaseSearchResponse mapToBase(@NotNull SearchResponse searchResponse) {
        BaseSearchResponse.Result connectionError;
        BaseSearchResponse.Result success;
        Intrinsics.j(searchResponse, "<this>");
        if (searchResponse.getResults().isValue()) {
            List<SearchResult> value = searchResponse.getResults().getValue();
            if (value == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            List<SearchResult> list = value;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            for (SearchResult it : list) {
                Intrinsics.i(it, "it");
                arrayList.add(BaseRawSearchResultKt.mapToBase(it));
            }
            success = new BaseSearchResponse.Result.Success(arrayList);
        } else {
            Error error = searchResponse.getResults().getError();
            if (error == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            Error error2 = error;
            Error.Type typeInfo = error2.getTypeInfo();
            int i7 = typeInfo == null ? -1 : WhenMappings.$EnumSwitchMapping$0[typeInfo.ordinal()];
            if (i7 == -1) {
                throw new IllegalStateException();
            }
            if (i7 == 1) {
                String message = error2.getConnectionError().getMessage();
                Intrinsics.i(message, "error.connectionError.message");
                connectionError = new BaseSearchResponse.Result.Error.ConnectionError(message);
            } else if (i7 == 2) {
                int httpCode = error2.getHttpError().getHttpCode();
                String message2 = error2.getHttpError().getMessage();
                Intrinsics.i(message2, "error.httpError.message");
                connectionError = new BaseSearchResponse.Result.Error.HttpError(httpCode, message2);
            } else if (i7 == 3) {
                String message3 = error2.getInternalError().getMessage();
                Intrinsics.i(message3, "error.internalError.message");
                connectionError = new BaseSearchResponse.Result.Error.InternalError(message3);
            } else {
                if (i7 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                String reason = error2.getRequestCancelled().getReason();
                Intrinsics.i(reason, "error.requestCancelled.reason");
                connectionError = new BaseSearchResponse.Result.Error.RequestCancelled(reason);
            }
            success = connectionError;
        }
        String responseUUID = searchResponse.getResponseUUID();
        Intrinsics.i(responseUUID, "responseUUID");
        return new BaseSearchResponse(success, responseUUID);
    }
}
