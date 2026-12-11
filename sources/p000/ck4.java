package p000;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.core.Transaction;
import com.google.firebase.firestore.core.TransactionRunner;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ck4 implements OnCompleteListener, ab4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2324b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2325c;

    public /* synthetic */ ck4(int i, Object obj, Object obj2) {
        this.f2323a = i;
        this.f2324b = obj;
        this.f2325c = obj2;
    }

    @Override // p000.ab4
    /* JADX INFO: renamed from: a */
    public Object mo311a() {
        int i = this.f2323a;
        Object obj = this.f2325c;
        C2527ml c2527ml = (C2527ml) this.f2324b;
        switch (i) {
            case 2:
                Iterable iterable = (Iterable) obj;
                gs3 gs3Var = (gs3) c2527ml.f10675f;
                gs3Var.getClass();
                if (iterable.iterator().hasNext()) {
                    gs3Var.m4304b().compileStatement("DELETE FROM events WHERE _id in ".concat(gs3.m4300Q(iterable))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((gs3) c2527ml.f10679y).m4307z(((Integer) entry.getValue()).intValue(), wb2.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i = this.f2323a;
        Object obj = this.f2325c;
        TransactionRunner transactionRunner = (TransactionRunner) this.f2324b;
        switch (i) {
            case 0:
                transactionRunner.lambda$runWithBackoff$0((Task) obj, task);
                break;
            default:
                transactionRunner.lambda$runWithBackoff$1((Transaction) obj, task);
                break;
        }
    }
}
