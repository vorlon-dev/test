package p000;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g81 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f5681a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f5682b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5683c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f5684d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ i81 f5685e;

    public g81(i81 i81Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f5685e = i81Var;
        this.f5681a = obj;
        this.f5682b = arrayList;
        this.f5683c = obj2;
        this.f5684d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        i81 i81Var = this.f5685e;
        Object obj = this.f5681a;
        if (obj != null) {
            i81Var.m4855u(obj, this.f5682b, null);
        }
        Object obj2 = this.f5683c;
        if (obj2 != null) {
            i81Var.m4855u(obj2, this.f5684d, null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }
}
