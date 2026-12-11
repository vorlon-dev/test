package p000;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y23 implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ n91 f19338a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f19339b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ l91 f19340c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ l91 f19341d;

    public y23(n91 n91Var, n91 n91Var2, l91 l91Var, l91 l91Var2) {
        this.f19338a = n91Var;
        this.f19339b = n91Var2;
        this.f19340c = l91Var;
        this.f19341d = l91Var2;
    }

    public final void onBackCancelled() {
        this.f19341d.invoke();
    }

    public final void onBackInvoked() {
        this.f19340c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.f19339b.invoke(new C2751rm(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.f19338a.invoke(new C2751rm(backEvent));
    }
}
