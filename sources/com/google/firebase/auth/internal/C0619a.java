package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import p000.f55;
import p000.fm0;
import p000.k95;
import p000.km5;
import p000.kx4;
import p000.lb4;
import p000.mx5;
import p000.o60;
import p000.pe5;
import p000.q01;
import p000.v45;
import p000.xc2;
import p000.xc5;
import p000.xk5;
import p000.xq5;
import p000.za5;

/* JADX INFO: renamed from: com.google.firebase.auth.internal.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0619a {

    /* JADX INFO: renamed from: b */
    public static final C0619a f2687b = new C0619a();

    /* JADX INFO: renamed from: a */
    public String f2688a;

    /* JADX INFO: renamed from: a */
    public final Task m2242a(FirebaseAuth firebaseAuth, String str, Activity activity, boolean z, boolean z2, boolean z3, RecaptchaAction recaptchaAction) {
        o60 o60Var = firebaseAuth.f2661g;
        km5 km5Var = km5.f9352c;
        if (xc5.m11257c(firebaseAuth.f2655a) || o60Var.f11632a) {
            return Tasks.forResult(new mx5(null, null, null));
        }
        Log.i(CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ForceRecaptchaV2Flow from phoneAuthOptions = " + z2 + ", ForceRecaptchav2Flow from firebaseSettings = " + o60Var.f11633b);
        boolean z4 = z2 || o60Var.f11633b;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        xk5 xk5Var = km5Var.f9353a;
        xk5Var.getClass();
        Task task = System.currentTimeMillis() - xk5Var.f19042b < 3600000 ? xk5Var.f19041a : null;
        if (task != null) {
            if (task.isSuccessful()) {
                return Tasks.forResult(new mx5((String) task.getResult(), null, null));
            }
            Log.e(CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Error in previous reCAPTCHAV2 flow: " + task.getException().getMessage());
            Log.e(CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Continuing with application verification as normal");
        }
        if (z4 || z3) {
            m2244c(firebaseAuth, str, activity, z, z4, km5Var, taskCompletionSource);
        } else {
            Task taskM2221g = firebaseAuth.m2221g();
            fm0 fm0Var = new fm0();
            fm0Var.f5128c = this;
            fm0Var.f5129d = taskCompletionSource;
            fm0Var.f5130e = firebaseAuth;
            fm0Var.f5131f = recaptchaAction;
            fm0Var.f5126a = str;
            fm0Var.f5132v = activity;
            fm0Var.f5127b = z;
            fm0Var.f5133w = km5Var;
            taskM2221g.addOnCompleteListener(fm0Var);
        }
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: b */
    public final void m2243b(FirebaseAuth firebaseAuth, Activity activity, TaskCompletionSource taskCompletionSource) {
        Task taskForException;
        if (activity == null) {
            taskCompletionSource.setException(new q01("ERROR_MISSING_ACTIVITY", "App verification failed - a valid Activity is required to complete the Recaptcha flow"));
            return;
        }
        C0618a c0618a = firebaseAuth.f2655a;
        c0618a.m2200a();
        xk5.m11343b(c0618a.f2641a, firebaseAuth);
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (C0620b.f2689c == null) {
            C0620b c0620b = new C0620b();
            c0620b.f2690a = false;
            C0620b.f2689c = c0620b;
        }
        C0620b c0620b2 = C0620b.f2689c;
        if (c0620b2.f2690a) {
            taskForException = Tasks.forException(za5.m11906a(new Status(17057, "reCAPTCHA flow already in progress", null, null)));
        } else {
            c0620b2.m2247b(activity, new zzbd(c0620b2, activity, taskCompletionSource2));
            c0620b2.f2690a = true;
            Intent intent = new Intent("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            intent.setClass(activity, RecaptchaActivity.class);
            intent.setPackage(activity.getPackageName());
            c0618a.m2200a();
            intent.putExtra("com.google.firebase.auth.KEY_API_KEY", c0618a.f2643c.f18660a);
            if (!TextUtils.isEmpty(firebaseAuth.m2220f())) {
                intent.putExtra("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.m2220f());
            }
            intent.putExtra("com.google.firebase.auth.internal.CLIENT_VERSION", xc2.m11248l().m11254m());
            intent.putExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME", c0618a.getName());
            intent.putExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", firebaseAuth.f2654A);
            activity.startActivity(intent);
            taskForException = taskCompletionSource2.getTask();
        }
        taskForException.addOnSuccessListener(new f55(10, this, taskCompletionSource)).addOnFailureListener(new v45(9, this, taskCompletionSource));
    }

    /* JADX INFO: renamed from: c */
    public final void m2244c(FirebaseAuth firebaseAuth, String str, Activity activity, boolean z, boolean z2, km5 km5Var, TaskCompletionSource taskCompletionSource) {
        Task taskM6982B;
        if (!z || z2) {
            m2243b(firebaseAuth, activity, taskCompletionSource);
            return;
        }
        C0618a c0618a = firebaseAuth.f2655a;
        c0618a.m2200a();
        IntegrityManager integrityManagerCreate = IntegrityManagerFactory.create(c0618a.f2641a);
        if (TextUtils.isEmpty(this.f2688a)) {
            kx4 kx4Var = firebaseAuth.f2659e;
            kx4Var.getClass();
            taskM6982B = kx4Var.m6982B(new k95());
        } else {
            String str2 = this.f2688a;
            pe5 pe5Var = new pe5();
            pe5Var.f13391a = str2;
            taskM6982B = Tasks.forResult(pe5Var);
        }
        Task taskContinueWithTask = taskM6982B.continueWithTask(firebaseAuth.f2679y, new xq5(this, str, integrityManagerCreate));
        lb4 lb4Var = new lb4(14, false);
        lb4Var.f9770b = this;
        lb4Var.f9771c = taskCompletionSource;
        lb4Var.f9772d = firebaseAuth;
        lb4Var.f9773e = activity;
        taskContinueWithTask.addOnCompleteListener(lb4Var);
    }
}
