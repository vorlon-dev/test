package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b50 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1320a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ d50 f1321b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b50(d50 d50Var, int i) {
        super(0);
        this.f1320a = i;
        this.f1321b = d50Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f1320a;
        int i2 = 1;
        d50 d50Var = this.f1321b;
        switch (i) {
            case 0:
                return new qt3(d50Var.getApplication(), d50Var, d50Var.getIntent() != null ? d50Var.getIntent().getExtras() : null);
            case 1:
                d50Var.reportFullyDrawn();
                return Unit.INSTANCE;
            case 2:
                return new k91(d50Var.reportFullyDrawnExecutor, new b50(d50Var, i2));
            default:
                c33 c33Var = new c33(new q40(d50Var, i2));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (nz1.m7903b(Looper.myLooper(), Looper.getMainLooper())) {
                        d50Var.getLifecycle().mo4828a(new s40(0, c33Var, d50Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC2780s6(11, d50Var, c33Var));
                    }
                }
                return c33Var;
        }
    }
}
