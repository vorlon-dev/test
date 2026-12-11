package io.ktor.http.parsing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.C2465le;
import p000.i10;
import p000.l91;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ParserDslKt {
    public static final Grammar anyOf(String str) {
        str.getClass();
        return new AnyOfGrammar(str);
    }

    public static final Grammar atLeastOne(Grammar grammar) {
        grammar.getClass();
        return new AtLeastOne(grammar);
    }

    public static final <T extends ComplexGrammar> List<Grammar> flatten(List<? extends Grammar> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        nz1.m7895K();
        throw null;
    }

    public static final Grammar many(Grammar grammar) {
        grammar.getClass();
        return new ManyGrammar(grammar);
    }

    public static final Grammar maybe(String str) {
        str.getClass();
        return new MaybeGrammar(new StringGrammar(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Grammar maybe$lambda$0(n91 n91Var) {
        GrammarBuilder grammarBuilder = new GrammarBuilder();
        n91Var.invoke(grammarBuilder);
        return maybe(grammarBuilder.build());
    }

    public static final Grammar named(Grammar grammar, String str) {
        grammar.getClass();
        str.getClass();
        return new NamedGrammar(str, grammar);
    }

    /* JADX INFO: renamed from: or */
    public static final Grammar m5665or(Grammar grammar, Grammar grammar2) {
        grammar.getClass();
        grammar2.getClass();
        return new OrGrammar(i10.m4763p0(grammar, grammar2));
    }

    public static final Grammar then(Grammar grammar, Grammar grammar2) {
        grammar.getClass();
        grammar2.getClass();
        return new SequenceGrammar(i10.m4763p0(grammar, grammar2));
    }

    /* JADX INFO: renamed from: to */
    public static final Grammar m5668to(char c, char c2) {
        return new RangeGrammar(c, c2);
    }

    public static final Grammar maybe(Grammar grammar) {
        grammar.getClass();
        return new MaybeGrammar(grammar);
    }

    public static final l91 maybe(n91 n91Var) {
        n91Var.getClass();
        return new C2465le(n91Var, 12);
    }

    /* JADX INFO: renamed from: or */
    public static final Grammar m5666or(Grammar grammar, String str) {
        grammar.getClass();
        str.getClass();
        return m5665or(grammar, new StringGrammar(str));
    }

    public static final Grammar then(String str, Grammar grammar) {
        str.getClass();
        grammar.getClass();
        return then(new StringGrammar(str), grammar);
    }

    /* JADX INFO: renamed from: or */
    public static final Grammar m5667or(String str, Grammar grammar) {
        str.getClass();
        grammar.getClass();
        return m5665or(new StringGrammar(str), grammar);
    }

    public static final Grammar then(Grammar grammar, String str) {
        grammar.getClass();
        str.getClass();
        return then(grammar, new StringGrammar(str));
    }
}
