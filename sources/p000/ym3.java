package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ym3 extends ir1 {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f19838c;

    /* JADX INFO: renamed from: d */
    public final transient int f19839d;

    /* JADX INFO: renamed from: e */
    public final transient int f19840e;

    public ym3(Object[] objArr, int i, int i2) {
        this.f19838c = objArr;
        this.f19839d = i;
        this.f19840e = i2;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jd1.m6446r(i, this.f19840e);
        Object obj = this.f19838c[(i * 2) + this.f19839d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19840e;
    }
}
