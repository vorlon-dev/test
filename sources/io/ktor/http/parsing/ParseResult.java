package io.ktor.http.parsing;

import java.util.List;
import java.util.Map;
import p000.h10;
import p000.mr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ParseResult {
    private final Map<String, List<String>> mapping;

    /* JADX WARN: Multi-variable type inference failed */
    public ParseResult(Map<String, ? extends List<String>> map) {
        map.getClass();
        this.mapping = map;
    }

    public final boolean contains(String str) {
        str.getClass();
        return this.mapping.containsKey(str);
    }

    public final String get(String str) {
        str.getClass();
        List<String> list = this.mapping.get(str);
        if (list != null) {
            return (String) h10.m4362D0(list);
        }
        return null;
    }

    public final List<String> getAll(String str) {
        str.getClass();
        List<String> list = this.mapping.get(str);
        return list == null ? mr0.f10746a : list;
    }
}
