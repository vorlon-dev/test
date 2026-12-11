package io.ktor.http.cio;

import io.ktor.http.Headers;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.C1400et;
import p000.C2465le;
import p000.C2771s;
import p000.ba1;
import p000.h42;
import p000.i15;
import p000.i62;
import p000.jd1;
import p000.n91;
import p000.pr0;
import p000.qw3;
import p000.tw3;
import p000.tx3;
import p000.tz0;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CIOHeaders implements Headers {
    private final HttpHeadersMap headers;
    private final w52 names$delegate;

    public CIOHeaders(HttpHeadersMap httpHeadersMap) {
        httpHeadersMap.getClass();
        this.headers = httpHeadersMap;
        this.names$delegate = tx3.m10190r(i62.f6986b, new C2465le(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Entry entries$lambda$4(CIOHeaders cIOHeaders, int i) {
        return cIOHeaders.new Entry(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getAll$lambda$2(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.toString();
    }

    private final Set<String> getNames() {
        return (Set) this.names$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedHashSet names_delegate$lambda$1(CIOHeaders cIOHeaders) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(cIOHeaders.headers.getSize());
        Iterator it = cIOHeaders.headers.offsets().iterator();
        while (it.hasNext()) {
            linkedHashSet.add(cIOHeaders.headers.nameAtOffset(((Number) it.next()).intValue()).toString());
        }
        return linkedHashSet;
    }

    @Override // io.ktor.util.StringValues
    public boolean contains(String str) {
        return Headers.DefaultImpls.contains(this, str);
    }

    @Override // io.ktor.util.StringValues
    public Set<Map.Entry<String, List<String>>> entries() {
        tz0 tz0VarM10161T = tw3.m10161T(this.headers.offsets(), new C2771s(this, 1));
        n91 n91Var = tz0VarM10161T.f16631c;
        Iterator it = ((qw3) tz0VarM10161T.f16630b).iterator();
        if (!it.hasNext()) {
            return pr0.f13592a;
        }
        Object objInvoke = n91Var.invoke(it.next());
        if (!it.hasNext()) {
            return i15.m4788t(objInvoke);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(objInvoke);
        while (it.hasNext()) {
            linkedHashSet.add(n91Var.invoke(it.next()));
        }
        return linkedHashSet;
    }

    @Override // io.ktor.util.StringValues
    public void forEach(ba1 ba1Var) {
        Headers.DefaultImpls.forEach(this, ba1Var);
    }

    @Override // io.ktor.util.StringValues
    public String get(String str) {
        str.getClass();
        CharSequence charSequence = this.headers.get(str);
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // io.ktor.util.StringValues
    public List<String> getAll(String str) {
        str.getClass();
        List<String> listM10162U = tw3.m10162U(tw3.m10161T(this.headers.getAll(str), new C1400et(25)));
        if (listM10162U.isEmpty()) {
            return null;
        }
        return listM10162U;
    }

    @Override // io.ktor.util.StringValues
    public boolean getCaseInsensitiveName() {
        return true;
    }

    @Override // io.ktor.util.StringValues
    public boolean isEmpty() {
        return this.headers.getSize() == 0;
    }

    @Override // io.ktor.util.StringValues
    public Set<String> names() {
        return getNames();
    }

    @Override // io.ktor.util.StringValues
    public boolean contains(String str, String str2) {
        return Headers.DefaultImpls.contains(this, str, str2);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class Entry implements Map.Entry<String, List<? extends String>>, h42 {
        private final int offset;

        public Entry(int i) {
            this.offset = i;
        }

        @Override // java.util.Map.Entry
        public String getKey() {
            return CIOHeaders.this.headers.nameAtOffset(this.offset).toString();
        }

        @Override // java.util.Map.Entry
        public List<? extends String> getValue() {
            return jd1.m6413S(CIOHeaders.this.headers.valueAtOffset(this.offset).toString());
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ List<? extends String> setValue(List<? extends String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: setValue, reason: avoid collision after fix types in other method */
        public List<String> setValue2(List<String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
