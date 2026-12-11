package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import java.util.Set;
import p000.C0522cg;
import p000.f72;
import p000.g36;
import p000.gr3;
import p000.im4;
import p000.j55;
import p000.l50;
import p000.n44;
import p000.q64;
import p000.r55;
import p000.r92;
import p000.s92;
import p000.t92;
import p000.u92;
import p000.y61;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class SignInHubActivity extends y61 {

    /* JADX INFO: renamed from: f */
    public static boolean f2408f = false;

    /* JADX INFO: renamed from: a */
    public boolean f2409a = false;

    /* JADX INFO: renamed from: b */
    public SignInConfiguration f2410b;

    /* JADX INFO: renamed from: c */
    public boolean f2411c;

    /* JADX INFO: renamed from: d */
    public int f2412d;

    /* JADX INFO: renamed from: e */
    public Intent f2413e;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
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
    /* JADX INFO: renamed from: i */
    public final void m2032i() {
        Object obj;
        r92 supportLoaderManager = getSupportLoaderManager();
        gr3 gr3Var = new gr3(this, 29);
        u92 u92Var = (u92) supportLoaderManager;
        f72 f72Var = u92Var.f16838a;
        t92 t92Var = u92Var.f16839b;
        boolean z = t92Var.f15958c;
        n44 n44Var = t92Var.f15957b;
        if (z) {
            C0522cg.m1953m("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            C0522cg.m1953m("initLoader must be called on the main thread");
            return;
        }
        int iM4989h = im4.m4989h(n44Var.f10970c, 0, n44Var.f10968a);
        if (iM4989h < 0 || (obj = n44Var.f10969b[iM4989h]) == g36.f5583c) {
            obj = null;
        }
        s92 s92Var = (s92) obj;
        if (s92Var == null) {
            try {
                t92Var.f15958c = true;
                Set set = GoogleApiClient.f2416a;
                synchronized (set) {
                }
                j55 j55Var = new j55(this, set);
                if (j55.class.isMemberClass() && !Modifier.isStatic(j55.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + j55Var);
                }
                s92 s92Var2 = new s92(j55Var);
                n44Var.m7650a(0, s92Var2);
                t92Var.f15958c = false;
                l50 l50Var = new l50(s92Var2.f15254l, gr3Var);
                s92Var2.m4864d(f72Var, l50Var);
                l50 l50Var2 = s92Var2.f15256n;
                if (l50Var2 != null) {
                    s92Var2.mo4867g(l50Var2);
                }
                s92Var2.f15255m = f72Var;
                s92Var2.f15256n = l50Var;
            } catch (Throwable th) {
                t92Var.f15958c = false;
                throw th;
            }
        } else {
            l50 l50Var3 = new l50(s92Var.f15254l, gr3Var);
            s92Var.m4864d(f72Var, l50Var3);
            l50 l50Var4 = s92Var.f15256n;
            if (l50Var4 != null) {
                s92Var.mo4867g(l50Var4);
            }
            s92Var.f15255m = f72Var;
            s92Var.f15256n = l50Var3;
        }
        f2408f = false;
    }

    /* JADX INFO: renamed from: j */
    public final void m2033j(int i) {
        Status status = new Status(i, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f2408f = false;
    }

    @Override // p000.y61, p000.d50, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f2409a) {
            return;
        }
        setResult(0);
        if (i != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f2404b) != null) {
                r55 r55VarM9455q = r55.m9455q(this);
                GoogleSignInOptions googleSignInOptions = this.f2410b.f2407b;
                synchronized (r55VarM9455q) {
                    ((q64) r55VarM9455q.f14600b).m9058c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f2411c = true;
                this.f2412d = i2;
                this.f2413e = intent;
                m2032i();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                m2033j(intExtra);
                return;
            }
        }
        m2033j(8);
    }

    @Override // p000.y61, p000.d50, p000.c50, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            m2033j(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        bundleExtra.getClass();
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f2410b = signInConfiguration;
        if (bundle != null) {
            boolean z = bundle.getBoolean("signingInGoogleApiClients");
            this.f2411c = z;
            if (z) {
                this.f2412d = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                intent2.getClass();
                this.f2413e = intent2;
                m2032i();
                return;
            }
            return;
        }
        if (f2408f) {
            setResult(0);
            m2033j(12502);
            return;
        }
        f2408f = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.f2410b);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f2409a = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            m2033j(17);
        }
    }

    @Override // p000.y61, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f2408f = false;
    }

    @Override // p000.d50, p000.c50, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f2411c);
        if (this.f2411c) {
            bundle.putInt("signInResultCode", this.f2412d);
            bundle.putParcelable("signInResultData", this.f2413e);
        }
    }
}
