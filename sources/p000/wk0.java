package p000;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wk0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18417a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ag2 f18418b;

    public /* synthetic */ wk0(ag2 ag2Var, int i) {
        this.f18417a = i;
        this.f18418b = ag2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f18417a;
        ag2 ag2Var = this.f18418b;
        switch (i) {
            case 0:
                ag2Var.f288f.halfClose();
                break;
            default:
                bg2 bg2Var = ag2Var.f296n;
                bg2 bg2Var2 = ag2Var.f296n;
                LinkedHashSet linkedHashSet = bg2Var.f1519d.f4319B;
                if (linkedHashSet != null) {
                    linkedHashSet.remove(ag2Var);
                    if (bg2Var2.f1519d.f4319B.isEmpty()) {
                        eg2 eg2Var = bg2Var2.f1519d;
                        eg2Var.f4343Z.m11322j(eg2Var.f4320C, false);
                        eg2 eg2Var2 = bg2Var2.f1519d;
                        eg2Var2.f4319B = null;
                        if (eg2Var2.f4324G.get()) {
                            bg2Var2.f1519d.f4323F.m1700q(eg2.f4313g0);
                        }
                    }
                }
                break;
        }
    }
}
