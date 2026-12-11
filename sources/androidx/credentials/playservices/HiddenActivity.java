package androidx.credentials.playservices;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import p000.C2430kp;
import p000.C2482lp;
import p000.C2532mp;
import p000.C2572np;
import p000.C2608og;
import p000.C2622op;
import p000.C2826t9;
import p000.InterfaceC2596o9;
import p000.ae1;
import p000.at3;
import p000.by0;
import p000.e55;
import p000.f55;
import p000.fc1;
import p000.jc4;
import p000.kd1;
import p000.lh0;
import p000.n55;
import p000.nc4;
import p000.sw0;
import p000.tg1;
import p000.tx3;
import p000.ug1;
import p000.v45;
import p000.v55;
import p000.zh3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class HiddenActivity extends Activity {
    public static final tg1 Companion = new tg1();

    /* JADX INFO: renamed from: a */
    public ResultReceiver f671a;

    /* JADX INFO: renamed from: b */
    public boolean f672b;

    /* JADX INFO: renamed from: a */
    public final void m526a(ResultReceiver resultReceiver, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", false);
        bundle.putInt("ACTIVITY_REQUEST_CODE", i);
        bundle.putParcelable("RESULT_DATA", intent);
        ResultReceiver resultReceiver = this.f671a;
        if (resultReceiver != null) {
            resultReceiver.send(i2, bundle);
        }
        this.f672b = false;
        finish();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i = 0;
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("TYPE");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f671a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.f672b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f672b) {
            return;
        }
        if (stringExtra != null) {
            final int i2 = 2;
            final int i3 = 3;
            Task taskAddOnFailureListener = null;
            final int i4 = 1;
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals("BEGIN_SIGN_IN")) {
                        C2622op c2622op = (C2622op) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c2622op != null) {
                            e55 e55Var = new e55(this, new v55());
                            C2430kp c2430kp = c2622op.f12820b;
                            lh0.m7228k(c2430kp);
                            C2572np c2572np = c2622op.f12819a;
                            lh0.m7228k(c2572np);
                            C2532mp c2532mp = c2622op.f12824f;
                            lh0.m7228k(c2532mp);
                            C2482lp c2482lp = c2622op.f12825v;
                            lh0.m7228k(c2482lp);
                            C2622op c2622op2 = new C2622op(c2572np, c2430kp, e55Var.f4085l, c2622op.f12822d, c2622op.f12823e, c2532mp, c2482lp);
                            nc4 nc4VarM7717b = nc4.m7717b();
                            nc4VarM7717b.f11097a = new sw0[]{tx3.f16548c};
                            nc4VarM7717b.f11100d = new v45(i4, e55Var, c2622op2);
                            nc4VarM7717b.f11098b = false;
                            nc4VarM7717b.f11099c = 1553;
                            taskAddOnFailureListener = e55Var.m1432b(0, nc4VarM7717b.m7718a()).addOnSuccessListener(new C2608og(new ug1(this, intExtra, 0), 29)).addOnFailureListener(new OnFailureListener(this) { // from class: sg1

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ HiddenActivity f15432b;

                                {
                                    this.f15432b = this;
                                }

                                /* JADX WARN: Code duplicated, block: B:17:0x006f  */
                                /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
                                /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
                                /* JADX WARN: Code duplicated, block: B:9:0x0031  */
                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str;
                                    String str2;
                                    int i5 = i3;
                                    HiddenActivity hiddenActivity = this.f15432b;
                                    switch (i5) {
                                        case 0:
                                            tg1 tg1Var = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver2 = hiddenActivity.f671a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.m526a(resultReceiver2, str, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            tg1 tg1Var2 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver3 = hiddenActivity.f671a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.m526a(resultReceiver3, str, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            tg1 tg1Var3 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str2 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver4 = hiddenActivity.f671a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.m526a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            tg1 tg1Var4 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str2 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver5 = hiddenActivity.f671a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.m526a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During begin sign in, params is null, nothing to launch for begin sign in");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                        zh3 zh3Var = (zh3) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra2 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (zh3Var != null) {
                            C2826t9 c2826t9 = by0.f1852l;
                            int i5 = 8;
                            jc4 jc4Var = new jc4(i5);
                            Looper mainLooper = getMainLooper();
                            lh0.m7229l(mainLooper, "Looper must not be null.");
                            by0 by0Var = new by0(this, this, c2826t9, InterfaceC2596o9.f11668g, new ae1(jc4Var, mainLooper));
                            nc4 nc4VarM7717b2 = nc4.m7717b();
                            nc4VarM7717b2.f11100d = new v45(i5, by0Var, zh3Var);
                            nc4VarM7717b2.f11099c = 5407;
                            taskAddOnFailureListener = by0Var.m1432b(0, nc4VarM7717b2.m7718a()).addOnSuccessListener(new C2608og(new ug1(this, intExtra2, 2), 26)).addOnFailureListener(new OnFailureListener(this) { // from class: sg1

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ HiddenActivity f15432b;

                                {
                                    this.f15432b = this;
                                }

                                /* JADX WARN: Code duplicated, block: B:17:0x006f  */
                                /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
                                /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
                                /* JADX WARN: Code duplicated, block: B:9:0x0031  */
                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str;
                                    String str2;
                                    int i6 = i;
                                    HiddenActivity hiddenActivity = this.f15432b;
                                    switch (i6) {
                                        case 0:
                                            tg1 tg1Var = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver2 = hiddenActivity.f671a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.m526a(resultReceiver2, str, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            tg1 tg1Var2 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver3 = hiddenActivity.f671a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.m526a(resultReceiver3, str, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            tg1 tg1Var3 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str2 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver4 = hiddenActivity.f671a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.m526a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            tg1 tg1Var4 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str2 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver5 = hiddenActivity.f671a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.m526a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.w("HiddenActivity", "During create public key credential, request is null, so nothing to launch for public key credentials");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals("CREATE_PASSWORD")) {
                        at3 at3Var = (at3) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra3 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (at3Var != null) {
                            e55 e55Var2 = new e55(this, new n55());
                            at3 at3Var2 = new at3(at3Var.f1092a, e55Var2.f4085l, at3Var.f1094c);
                            nc4 nc4VarM7717b3 = nc4.m7717b();
                            nc4VarM7717b3.f11097a = new sw0[]{tx3.f16549d};
                            nc4VarM7717b3.f11100d = new kd1(e55Var2, at3Var2);
                            nc4VarM7717b3.f11098b = false;
                            nc4VarM7717b3.f11099c = 1536;
                            taskAddOnFailureListener = e55Var2.m1432b(0, nc4VarM7717b3.m7718a()).addOnSuccessListener(new C2608og(new ug1(this, intExtra3, 1), 27)).addOnFailureListener(new OnFailureListener(this) { // from class: sg1

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ HiddenActivity f15432b;

                                {
                                    this.f15432b = this;
                                }

                                /* JADX WARN: Code duplicated, block: B:17:0x006f  */
                                /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
                                /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
                                /* JADX WARN: Code duplicated, block: B:9:0x0031  */
                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str;
                                    String str2;
                                    int i6 = i4;
                                    HiddenActivity hiddenActivity = this.f15432b;
                                    switch (i6) {
                                        case 0:
                                            tg1 tg1Var = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver2 = hiddenActivity.f671a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.m526a(resultReceiver2, str, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            tg1 tg1Var2 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver3 = hiddenActivity.f671a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.m526a(resultReceiver3, str, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            tg1 tg1Var3 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str2 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver4 = hiddenActivity.f671a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.m526a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            tg1 tg1Var4 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str2 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver5 = hiddenActivity.f671a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.m526a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During save password, params is null, nothing to launch for create password");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals("SIGN_IN_INTENT")) {
                        fc1 fc1Var = (fc1) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra4 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (fc1Var != null) {
                            e55 e55Var3 = new e55(this, new v55());
                            String str = fc1Var.f4937a;
                            lh0.m7228k(str);
                            String str2 = fc1Var.f4940d;
                            fc1 fc1Var2 = new fc1(str, fc1Var.f4938b, e55Var3.f4085l, str2, fc1Var.f4941e, fc1Var.f4942f);
                            nc4 nc4VarM7717b4 = nc4.m7717b();
                            nc4VarM7717b4.f11097a = new sw0[]{tx3.f16550e};
                            nc4VarM7717b4.f11100d = new f55(i, e55Var3, fc1Var2);
                            nc4VarM7717b4.f11099c = 1555;
                            taskAddOnFailureListener = e55Var3.m1432b(0, nc4VarM7717b4.m7718a()).addOnSuccessListener(new C2608og(new ug1(this, intExtra4, 3), 28)).addOnFailureListener(new OnFailureListener(this) { // from class: sg1

                                /* JADX INFO: renamed from: b */
                                public final /* synthetic */ HiddenActivity f15432b;

                                {
                                    this.f15432b = this;
                                }

                                /* JADX WARN: Code duplicated, block: B:17:0x006f  */
                                /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
                                /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
                                /* JADX WARN: Code duplicated, block: B:9:0x0031  */
                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception exc) {
                                    String str3;
                                    String str4;
                                    int i6 = i2;
                                    HiddenActivity hiddenActivity = this.f15432b;
                                    switch (i6) {
                                        case 0:
                                            tg1 tg1Var = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str3 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver2 = hiddenActivity.f671a;
                                            resultReceiver2.getClass();
                                            hiddenActivity.m526a(resultReceiver2, str3, "During create public key credential, fido registration failure: " + exc.getMessage());
                                            break;
                                        case 1:
                                            tg1 tg1Var2 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str3 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                                            }
                                            ResultReceiver resultReceiver3 = hiddenActivity.f671a;
                                            resultReceiver3.getClass();
                                            hiddenActivity.m526a(resultReceiver3, str3, "During save password, found password failure response from one tap " + exc.getMessage());
                                            break;
                                        case 2:
                                            tg1 tg1Var3 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str4 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver4 = hiddenActivity.f671a;
                                            resultReceiver4.getClass();
                                            hiddenActivity.m526a(resultReceiver4, str4, "During get sign-in intent, failure response from one tap: " + exc.getMessage());
                                            break;
                                        default:
                                            tg1 tg1Var4 = HiddenActivity.Companion;
                                            exc.getClass();
                                            if (exc instanceof C2865u9) {
                                                sd0.Companion.getClass();
                                                str4 = sd0.f15367a.contains(Integer.valueOf(((C2865u9) exc).getStatusCode())) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                                            }
                                            ResultReceiver resultReceiver5 = hiddenActivity.f671a;
                                            resultReceiver5.getClass();
                                            hiddenActivity.m526a(resultReceiver5, str4, "During begin sign in, failure response from one tap: " + exc.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During get sign-in intent, params is null, nothing to launch for get sign-in intent");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        Log.w("HiddenActivity", "Activity handed an unsupported type");
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        bundle.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f672b);
        super.onSaveInstanceState(bundle);
    }
}
