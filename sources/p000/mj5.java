package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mj5 extends id5 {

    /* JADX INFO: renamed from: e */
    public final transient Object[] f10658e;

    /* JADX INFO: renamed from: f */
    public final transient int f10659f;

    /* JADX INFO: renamed from: v */
    public final transient int f10660v;

    public mj5(Object[] objArr, int i, int i2) {
        super(1);
        this.f10658e = objArr;
        this.f10659f = i;
        this.f10660v = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oq4.m8588a0(i, this.f10660v);
        Object obj = this.f10658e[(i * 2) + this.f10659f];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10660v;
    }
}
