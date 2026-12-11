package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o52 implements ma1, Serializable {
    private final int arity;

    public o52(int i) {
        this.arity = i;
    }

    @Override // p000.ma1
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        fm3.f5138a.getClass();
        return gm3.m4235a(this);
    }
}
