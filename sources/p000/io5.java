package p000;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class io5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f7449e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f7450f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f7451v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f7452w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io5(rw0 rw0Var, Activity activity, mm5 mm5Var) {
        super((qp5) rw0Var.f15050b, true);
        this.f7449e = 4;
        this.f7451v = activity;
        this.f7452w = mm5Var;
        this.f7450f = rw0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        Boolean boolValueOf;
        Bundle bundle = null;
        qm5 qm5VarAsInterface = null;
        switch (this.f7449e) {
            case 0:
                try {
                    Context context = (Context) this.f7451v;
                    lh0.m7228k(context);
                    String strM10171I = tx3.m10171I(context);
                    Resources resources = context.getResources();
                    if (TextUtils.isEmpty(strM10171I)) {
                        strM10171I = tx3.m10171I(context);
                    }
                    int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", strM10171I);
                    if (identifier == 0) {
                        boolValueOf = null;
                    } else {
                        try {
                            boolValueOf = Boolean.valueOf(resources.getBoolean(identifier));
                        } catch (Resources.NotFoundException unused) {
                            boolValueOf = null;
                        }
                    }
                    qp5 qp5Var = (qp5) this.f7450f;
                    Object[] objArr = boolValueOf == null || !boolValueOf.booleanValue();
                    qp5Var.getClass();
                    try {
                        qm5VarAsInterface = pm5.asInterface(tp0.m10092c(context, objArr != false ? tp0.f16311c : tp0.f16310b, ModuleDescriptor.MODULE_ID).m10098b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
                    } catch (qp0 e) {
                        qp5Var.m9314b(e, true, false);
                    }
                    qp5Var.f14316f = qm5VarAsInterface;
                    if (qp5Var.f14316f != null) {
                        int iM10091a = tp0.m10091a(context, ModuleDescriptor.MODULE_ID);
                        int iM10093d = tp0.m10093d(context, ModuleDescriptor.MODULE_ID, false);
                        int iMax = Math.max(iM10091a, iM10093d);
                        boolean z = Boolean.TRUE.equals(boolValueOf) || iM10093d < iM10091a;
                        long j = iMax;
                        qp5Var.f14317g = j;
                        qn5 qn5Var = new qn5(161000L, j, z, (Bundle) this.f7452w, tx3.m10171I(context));
                        Object[] objArr2 = qp5Var.f14317g >= 169;
                        qm5 qm5Var = qp5Var.f14316f;
                        if (objArr2 != true) {
                            lh0.m7228k(qm5Var);
                            qm5Var.initialize(new o13(context), qn5Var, this.f7461a);
                        } else {
                            lh0.m7228k(qm5Var);
                            qm5Var.initializeWithElapsedTime(new o13(context), qn5Var, this.f7461a, this.f7462b);
                        }
                    } else {
                        Log.w("FA", "Failed to connect to measurement client.");
                    }
                } catch (Exception e2) {
                    ((qp5) this.f7450f).m9314b(e2, true, false);
                    return;
                }
                break;
            case 1:
                qm5 qm5Var2 = ((qp5) this.f7450f).f14316f;
                lh0.m7228k(qm5Var2);
                qm5Var2.logHealthData(5, (String) this.f7451v, new o13(this.f7452w), new o13(null), new o13(null));
                break;
            case 2:
                qm5 qm5Var3 = ((qp5) this.f7450f).f14316f;
                lh0.m7228k(qm5Var3);
                qm5Var3.getMaxUserProperties((String) this.f7451v, (mm5) this.f7452w);
                break;
            case 3:
                Bundle bundle2 = (Bundle) this.f7452w;
                if (bundle2 != null) {
                    bundle = new Bundle();
                    if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = bundle2.get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                }
                qm5 qm5Var4 = ((qp5) ((rw0) this.f7450f).f15050b).f14316f;
                lh0.m7228k(qm5Var4);
                qm5Var4.onActivityCreatedByScionActivityInfo(tn5.m10077i((Activity) this.f7451v), bundle, this.f7462b);
                break;
            default:
                qm5 qm5Var5 = ((qp5) ((rw0) this.f7450f).f15050b).f14316f;
                lh0.m7228k(qm5Var5);
                qm5Var5.onActivitySaveInstanceStateByScionActivityInfo(tn5.m10077i((Activity) this.f7451v), (mm5) this.f7452w, this.f7462b);
                break;
        }
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: b */
    public void mo5729b() {
        switch (this.f7449e) {
            case 2:
                ((mm5) this.f7452w).mo7538J(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ io5(qp5 qp5Var, Object obj, Object obj2, int i) {
        super(qp5Var, true);
        this.f7449e = i;
        this.f7451v = obj;
        this.f7452w = obj2;
        this.f7450f = qp5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io5(rw0 rw0Var, Bundle bundle, Activity activity) {
        super((qp5) rw0Var.f15050b, true);
        this.f7449e = 3;
        this.f7452w = bundle;
        this.f7451v = activity;
        this.f7450f = rw0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io5(qp5 qp5Var, String str, Object obj) {
        super(qp5Var, false);
        this.f7449e = 1;
        this.f7451v = str;
        this.f7452w = obj;
        this.f7450f = qp5Var;
    }
}
