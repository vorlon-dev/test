package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vl0 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public int f17745a = -1;

    /* JADX INFO: renamed from: b */
    public int f17746b;

    /* JADX INFO: renamed from: c */
    public int f17747c;

    /* JADX INFO: renamed from: d */
    public ey1 f17748d;

    /* JADX INFO: renamed from: e */
    public int f17749e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ wl0 f17750f;

    public vl0(wl0 wl0Var) {
        this.f17750f = wl0Var;
        int iM10942f = w95.m10942f(0, 0, wl0Var.f18435a.length());
        this.f17746b = iM10942f;
        this.f17747c = iM10942f;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX INFO: renamed from: a */
    public final void m10695a() {
        c93 c93Var;
        wl0 wl0Var = this.f17750f;
        CharSequence charSequence = wl0Var.f18435a;
        int i = this.f17747c;
        if (i < 0) {
            this.f17745a = 0;
            this.f17748d = null;
            return;
        }
        int i2 = wl0Var.f18436b;
        if (i2 > 0) {
            int i3 = this.f17749e + 1;
            this.f17749e = i3;
            if (i3 >= i2) {
                this.f17748d = new ey1(this.f17746b, o74.m7980a1(charSequence), 1);
                this.f17747c = -1;
            } else if (i > charSequence.length() && (c93Var = (c93) wl0Var.f18437c.invoke(charSequence, Integer.valueOf(this.f17747c))) != null) {
                int iIntValue = ((Number) c93Var.f2126a).intValue();
                int iIntValue2 = ((Number) c93Var.f2127b).intValue();
                this.f17748d = w95.m10964z(this.f17746b, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.f17746b = i4;
                this.f17747c = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f17748d = new ey1(this.f17746b, o74.m7980a1(charSequence), 1);
                this.f17747c = -1;
            }
        } else if (i > charSequence.length()) {
            this.f17748d = new ey1(this.f17746b, o74.m7980a1(charSequence), 1);
            this.f17747c = -1;
        } else {
            int iIntValue3 = ((Number) c93Var.f2126a).intValue();
            int iIntValue4 = ((Number) c93Var.f2127b).intValue();
            this.f17748d = w95.m10964z(this.f17746b, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.f17746b = i5;
            this.f17747c = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f17745a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f17745a == -1) {
            m10695a();
        }
        return this.f17745a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f17745a == -1) {
            m10695a();
        }
        if (this.f17745a == 0) {
            qg1.m9207o();
            return null;
        }
        ey1 ey1Var = this.f17748d;
        ey1Var.getClass();
        this.f17748d = null;
        this.f17745a = -1;
        return ey1Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
