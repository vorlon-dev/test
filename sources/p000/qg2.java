package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qg2 extends sg2 implements Iterator, h42 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f14140e;

    public qg2(tg2 tg2Var, int i) {
        this.f14140e = i;
        tg2Var.getClass();
        this.f15436d = tg2Var;
        this.f15434b = -1;
        this.f15435c = tg2Var.f16100w;
        m9838e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f14140e) {
            case 0:
                m9837b();
                int i = this.f15433a;
                tg2 tg2Var = (tg2) this.f15436d;
                if (i >= tg2Var.f16098f) {
                    qg1.m9207o();
                    return null;
                }
                this.f15433a = i + 1;
                this.f15434b = i;
                rg2 rg2Var = new rg2(tg2Var, i);
                m9838e();
                return rg2Var;
            case 1:
                m9837b();
                int i2 = this.f15433a;
                tg2 tg2Var2 = (tg2) this.f15436d;
                if (i2 >= tg2Var2.f16098f) {
                    qg1.m9207o();
                    return null;
                }
                this.f15433a = i2 + 1;
                this.f15434b = i2;
                Object obj = tg2Var2.f16093a[i2];
                m9838e();
                return obj;
            default:
                m9837b();
                int i3 = this.f15433a;
                tg2 tg2Var3 = (tg2) this.f15436d;
                if (i3 >= tg2Var3.f16098f) {
                    qg1.m9207o();
                    return null;
                }
                this.f15433a = i3 + 1;
                this.f15434b = i3;
                Object[] objArr = tg2Var3.f16094b;
                objArr.getClass();
                Object obj2 = objArr[this.f15434b];
                m9838e();
                return obj2;
        }
    }
}
