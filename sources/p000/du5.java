package p000;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.PhoneNumberVerificationStreamHandler$onListen$callbacks$1;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class du5 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xa3 f3918b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f3919c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ FirebaseAuth f3920d;

    public du5(FirebaseAuth firebaseAuth, xa3 xa3Var, String str, int i) {
        this.f3917a = i;
        switch (i) {
            case 1:
                this.f3918b = xa3Var;
                this.f3919c = str;
                Objects.requireNonNull(firebaseAuth);
                this.f3920d = firebaseAuth;
                break;
            default:
                this.f3918b = xa3Var;
                this.f3919c = str;
                Objects.requireNonNull(firebaseAuth);
                this.f3920d = firebaseAuth;
                break;
        }
    }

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
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        String str;
        String str2;
        String str3;
        int i = this.f3917a;
        String str4 = this.f3919c;
        xa3 xa3Var = this.f3918b;
        FirebaseAuth firebaseAuth = this.f3920d;
        switch (i) {
            case 0:
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    vc4.m10669v("Error while validating application identity: ", exception != null ? exception.getMessage() : "", "FirebaseAuth");
                    if (exception != null && ((exception instanceof q01) || ((exception instanceof n01) && ((n01) exception).f10904a.endsWith("UNAUTHORIZED_DOMAIN")))) {
                        FirebaseAuth.m2210q((a11) exception, xa3Var, str4);
                    } else {
                        Log.e("FirebaseAuth", "Proceeding without any application identifier.");
                    }
                }
                mx5 mx5Var = (mx5) task.getResult();
                firebaseAuth.getClass();
                long jLongValue = xa3Var.f18837b.longValue();
                if (jLongValue >= 0 && jLongValue <= 120) {
                    String str5 = xa3Var.f18840e;
                    lh0.m7225h(str5);
                    String str6 = mx5Var.f10863c;
                    String str7 = mx5Var.f10862b;
                    String str8 = mx5Var.f10861a;
                    String str9 = (lh0.m7219T(str6) && firebaseAuth.m2231u() != null && firebaseAuth.m2231u().m299o()) ? "NO_RECAPTCHA" : str6;
                    jf5 jf5Var = new jf5(str5, jLongValue, xa3Var.f18842g != null, firebaseAuth.f2663i, firebaseAuth.f2665k, str8, str7, str9, firebaseAuth.m2235z());
                    String str10 = str9;
                    PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$1 = xa3Var.f18838c;
                    o60 o60Var = firebaseAuth.f2661g;
                    String str11 = (String) o60Var.f11634c;
                    za3 pc5Var = phoneNumberVerificationStreamHandler$onListen$callbacks$1;
                    if (str11 != null && ((String) o60Var.f11635d) != null && str5 != null) {
                        pc5Var = phoneNumberVerificationStreamHandler$onListen$callbacks$1;
                        if (str5.equals(str11)) {
                            pc5Var = new pc5(firebaseAuth, phoneNumberVerificationStreamHandler$onListen$callbacks$1);
                        }
                    }
                    pc5Var = phoneNumberVerificationStreamHandler$onListen$callbacks$1;
                    pc5Var = phoneNumberVerificationStreamHandler$onListen$callbacks$1;
                    za3 l06Var = pc5Var;
                    if (TextUtils.isEmpty(mx5Var.f10861a)) {
                        mx5 mx5Var2 = new mx5(str8, str7, str10);
                        if (!xa3Var.f18845j) {
                            l06Var = pc5Var;
                            l06Var = new l06(firebaseAuth, xa3Var, mx5Var2, pc5Var);
                        }
                    }
                    l06Var = pc5Var;
                    kx4 kx4Var = firebaseAuth.f2659e;
                    C0618a c0618a = firebaseAuth.f2655a;
                    Activity activity = xa3Var.f18841f;
                    Executor executor = xa3Var.f18839d;
                    kx4Var.getClass();
                    k95 k95Var = new k95(jf5Var);
                    k95Var.m11241e(c0618a);
                    k95Var.m11239b(l06Var, activity, executor, jf5Var.f8406a);
                    kx4Var.m6982B(k95Var);
                } else {
                    C0522cg.m1952l("We only support 0-120 seconds for sms-auto-retrieval timeout");
                }
                break;
            default:
                Activity activity2 = xa3Var.f18841f;
                Executor executor2 = xa3Var.f18839d;
                ya3 ya3Var = xa3Var.f18842g;
                String str12 = xa3Var.f18840e;
                if (!task.isSuccessful()) {
                    Exception exception2 = task.getException();
                    Log.e("FirebaseAuth", exception2 != null ? n32.m7632h("Error while validating application identity: ", exception2.getMessage()) : "Error while validating application identity: ");
                    if (exception2 != null && ((exception2 instanceof q01) || ((exception2 instanceof n01) && ((n01) exception2).f10904a.endsWith("UNAUTHORIZED_DOMAIN")))) {
                        FirebaseAuth.m2210q((a11) exception2, xa3Var, str4);
                    } else {
                        Log.e("FirebaseAuth", "Proceeding without any application identifier.");
                        str3 = null;
                        str = null;
                        str2 = null;
                    }
                } else {
                    str = ((mx5) task.getResult()).f10861a;
                    str2 = ((mx5) task.getResult()).f10862b;
                    str3 = ((mx5) task.getResult()).f10863c;
                }
                long jLongValue2 = xa3Var.f18837b.longValue();
                PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$2 = xa3Var.f18838c;
                o60 o60Var2 = firebaseAuth.f2661g;
                String str13 = (String) o60Var2.f11634c;
                za3 pc5Var2 = phoneNumberVerificationStreamHandler$onListen$callbacks$2;
                if (str13 != null && ((String) o60Var2.f11635d) != null && str12 != null) {
                    pc5Var2 = phoneNumberVerificationStreamHandler$onListen$callbacks$2;
                    if (str12.equals(str13)) {
                        pc5Var2 = new pc5(firebaseAuth, phoneNumberVerificationStreamHandler$onListen$callbacks$2);
                    }
                }
                pc5Var2 = phoneNumberVerificationStreamHandler$onListen$callbacks$2;
                pc5Var2 = phoneNumberVerificationStreamHandler$onListen$callbacks$2;
                za3 l06Var2 = pc5Var2;
                if (TextUtils.isEmpty(str)) {
                    mx5 mx5Var3 = (mx5) task.getResult();
                    if (!xa3Var.f18845j) {
                        l06Var2 = pc5Var2;
                        l06Var2 = new l06(firebaseAuth, xa3Var, mx5Var3, pc5Var2);
                    }
                }
                l06Var2 = pc5Var2;
                bn2 bn2Var = xa3Var.f18843h;
                lh0.m7228k(bn2Var);
                pi5 pi5Var = (pi5) bn2Var;
                String str14 = (lh0.m7219T(str3) && firebaseAuth.m2231u() != null && firebaseAuth.m2231u().m299o()) ? "NO_RECAPTCHA" : str3;
                String str15 = pi5Var.f13473a;
                kx4 kx4Var2 = firebaseAuth.f2659e;
                if (str15 == null) {
                    bb3 bb3Var = xa3Var.f18844i;
                    lh0.m7228k(bb3Var);
                    String str16 = firebaseAuth.f2663i;
                    boolean z = ya3Var != null;
                    boolean zM2235z = firebaseAuth.m2235z();
                    kx4Var2.getClass();
                    String str17 = pi5Var.f13474b;
                    lh0.m7225h(str17);
                    oa5 oa5Var = new oa5(bb3Var, str17, str16, jLongValue2, z, str, str2, str14, zM2235z);
                    oa5Var.m11239b(l06Var2, activity2, executor2, bb3Var.f1428a);
                    kx4Var2.m6982B(oa5Var);
                } else {
                    lh0.m7228k(str12);
                    String str18 = firebaseAuth.f2663i;
                    boolean z2 = ya3Var != null;
                    boolean zM2235z2 = firebaseAuth.m2235z();
                    kx4Var2.getClass();
                    oa5 oa5Var2 = new oa5(pi5Var, str12, str18, jLongValue2, z2, str, str2, str14, zM2235z2);
                    oa5Var2.m11239b(l06Var2, activity2, executor2, str12);
                    kx4Var2.m6982B(oa5Var2);
                }
                break;
        }
    }
}
