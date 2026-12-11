package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i06 {

    /* JADX INFO: renamed from: a */
    public final String f6899a;

    /* JADX INFO: renamed from: b */
    public final String f6900b;

    /* JADX INFO: renamed from: c */
    public final boolean f6901c;

    public i06(String str, boolean z) {
        lh0.m7225h(str);
        this.f6899a = str;
        lh0.m7225h("com.google.android.gms");
        this.f6900b = "com.google.android.gms";
        this.f6901c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i06)) {
            return false;
        }
        i06 i06Var = (i06) obj;
        return im4.m4992k(this.f6899a, i06Var.f6899a) && im4.m4992k(this.f6900b, i06Var.f6900b) && im4.m4992k(null, null) && this.f6901c == i06Var.f6901c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6899a, this.f6900b, null, 4225, Boolean.valueOf(this.f6901c)});
    }

    public final String toString() {
        String str = this.f6899a;
        if (str != null) {
            return str;
        }
        lh0.m7228k(null);
        throw null;
    }
}
