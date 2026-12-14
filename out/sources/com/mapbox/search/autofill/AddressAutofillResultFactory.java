package com.mapbox.search.autofill;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u0007*\u00020\tH\u0002J\u000e\u0010\u0010\u001a\u0004\u0018\u00010\f*\u00020\tH\u0002J\u000e\u0010\u0010\u001a\u0004\u0018\u00010\f*\u00020\u000eH\u0002¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofillResultFactory;", "", "()V", "createAddressAutofillResultOrNull", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/mapbox/search/autofill/AddressAutofillResult;", "result", "Lcom/mapbox/search/base/result/BaseSearchResult;", "createAddressAutofillSuggestions", "", "Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", "baseSuggestions", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "toAddressAutofillResult", "toAddressAutofillSuggestion", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AddressAutofillResultFactory {
    private final AddressAutofillResult toAddressAutofillResult(BaseSearchResult baseSearchResult) {
        AddressAutofillSuggestion addressAutofillSuggestion = toAddressAutofillSuggestion(baseSearchResult);
        if (addressAutofillSuggestion == null) {
            return null;
        }
        return new AddressAutofillResult(baseSearchResult.getId(), baseSearchResult.getMapboxId(), addressAutofillSuggestion, baseSearchResult.getCoordinate(), addressAutofillSuggestion.getAddress());
    }

    private final AddressAutofillSuggestion toAddressAutofillSuggestion(BaseSearchResult baseSearchResult) {
        AddressComponents addressComponentsFromCoreSdkAddress = AddressComponents.INSTANCE.fromCoreSdkAddress(baseSearchResult.getAddress(), baseSearchResult.getMetadata());
        if (addressComponentsFromCoreSdkAddress == null) {
            return null;
        }
        String name = baseSearchResult.getName();
        String fullAddress = baseSearchResult.getFullAddress();
        if (fullAddress == null) {
            fullAddress = addressComponentsFromCoreSdkAddress.formattedAddress$autofill_ndk27_release();
        }
        return new AddressAutofillSuggestion(name, fullAddress, baseSearchResult.getCoordinate(), addressComponentsFromCoreSdkAddress, null);
    }

    @NotNull
    public final Expected<Exception, AddressAutofillResult> createAddressAutofillResultOrNull(@NotNull BaseSearchResult result) {
        Intrinsics.j(result, "result");
        AddressAutofillResult addressAutofillResult = toAddressAutofillResult(result);
        Expected<Exception, AddressAutofillResult> expectedCreateValue = addressAutofillResult == null ? null : ExpectedFactory.createValue(addressAutofillResult);
        if (expectedCreateValue != null) {
            return expectedCreateValue;
        }
        Expected<Exception, AddressAutofillResult> expectedCreateError = ExpectedFactory.createError(new Exception(Intrinsics.s("Unable to create AddressAutofillResult from ", result)));
        Intrinsics.i(expectedCreateError, "createError(Exception(\"U…illResult from $result\"))");
        return expectedCreateError;
    }

    @NotNull
    public final List<AddressAutofillSuggestion> createAddressAutofillSuggestions(@NotNull List<? extends BaseSearchSuggestion> baseSuggestions) {
        Intrinsics.j(baseSuggestions, "baseSuggestions");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = baseSuggestions.iterator();
        while (it.hasNext()) {
            AddressAutofillSuggestion addressAutofillSuggestion = toAddressAutofillSuggestion((BaseSearchSuggestion) it.next());
            if (addressAutofillSuggestion != null) {
                arrayList.add(addressAutofillSuggestion);
            }
        }
        return arrayList;
    }

    private final AddressAutofillSuggestion toAddressAutofillSuggestion(BaseSearchSuggestion baseSearchSuggestion) {
        AddressComponents addressComponentsFromCoreSdkAddress = AddressComponents.INSTANCE.fromCoreSdkAddress(baseSearchSuggestion.getAddress(), baseSearchSuggestion.getMetadata());
        if (addressComponentsFromCoreSdkAddress == null) {
            return null;
        }
        String name = baseSearchSuggestion.getName();
        String fullAddress = baseSearchSuggestion.getFullAddress();
        if (fullAddress == null) {
            fullAddress = addressComponentsFromCoreSdkAddress.formattedAddress$autofill_ndk27_release();
        }
        return new AddressAutofillSuggestion(name, fullAddress, baseSearchSuggestion.getCoordinate(), addressComponentsFromCoreSdkAddress, baseSearchSuggestion);
    }
}
