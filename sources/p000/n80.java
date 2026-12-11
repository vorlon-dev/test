package p000;

import com.music.innertube.models.Context$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class n80 {
    public static final Context$Companion Companion = new Context$Companion();

    /* JADX INFO: renamed from: a */
    public final c80 f11020a;

    /* JADX INFO: renamed from: b */
    public final i80 f11021b;

    /* JADX INFO: renamed from: c */
    public final f80 f11022c;

    /* JADX INFO: renamed from: d */
    public final k80 f11023d;

    public /* synthetic */ n80(int i, c80 c80Var, i80 i80Var, f80 f80Var, k80 k80Var) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, a80.INSTANCE.getDescriptor());
            throw null;
        }
        this.f11020a = c80Var;
        if ((i & 2) == 0) {
            this.f11021b = null;
        } else {
            this.f11021b = i80Var;
        }
        if ((i & 4) == 0) {
            this.f11022c = new f80();
        } else {
            this.f11022c = f80Var;
        }
        if ((i & 8) == 0) {
            this.f11023d = new k80(3);
        } else {
            this.f11023d = k80Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n80)) {
            return false;
        }
        n80 n80Var = (n80) obj;
        return nz1.m7903b(this.f11020a, n80Var.f11020a) && nz1.m7903b(this.f11021b, n80Var.f11021b) && nz1.m7903b(this.f11022c, n80Var.f11022c) && nz1.m7903b(this.f11023d, n80Var.f11023d);
    }

    public final int hashCode() {
        int iHashCode = this.f11020a.hashCode() * 31;
        i80 i80Var = this.f11021b;
        return this.f11023d.hashCode() + ((this.f11022c.hashCode() + ((iHashCode + (i80Var == null ? 0 : i80Var.f7038a.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "Context(client=" + this.f11020a + ", thirdParty=" + this.f11021b + ", request=" + this.f11022c + ", user=" + this.f11023d + ")";
    }

    public n80(c80 c80Var, i80 i80Var, f80 f80Var, k80 k80Var) {
        c80Var.getClass();
        f80Var.getClass();
        k80Var.getClass();
        this.f11020a = c80Var;
        this.f11021b = i80Var;
        this.f11022c = f80Var;
        this.f11023d = k80Var;
    }
}
