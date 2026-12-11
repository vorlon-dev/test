package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vb4 {

    /* JADX INFO: renamed from: a */
    public final String f17575a;

    /* JADX INFO: renamed from: b */
    public final String f17576b;

    /* JADX INFO: renamed from: c */
    public final String f17577c;

    /* JADX INFO: renamed from: d */
    public final List f17578d;

    /* JADX INFO: renamed from: e */
    public final List f17579e;

    public vb4(String str, String str2, String str3, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f17575a = str;
        this.f17576b = str2;
        this.f17577c = str3;
        this.f17578d = list;
        this.f17579e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb4)) {
            return false;
        }
        vb4 vb4Var = (vb4) obj;
        if (this.f17575a.equals(vb4Var.f17575a) && this.f17576b.equals(vb4Var.f17576b) && this.f17577c.equals(vb4Var.f17577c) && nz1.m7903b(this.f17578d, vb4Var.f17578d)) {
            return nz1.m7903b(this.f17579e, vb4Var.f17579e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17579e.hashCode() + n32.m7627c(this.f17578d, ba0.m1367f(ba0.m1367f(this.f17575a.hashCode() * 31, 31, this.f17576b), 31, this.f17577c), 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f17575a + "', onDelete='" + this.f17576b + " +', onUpdate='" + this.f17577c + "', columnNames=" + this.f17578d + ", referenceColumnNames=" + this.f17579e + '}';
    }
}
