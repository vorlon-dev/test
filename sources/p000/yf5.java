package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yf5 extends hd5 {

    /* JADX INFO: renamed from: v */
    public static final yf5 f19651v = new yf5(0, new Object[0]);

    /* JADX INFO: renamed from: e */
    public final transient Object[] f19652e;

    /* JADX INFO: renamed from: f */
    public final transient int f19653f;

    public yf5(int i, Object[] objArr) {
        super(0);
        this.f19652e = objArr;
        this.f19653f = i;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: d */
    public final Object[] mo3595d() {
        return this.f19652e;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: e */
    public final int mo3596e() {
        return 0;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: f */
    public final int mo3597f() {
        return this.f19653f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nz1.m7899O(i, this.f19653f);
        Object obj = this.f19652e[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.hd5, p000.m85
    /* JADX INFO: renamed from: h */
    public final int mo4496h(Object[] objArr) {
        Object[] objArr2 = this.f19652e;
        int i = this.f19653f;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19653f;
    }
}
