package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wr5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final ll5 f18516a;

    public wr5(ll5 ll5Var) {
        this.f18516a = ll5Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f18516a != ll5.f10050B;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof wr5) && ((wr5) obj).f18516a == this.f18516a;
    }

    public final int hashCode() {
        return Objects.hash(wr5.class, this.f18516a);
    }

    public final String toString() {
        return n32.m7633i("XChaCha20Poly1305 Parameters (variant: ", String.valueOf(this.f18516a), ")");
    }
}
