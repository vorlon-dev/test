package io.ktor.http;

import io.ktor.util.StringValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.h10;
import p000.j10;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UrlDecodedParametersBuilder implements ParametersBuilder {
    private final boolean caseInsensitiveName;
    private final ParametersBuilder encodedParametersBuilder;

    public UrlDecodedParametersBuilder(ParametersBuilder parametersBuilder) {
        parametersBuilder.getClass();
        this.encodedParametersBuilder = parametersBuilder;
        this.caseInsensitiveName = parametersBuilder.getCaseInsensitiveName();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void append(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.encodedParametersBuilder.append(CodecsKt.encodeURLParameter$default(str, false, 1, null), CodecsKt.encodeURLParameterValue(str2));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendAll(String str, Iterable<String> iterable) {
        str.getClass();
        iterable.getClass();
        ParametersBuilder parametersBuilder = this.encodedParametersBuilder;
        String strEncodeURLParameter$default = CodecsKt.encodeURLParameter$default(str, false, 1, null);
        ArrayList arrayList = new ArrayList(j10.m6215t0(iterable, 10));
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.encodeURLParameterValue(it.next()));
        }
        parametersBuilder.appendAll(strEncodeURLParameter$default, arrayList);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendMissing(String str, Iterable<String> iterable) {
        str.getClass();
        iterable.getClass();
        ParametersBuilder parametersBuilder = this.encodedParametersBuilder;
        String strEncodeURLParameter$default = CodecsKt.encodeURLParameter$default(str, false, 1, null);
        ArrayList arrayList = new ArrayList(j10.m6215t0(iterable, 10));
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.encodeURLParameterValue(it.next()));
        }
        parametersBuilder.appendMissing(strEncodeURLParameter$default, arrayList);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public Parameters build() {
        return UrlDecodedParametersBuilderKt.decodeParameters(this.encodedParametersBuilder);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void clear() {
        this.encodedParametersBuilder.clear();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean contains(String str, String str2) {
        str.getClass();
        str2.getClass();
        return this.encodedParametersBuilder.contains(CodecsKt.encodeURLParameter$default(str, false, 1, null), CodecsKt.encodeURLParameterValue(str2));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public Set<Map.Entry<String, List<String>>> entries() {
        return UrlDecodedParametersBuilderKt.decodeParameters(this.encodedParametersBuilder).entries();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public String get(String str) {
        str.getClass();
        String str2 = this.encodedParametersBuilder.get(CodecsKt.encodeURLParameter$default(str, false, 1, null));
        if (str2 != null) {
            return CodecsKt.decodeURLQueryComponent$default(str2, 0, 0, true, null, 11, null);
        }
        return null;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public List<String> getAll(String str) {
        str.getClass();
        List<String> all = this.encodedParametersBuilder.getAll(CodecsKt.encodeURLParameter$default(str, false, 1, null));
        if (all == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(j10.m6215t0(all, 10));
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.decodeURLQueryComponent$default((String) it.next(), 0, 0, true, null, 11, null));
        }
        return arrayList;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean getCaseInsensitiveName() {
        return this.caseInsensitiveName;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean isEmpty() {
        return this.encodedParametersBuilder.isEmpty();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public Set<String> names() {
        Set<String> setNames = this.encodedParametersBuilder.names();
        ArrayList arrayList = new ArrayList(j10.m6215t0(setNames, 10));
        Iterator<T> it = setNames.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.decodeURLQueryComponent$default((String) it.next(), 0, 0, false, null, 15, null));
        }
        return h10.m4391g1(arrayList);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean remove(String str, String str2) {
        str.getClass();
        str2.getClass();
        return this.encodedParametersBuilder.remove(CodecsKt.encodeURLParameter$default(str, false, 1, null), CodecsKt.encodeURLParameterValue(str2));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void removeKeysWithNoEntries() {
        this.encodedParametersBuilder.removeKeysWithNoEntries();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void set(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.encodedParametersBuilder.set(CodecsKt.encodeURLParameter$default(str, false, 1, null), CodecsKt.encodeURLParameterValue(str2));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean contains(String str) {
        str.getClass();
        return this.encodedParametersBuilder.contains(CodecsKt.encodeURLParameter$default(str, false, 1, null));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void remove(String str) {
        str.getClass();
        this.encodedParametersBuilder.remove(CodecsKt.encodeURLParameter$default(str, false, 1, null));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendAll(StringValues stringValues) {
        stringValues.getClass();
        UrlDecodedParametersBuilderKt.appendAllEncoded(this.encodedParametersBuilder, stringValues);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendMissing(StringValues stringValues) {
        stringValues.getClass();
        this.encodedParametersBuilder.appendMissing(UrlDecodedParametersBuilderKt.encodeParameters(stringValues).build());
    }
}
