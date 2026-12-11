package p000;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wy5 extends AbstractC3062yw {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f18606r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ FirebaseAuth f18607s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f18608t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f18609u;

    public /* synthetic */ wy5(FirebaseAuth firebaseAuth, Object obj, Object obj2, int i) {
        this.f18606r = i;
        this.f18608t = obj;
        this.f18609u = obj2;
        this.f18607s = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [i01, im5] */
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
    @Override // p000.AbstractC3062yw
    /* JADX INFO: renamed from: C */
    public final Task mo1316C(String str) {
        int i = this.f18606r;
        Object obj = this.f18609u;
        FirebaseAuth firebaseAuth = this.f18607s;
        Object obj2 = this.f18608t;
        switch (i) {
            case 0:
                if (TextUtils.isEmpty(str)) {
                    Log.i("FirebaseAuth", "Linking email account with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for linking email account");
                }
                return firebaseAuth.f2659e.m6981A(firebaseAuth.f2655a, (m21) obj2, (lq0) obj, str, new i01(firebaseAuth, 0));
            default:
                String str2 = (String) obj2;
                if (TextUtils.isEmpty(str)) {
                    Log.i("FirebaseAuth", "Creating user with " + str2 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for sign up with email ".concat(str2));
                }
                kx4 kx4Var = firebaseAuth.f2659e;
                C0618a c0618a = firebaseAuth.f2655a;
                String str3 = (String) obj;
                String str4 = firebaseAuth.f2665k;
                j01 j01Var = new j01(firebaseAuth);
                kx4Var.getClass();
                d95 d95Var = new d95(str2, str3, str4, str, 0);
                d95Var.m11241e(c0618a);
                d95Var.f18865e = j01Var;
                return kx4Var.m6982B(d95Var);
        }
    }
}
