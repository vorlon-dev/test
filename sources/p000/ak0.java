package p000;

import android.transition.Transition;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ak0 extends xj0 {

    /* JADX INFO: renamed from: b */
    public final Object f408b;

    /* JADX INFO: renamed from: c */
    public final boolean f409c;

    /* JADX INFO: renamed from: d */
    public final Object f410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak0(t44 t44Var, boolean z, boolean z2) {
        super(t44Var);
        t61 t61Var = t44Var.f15853c;
        this.f408b = t44Var.f15851a == 2 ? z ? t61Var.getReenterTransition() : t61Var.getEnterTransition() : z ? t61Var.getReturnTransition() : t61Var.getExitTransition();
        this.f409c = t44Var.f15851a == 2 ? z ? t61Var.getAllowReturnTransitionOverlap() : t61Var.getAllowEnterTransitionOverlap() : true;
        this.f410d = z2 ? z ? t61Var.getSharedElementReturnTransition() : t61Var.getSharedElementEnterTransition() : null;
    }

    /* JADX INFO: renamed from: P */
    public final k81 m394P() {
        Object obj = this.f408b;
        k81 k81VarM395Q = m395Q(obj);
        Object obj2 = this.f410d;
        k81 k81VarM395Q2 = m395Q(obj2);
        if (k81VarM395Q == null || k81VarM395Q2 == null || k81VarM395Q == k81VarM395Q2) {
            return k81VarM395Q == null ? k81VarM395Q2 : k81VarM395Q;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((t44) this.f19021a).f15853c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    /* JADX INFO: renamed from: Q */
    public final k81 m395Q(Object obj) {
        if (obj == null) {
            return null;
        }
        i81 i81Var = d81.f3503a;
        if (obj instanceof Transition) {
            return i81Var;
        }
        k81 k81Var = d81.f3504b;
        if (k81Var != null && k81Var.mo4842e(obj)) {
            return k81Var;
        }
        StringBuilder sb = new StringBuilder("Transition ");
        sb.append(obj);
        t61 t61Var = ((t44) this.f19021a).f15853c;
        sb.append(" for fragment ");
        sb.append(t61Var);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(sb.toString());
    }
}
