package p000;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sy0 {

    /* JADX INFO: renamed from: a */
    public final File f15749a;

    /* JADX INFO: renamed from: b */
    public final List f15750b;

    public sy0(File file, List list) {
        this.f15749a = file;
        this.f15750b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy0)) {
            return false;
        }
        sy0 sy0Var = (sy0) obj;
        return this.f15749a.equals(sy0Var.f15749a) && this.f15750b.equals(sy0Var.f15750b);
    }

    public final int hashCode() {
        return this.f15750b.hashCode() + (this.f15749a.hashCode() * 31);
    }

    public final String toString() {
        return "FilePathComponents(root=" + this.f15749a + ", segments=" + this.f15750b + ')';
    }
}
