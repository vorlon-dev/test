package io.ktor.http.parsing.regex;

import io.ktor.http.parsing.ParseResult;
import io.ktor.http.parsing.Parser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import p000.kh2;
import p000.ph2;
import p000.rm3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RegexParser implements Parser {
    private final rm3 expression;
    private final Map<String, List<Integer>> indexes;

    /* JADX WARN: Multi-variable type inference failed */
    public RegexParser(rm3 rm3Var, Map<String, ? extends List<Integer>> map) {
        rm3Var.getClass();
        map.getClass();
        this.expression = rm3Var;
        this.indexes = map;
    }

    @Override // io.ktor.http.parsing.Parser
    public boolean match(String str) {
        str.getClass();
        return this.expression.m9609b(str);
    }

    @Override // io.ktor.http.parsing.Parser
    public ParseResult parse(String str) {
        str.getClass();
        rm3 rm3Var = this.expression;
        rm3Var.getClass();
        Matcher matcher = rm3Var.f14892a.matcher(str);
        matcher.getClass();
        ph2 ph2Var = !matcher.matches() ? null : new ph2(matcher, str);
        if (ph2Var != null) {
            String strGroup = ph2Var.f13441a.group();
            strGroup.getClass();
            if (strGroup.length() == str.length()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, List<Integer>> entry : this.indexes.entrySet()) {
                    String key = entry.getKey();
                    Iterator<T> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        ArrayList arrayList = new ArrayList();
                        kh2 kh2VarM8135b = ph2Var.f13443c.m8135b(iIntValue);
                        if (kh2VarM8135b != null) {
                            arrayList.add(kh2VarM8135b.f9238a);
                        }
                        if (!arrayList.isEmpty()) {
                            linkedHashMap.put(key, arrayList);
                        }
                    }
                }
                return new ParseResult(linkedHashMap);
            }
        }
        return null;
    }
}
