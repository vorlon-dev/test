package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yb4 {
    public static final xb4 Companion = new xb4();

    /* JADX INFO: renamed from: a */
    public final String f19569a;

    /* JADX INFO: renamed from: b */
    public final boolean f19570b;

    /* JADX INFO: renamed from: c */
    public final List f19571c;

    /* JADX INFO: renamed from: d */
    public final List f19572d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public yb4(String str, boolean z, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f19569a = str;
        this.f19570b = z;
        this.f19571c = list;
        this.f19572d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.f19572d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yb4) {
            yb4 yb4Var = (yb4) obj;
            String str = yb4Var.f19569a;
            if (this.f19570b == yb4Var.f19570b && nz1.m7903b(this.f19571c, yb4Var.f19571c) && nz1.m7903b(this.f19572d, yb4Var.f19572d)) {
                String str2 = this.f19569a;
                return v74.m10604R0(str2, "index_", false) ? v74.m10604R0(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f19569a;
        return this.f19572d.hashCode() + n32.m7627c(this.f19571c, (((v74.m10604R0(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f19570b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        return "Index{name='" + this.f19569a + "', unique=" + this.f19570b + ", columns=" + this.f19571c + ", orders=" + this.f19572d + "'}";
    }
}
