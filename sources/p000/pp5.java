package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pp5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final qo5 f13584a;

    public pp5(qo5 qo5Var) {
        this.f13584a = qo5Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f13584a != qo5.f14297y;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pp5) && ((pp5) obj).f13584a == this.f13584a;
    }

    public final int hashCode() {
        return Objects.hash(pp5.class, this.f13584a);
    }

    public final String toString() {
        return n32.m7633i("ChaCha20Poly1305 Parameters (variant: ", String.valueOf(this.f13584a), ")");
    }
}
