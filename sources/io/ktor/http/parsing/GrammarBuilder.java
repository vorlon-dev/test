package io.ktor.http.parsing;

import java.util.ArrayList;
import java.util.List;
import p000.h10;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class GrammarBuilder {
    private final List<Grammar> grammars = new ArrayList();

    public final Grammar build() {
        int size = this.grammars.size();
        List<Grammar> list = this.grammars;
        return size == 1 ? (Grammar) h10.m4361C0(list) : new SequenceGrammar(list);
    }

    public final GrammarBuilder then(String str) {
        str.getClass();
        this.grammars.add(new StringGrammar(str));
        return this;
    }

    public final void unaryPlus(String str) {
        str.getClass();
        this.grammars.add(new StringGrammar(str));
    }

    public final GrammarBuilder then(Grammar grammar) {
        grammar.getClass();
        this.grammars.add(grammar);
        return this;
    }

    public final void unaryPlus(Grammar grammar) {
        grammar.getClass();
        this.grammars.add(grammar);
    }

    public final void unaryPlus(l91 l91Var) {
        l91Var.getClass();
        this.grammars.add((Grammar) l91Var.invoke());
    }
}
