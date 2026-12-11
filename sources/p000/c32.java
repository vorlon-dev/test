package p000;

import kotlinx.serialization.json.AbstractC2429d;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c32 extends AbstractC2429d {

    /* JADX INFO: renamed from: a */
    public final boolean f1992a;

    /* JADX INFO: renamed from: b */
    public final String f1993b;

    public c32(String str, boolean z) {
        str.getClass();
        this.f1992a = z;
        this.f1993b = str.toString();
    }

    @Override // kotlinx.serialization.json.AbstractC2429d
    /* JADX INFO: renamed from: a */
    public final String mo1807a() {
        return this.f1993b;
    }

    @Override // kotlinx.serialization.json.AbstractC2429d
    /* JADX INFO: renamed from: b */
    public final boolean mo1808b() {
        return this.f1992a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c32.class != obj.getClass()) {
            return false;
        }
        c32 c32Var = (c32) obj;
        return this.f1992a == c32Var.f1992a && nz1.m7903b(this.f1993b, c32Var.f1993b);
    }

    public final int hashCode() {
        return this.f1993b.hashCode() + (Boolean.hashCode(this.f1992a) * 31);
    }

    @Override // kotlinx.serialization.json.AbstractC2429d
    public final String toString() {
        boolean z = this.f1992a;
        String str = this.f1993b;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        d74.m2920a(str, sb);
        return sb.toString();
    }
}
