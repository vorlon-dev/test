package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d55 extends w35 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3461b;

    /* JADX INFO: renamed from: c */
    public final Object f3462c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d55(int i, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.ISavePasswordCallback", 1);
        this.f3461b = i;
        switch (i) {
            case 1:
                this.f3462c = taskCompletionSource;
                super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", 1);
                break;
            case 2:
                this.f3462c = taskCompletionSource;
                super("com.google.android.gms.auth.api.identity.internal.IGetSignInIntentCallback", 1);
                break;
            default:
                this.f3462c = taskCompletionSource;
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
    @Override // p000.w35
    /* JADX INFO: renamed from: R */
    public final boolean mo2908R(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        String strM9060e;
        int i2 = this.f3461b;
        Object obj = this.f3462c;
        switch (i2) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) k55.m6687a(parcel, Status.CREATOR);
                bt3 bt3Var = (bt3) k55.m6687a(parcel, bt3.CREATOR);
                k55.m6688b(parcel);
                tx3.m10166D(status, bt3Var, (TaskCompletionSource) obj);
                return true;
            case 1:
                if (i != 1) {
                    return false;
                }
                Status status2 = (Status) k55.m6687a(parcel, Status.CREATOR);
                C2668pp c2668pp = (C2668pp) k55.m6687a(parcel, C2668pp.CREATOR);
                k55.m6688b(parcel);
                tx3.m10166D(status2, c2668pp, (TaskCompletionSource) obj);
                return true;
            case 2:
                if (i != 1) {
                    return false;
                }
                Status status3 = (Status) k55.m6687a(parcel, Status.CREATOR);
                PendingIntent pendingIntent = (PendingIntent) k55.m6687a(parcel, PendingIntent.CREATOR);
                k55.m6688b(parcel);
                tx3.m10166D(status3, pendingIntent, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    m2909T();
                    r55.m9455q(revocationBoundService).m9464r();
                    return true;
                }
                m2909T();
                q64 q64VarM9055a = q64.m9055a(revocationBoundService);
                GoogleSignInAccount googleSignInAccountM9057b = q64VarM9055a.m9057b();
                GoogleSignInOptions googleSignInOptionsM2030i = GoogleSignInOptions.f2392z;
                if (googleSignInAccountM9057b != null) {
                    String strM9060e2 = q64VarM9055a.m9060e("defaultGoogleSignInAccount");
                    if (TextUtils.isEmpty(strM9060e2) || (strM9060e = q64VarM9055a.m9060e(q64.m9056f("googleSignInOptions", strM9060e2))) == null) {
                        googleSignInOptionsM2030i = null;
                    } else {
                        try {
                            googleSignInOptionsM2030i = GoogleSignInOptions.m2030i(strM9060e);
                        } catch (JSONException unused) {
                            googleSignInOptionsM2030i = null;
                        }
                    }
                }
                GoogleSignInOptions googleSignInOptions = googleSignInOptionsM2030i;
                lh0.m7228k(googleSignInOptions);
                by0 by0Var = new by0((RevocationBoundService) obj, null, AbstractC2702qg.f14132a, googleSignInOptions, new ae1(new jc4(8), Looper.getMainLooper()));
                int i3 = 3;
                Context context = by0Var.f1473a;
                o35 o35Var = by0Var.f1481i;
                if (googleSignInAccountM9057b == null) {
                    boolean z = by0Var.m1679d() == 3;
                    q55.f13860a.m11949a("Signing out", new Object[0]);
                    q55.m9049a(context);
                    if (z) {
                        l64 l64Var = new l64(o35Var);
                        l64Var.m2039f(Status.f2419e);
                        basePendingResult = l64Var;
                    } else {
                        o55 o55Var = new o55(o35Var, 0);
                        o35Var.m7951e(o55Var);
                        basePendingResult = o55Var;
                    }
                    qb4 qb4Var = new qb4(i3);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                    basePendingResult.m2035a(new u45(basePendingResult, taskCompletionSource, qb4Var));
                    taskCompletionSource.getTask();
                    return true;
                }
                boolean z2 = by0Var.m1679d() == 3;
                q55.f13860a.m11949a("Revoking access", new Object[0]);
                String strM9060e3 = q64.m9055a(context).m9060e("refreshToken");
                q55.m9049a(context);
                if (!z2) {
                    o55 o55Var2 = new o55(o35Var, 1);
                    o35Var.m7951e(o55Var2);
                    basePendingResult2 = o55Var2;
                } else if (strM9060e3 == null) {
                    zc2 zc2Var = g55.f5646c;
                    Status status4 = new Status(4, null, null, null);
                    lh0.m7222e("Status code must not be SUCCESS", !false);
                    c45 c45Var = new c45(status4);
                    c45Var.m2039f(status4);
                    basePendingResult2 = c45Var;
                } else {
                    g55 g55Var = new g55(strM9060e3);
                    new Thread(g55Var).start();
                    basePendingResult2 = g55Var.f5648b;
                }
                qb4 qb4Var2 = new qb4(i3);
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                basePendingResult2.m2035a(new u45(basePendingResult2, taskCompletionSource2, qb4Var2));
                taskCompletionSource2.getTask();
                return true;
        }
    }

    /* JADX INFO: renamed from: T */
    public void m2909T() {
        if (!dc0.m2992h0((RevocationBoundService) this.f3462c, Binder.getCallingUid())) {
            throw new SecurityException(vc4.m10662o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d55(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 1);
        this.f3461b = 3;
        this.f3462c = revocationBoundService;
    }
}
