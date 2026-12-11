package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s75 {

    /* JADX INFO: renamed from: b */
    public static final h15 f15237b = new h15(3);

    /* JADX INFO: renamed from: c */
    public static final s75 f15238c;

    /* JADX INFO: renamed from: a */
    public final p75 f15239a;

    static {
        List list = Collections.EMPTY_LIST;
        f15238c = new s75(new p75());
    }

    public s75(p75 p75Var) {
        this.f15239a = p75Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s75) && ((s75) obj).f15239a.equals(this.f15239a);
    }

    public final int hashCode() {
        return ~this.f15239a.hashCode();
    }

    public final String toString() {
        return this.f15239a.toString();
    }
}
