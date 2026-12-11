package io.ktor.http.parsing;

import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class GrammarBuilderKt {
    public static final Grammar grammar(n91 n91Var) {
        n91Var.getClass();
        GrammarBuilder grammarBuilder = new GrammarBuilder();
        n91Var.invoke(grammarBuilder);
        return grammarBuilder.build();
    }
}
