package p000;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sg2 {

    /* JADX INFO: renamed from: a */
    public int f15433a;

    /* JADX INFO: renamed from: b */
    public int f15434b;

    /* JADX INFO: renamed from: c */
    public int f15435c;

    /* JADX INFO: renamed from: d */
    public Object f15436d;

    public sg2() {
        if (sl4.f15541b == null) {
            sl4.f15541b = new sl4(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m9836a(int i) {
        if (i < this.f15435c) {
            return ((ByteBuffer) this.f15436d).getShort(this.f15434b + i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public void m9837b() {
        if (((tg2) this.f15436d).f16100w != this.f15435c) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo9634c(View view);

    /* JADX INFO: renamed from: d */
    public abstract void mo9635d(View view, Object obj);

    /* JADX INFO: renamed from: e */
    public void m9838e() {
        while (true) {
            int i = this.f15433a;
            tg2 tg2Var = (tg2) this.f15436d;
            if (i >= tg2Var.f16098f || tg2Var.f16095c[i] >= 0) {
                return;
            } else {
                this.f15433a = i + 1;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m9839f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f15434b) {
            mo9635d(view, obj);
            return;
        }
        C2858u2 c2858u2 = null;
        if (Build.VERSION.SDK_INT >= this.f15434b) {
            tag = mo9634c(view);
        } else {
            tag = view.getTag(this.f15433a);
            if (!((Class) this.f15436d).isInstance(tag)) {
                tag = null;
            }
        }
        if (mo9636g(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateM2771d = cs4.m2771d(view);
            if (accessibilityDelegateM2771d != null) {
                c2858u2 = accessibilityDelegateM2771d instanceof C2819t2 ? ((C2819t2) accessibilityDelegateM2771d).f15805a : new C2858u2(accessibilityDelegateM2771d);
            }
            if (c2858u2 == null) {
                c2858u2 = new C2858u2();
            }
            cs4.m2776i(view, c2858u2);
            view.setTag(this.f15433a, obj);
            cs4.m2773f(view, this.f15435c);
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo9636g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f15433a < ((tg2) this.f15436d).f16098f;
    }

    public void remove() {
        tg2 tg2Var = (tg2) this.f15436d;
        m9837b();
        if (this.f15434b == -1) {
            C0522cg.m1953m("Call next() before removing element from the iterator.");
            return;
        }
        tg2Var.m10026c();
        tg2Var.m10034k(this.f15434b);
        this.f15434b = -1;
        this.f15435c = tg2Var.f16100w;
    }
}
