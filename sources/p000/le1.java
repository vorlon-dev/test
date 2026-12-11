package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class le1 {
    public static final C2466a Companion = new C2466a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f9847a;

    /* JADX INFO: renamed from: b */
    public final xk1 f9848b;

    /* JADX INFO: renamed from: c */
    public final g60 f9849c;

    public le1(ck1 ck1Var, xk1 xk1Var, g60 g60Var) {
        ck1Var.getClass();
        xk1Var.getClass();
        g60Var.getClass();
        this.f9847a = ck1Var;
        this.f9848b = xk1Var;
        this.f9849c = g60Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m7186a(oi3 oi3Var) {
        boolean z;
        if (((jm0) this.f9848b).m6544a() != vk1.Android) {
            return Unit.INSTANCE;
        }
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f9847a).f3046e;
            context.getClass();
            PackageManager packageManager = context.getPackageManager();
            CharSequence charSequenceLoadLabel = packageManager.getPackageInfo("com.google.android.gms", 128).applicationInfo.loadLabel(packageManager);
            charSequenceLoadLabel.getClass();
            z = !((String) charSequenceLoadLabel).equals("Market");
        } catch (PackageManager.NameNotFoundException unused) {
            z = false;
        }
        if (z) {
            g60 g60Var = this.f9849c;
            if (!((e60) g60Var.m10556a()).getDisableGMSMissingPrompt() && !((e60) g60Var.m10556a()).getUserRejectedGMSUpdate()) {
                return xd4.m11266h(new ne1(this, null), oi3Var);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: le1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2466a {
        public /* synthetic */ C2466a(si0 si0Var) {
            this();
        }

        private C2466a() {
        }
    }
}
