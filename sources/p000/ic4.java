package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ic4 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final String f7129a;

    /* JADX INFO: renamed from: b */
    public String f7130b;

    /* JADX INFO: renamed from: c */
    public final String f7131c;

    /* JADX INFO: renamed from: d */
    public int f7132d = 0;

    public ic4(String str, String str2, String str3) {
        this.f7130b = str;
        this.f7131c = str2;
        this.f7129a = str3;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ic4 clone() {
        try {
            return (ic4) super.clone();
        } catch (CloneNotSupportedException e) {
            qg1.m9205m(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4899c(int i) {
        return (this.f7132d & i) != 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4900d() {
        return (this.f7132d & 2) != 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4901e() {
        int i = this.f7132d;
        return ((i & 16) == 0 && (i & 2) == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic4)) {
            return false;
        }
        ic4 ic4Var = (ic4) obj;
        return Objects.equals(this.f7130b, ic4Var.f7130b) && Objects.equals(this.f7129a, ic4Var.f7129a) && Objects.equals(this.f7131c, ic4Var.f7131c) && this.f7132d == ic4Var.f7132d;
    }

    /* JADX INFO: renamed from: f */
    public final void m4902f(int i) {
        this.f7132d = i | this.f7132d | 1;
    }

    /* JADX INFO: renamed from: g */
    public final yi4 m4903g() {
        if (m4899c(128)) {
            return yi4.f19745c;
        }
        if (m4899c(256)) {
            return yi4.f19749e;
        }
        return null;
    }

    public final int hashCode() {
        return Objects.hash(this.f7130b, this.f7129a);
    }

    public final String toString() {
        return this.f7130b;
    }
}
