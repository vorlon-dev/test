package io.ktor.http.parsing;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RangeGrammar extends Grammar {
    private final char from;

    /* JADX INFO: renamed from: to */
    private final char f7425to;

    public RangeGrammar(char c, char c2) {
        super(null);
        this.from = c;
        this.f7425to = c2;
    }

    public final char getFrom() {
        return this.from;
    }

    public final char getTo() {
        return this.f7425to;
    }
}
