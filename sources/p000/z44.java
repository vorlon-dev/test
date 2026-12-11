package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z44 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20299a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20300b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20301c;

    public z44(o46 o46Var, List list, List list2) {
        this.f20300b = list;
        this.f20301c = list2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.f20299a;
        Object obj = this.f20301c;
        Object obj2 = this.f20300b;
        switch (i) {
            case 0:
                a54 a54Var = (a54) obj;
                return a54Var.f97c.m6876v(a54Var, (String) obj2);
            default:
                return new n85(((List) obj2).iterator(), ((List) obj).iterator());
        }
    }

    public String toString() {
        switch (this.f20299a) {
            case 0:
                d22 d22Var = new d22(", ");
                StringBuilder sb = new StringBuilder();
                sb.append('[');
                d22Var.m2860a(sb, iterator());
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public z44(a54 a54Var, String str) {
        this.f20300b = str;
        this.f20301c = a54Var;
    }
}
