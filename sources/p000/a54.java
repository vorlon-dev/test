package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a54 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0450ay f95a;

    /* JADX INFO: renamed from: b */
    public final boolean f96b;

    /* JADX INFO: renamed from: c */
    public final kl5 f97c;

    /* JADX INFO: renamed from: d */
    public final int f98d;

    public a54(kl5 kl5Var, boolean z, AbstractC0450ay abstractC0450ay, int i) {
        this.f97c = kl5Var;
        this.f96b = z;
        this.f95a = abstractC0450ay;
        this.f98d = i;
    }

    /* JADX INFO: renamed from: a */
    public static a54 m173a(char c) {
        return new a54(new kl5(new C2936vx(c, 0), 24), false, C2812sx.f15735f, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public final List m174b(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itM6876v = this.f97c.m6876v(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            y44 y44Var = (y44) itM6876v;
            if (!y44Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) y44Var.next());
        }
    }
}
