package p000;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hr1 extends ir1 {

    /* JADX INFO: renamed from: c */
    public final transient int f6754c;

    /* JADX INFO: renamed from: d */
    public final transient int f6755d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ir1 f6756e;

    public hr1(ir1 ir1Var, int i, int i2) {
        this.f6756e = ir1Var;
        this.f6754c = i;
        this.f6755d = i2;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: c */
    public final Object[] mo1580c() {
        return this.f6756e.mo1580c();
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: d */
    public final int mo1581d() {
        return this.f6756e.mo1582e() + this.f6754c + this.f6755d;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: e */
    public final int mo1582e() {
        return this.f6756e.mo1582e() + this.f6754c;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jd1.m6446r(i, this.f6755d);
        return this.f6756e.get(i + this.f6754c);
    }

    @Override // p000.ir1, p000.br1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000.ir1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6755d;
    }

    @Override // p000.ir1, java.util.List
    /* JADX INFO: renamed from: u */
    public final ir1 subList(int i, int i2) {
        jd1.m6451w(i, i2, this.f6755d);
        int i3 = this.f6754c;
        return this.f6756e.subList(i + i3, i2 + i3);
    }

    @Override // p000.ir1, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
