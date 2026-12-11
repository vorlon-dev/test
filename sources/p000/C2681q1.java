package p000;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: q1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2681q1 extends C1553i1 implements ListIterator {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2726r1 f13798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2681q1(C2726r1 c2726r1, int i) {
        super(c2726r1, ((List) c2726r1.f14510b).listIterator(i));
        this.f13798e = c2726r1;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C2726r1 c2726r1 = this.f13798e;
        boolean zIsEmpty = c2726r1.isEmpty();
        m9019b().add(obj);
        c2726r1.f14514f.f4725f++;
        if (zIsEmpty) {
            c2726r1.m9435a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final ListIterator m9019b() {
        m4761a();
        return (ListIterator) this.f6903b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m9019b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m9019b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return m9019b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m9019b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m9019b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2681q1(C2726r1 c2726r1) {
        super(c2726r1);
        this.f13798e = c2726r1;
    }
}
