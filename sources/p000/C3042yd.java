package p000;

import com.google.firebase.firestore.pipeline.evaluation.ArrayKt;
import java.util.Comparator;

/* JADX INFO: renamed from: yd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3042yd implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19593a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ba1 f19594b;

    public /* synthetic */ C3042yd(ba1 ba1Var, int i) {
        this.f19593a = i;
        this.f19594b = ba1Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f19593a;
        C2996xd c2996xd = (C2996xd) this.f19594b;
        switch (i) {
            case 0:
                return ArrayKt.evaluateArrayMinimumN$lambda$22$lambda$21$lambda$20(c2996xd, obj, obj2);
            default:
                return ArrayKt.evaluateArrayMaximumN$lambda$26$lambda$25$lambda$24(c2996xd, obj, obj2);
        }
    }
}
