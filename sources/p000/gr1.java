package p000;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gr1 extends ir1 {

    /* JADX INFO: renamed from: c */
    public final transient ir1 f6091c;

    public gr1(ir1 ir1Var) {
        this.f6091c = ir1Var;
    }

    @Override // p000.ir1, p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f6091c.contains(obj);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return this.f6091c.mo425f();
    }

    @Override // java.util.List
    public final Object get(int i) {
        ir1 ir1Var = this.f6091c;
        jd1.m6446r(i, ir1Var.size());
        return ir1Var.get((ir1Var.size() - 1) - i);
    }

    @Override // p000.ir1, java.util.List
    public final int indexOf(Object obj) {
        ir1 ir1Var = this.f6091c;
        int iLastIndexOf = ir1Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (ir1Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p000.ir1, p000.br1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000.ir1, java.util.List
    public final int lastIndexOf(Object obj) {
        ir1 ir1Var = this.f6091c;
        int iIndexOf = ir1Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (ir1Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // p000.ir1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p000.ir1
    /* JADX INFO: renamed from: s */
    public final ir1 mo4270s() {
        return this.f6091c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6091c.size();
    }

    @Override // p000.ir1, java.util.List
    /* JADX INFO: renamed from: u */
    public final ir1 subList(int i, int i2) {
        ir1 ir1Var = this.f6091c;
        jd1.m6451w(i, i2, ir1Var.size());
        return ir1Var.subList(ir1Var.size() - i2, ir1Var.size() - i).mo4270s();
    }

    @Override // p000.ir1, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
