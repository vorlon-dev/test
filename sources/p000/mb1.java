package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mb1 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10458a;

    /* JADX INFO: renamed from: b */
    public int f10459b;

    /* JADX INFO: renamed from: c */
    public Object f10460c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ qw3 f10461d;

    public mb1(f84 f84Var) {
        this.f10458a = 1;
        this.f10461d = f84Var;
        this.f10460c = f84Var.f4884a.iterator();
    }

    /* JADX INFO: renamed from: a */
    public void m7448a() {
        Object objInvoke;
        int i = this.f10459b;
        tz0 tz0Var = (tz0) this.f10461d;
        if (i == -2) {
            objInvoke = ((l91) tz0Var.f16630b).invoke();
        } else {
            n91 n91Var = tz0Var.f16631c;
            Object obj = this.f10460c;
            obj.getClass();
            objInvoke = n91Var.invoke(obj);
        }
        this.f10460c = objInvoke;
        this.f10459b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10458a) {
            case 0:
                if (this.f10459b < 0) {
                    m7448a();
                }
                return this.f10459b == 1;
            default:
                f84 f84Var = (f84) this.f10461d;
                Iterator it = (Iterator) this.f10460c;
                while (this.f10459b < f84Var.f4885b && it.hasNext()) {
                    it.next();
                    this.f10459b++;
                }
                return this.f10459b < f84Var.f4886c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f10458a) {
            case 0:
                if (this.f10459b < 0) {
                    m7448a();
                }
                if (this.f10459b == 0) {
                    qg1.m9207o();
                    return null;
                }
                Object obj = this.f10460c;
                obj.getClass();
                this.f10459b = -1;
                return obj;
            default:
                f84 f84Var = (f84) this.f10461d;
                Iterator it = (Iterator) this.f10460c;
                while (this.f10459b < f84Var.f4885b && it.hasNext()) {
                    it.next();
                    this.f10459b++;
                }
                int i = this.f10459b;
                if (i < f84Var.f4886c) {
                    this.f10459b = i + 1;
                    return it.next();
                }
                qg1.m9207o();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f10458a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public mb1(tz0 tz0Var) {
        this.f10458a = 0;
        this.f10461d = tz0Var;
        this.f10459b = -2;
    }
}
