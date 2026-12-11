package p000;

import android.content.Context;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yi0 implements h50 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19698a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mj3 f19699b;

    public /* synthetic */ yi0(mj3 mj3Var, int i) {
        this.f19698a = i;
        this.f19699b = mj3Var;
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public final Object mo146p(mj4 mj4Var) {
        int i = this.f19698a;
        mj3 mj3Var = this.f19699b;
        switch (i) {
            case 0:
                return new aj0((Context) mj4Var.get(Context.class), ((C0618a) mj4Var.get(C0618a.class)).m2203g(), mj4Var.mo3311d(mj3.m7512a(jg1.class)), mj4Var.mo3312e(jk0.class), (Executor) mj4Var.mo3310c(mj3Var));
            default:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(mj3Var, mj4Var);
        }
    }
}
