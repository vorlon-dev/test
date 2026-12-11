package io.ktor.http;

import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StringLexer {
    private int index;
    private final String source;

    public StringLexer(String str) {
        str.getClass();
        this.source = str;
    }

    public final boolean accept(n91 n91Var) {
        n91Var.getClass();
        boolean zTest = test(n91Var);
        if (zTest) {
            this.index++;
        }
        return zTest;
    }

    public final boolean acceptWhile(n91 n91Var) {
        n91Var.getClass();
        if (!test(n91Var)) {
            return false;
        }
        while (test(n91Var)) {
            this.index++;
        }
        return true;
    }

    public final String capture(n91 n91Var) {
        n91Var.getClass();
        int index = getIndex();
        n91Var.invoke(this);
        return getSource().substring(index, getIndex());
    }

    public final boolean getHasRemaining() {
        return this.index < this.source.length();
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getSource() {
        return this.source;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final boolean test(n91 n91Var) {
        n91Var.getClass();
        return this.index < this.source.length() && ((Boolean) n91Var.invoke(Character.valueOf(this.source.charAt(this.index)))).booleanValue();
    }
}
