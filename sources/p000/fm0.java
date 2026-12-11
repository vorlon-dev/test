package p000;

import android.app.Activity;
import android.content.res.AssetManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.C0619a;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fm0 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public String f5126a;

    /* JADX INFO: renamed from: b */
    public boolean f5127b;

    /* JADX INFO: renamed from: c */
    public Object f5128c;

    /* JADX INFO: renamed from: d */
    public Object f5129d;

    /* JADX INFO: renamed from: e */
    public Object f5130e;

    /* JADX INFO: renamed from: f */
    public Object f5131f;

    /* JADX INFO: renamed from: v */
    public Object f5132v;

    /* JADX INFO: renamed from: w */
    public Object f5133w;

    /* JADX INFO: renamed from: a */
    public FileInputStream m3673a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((qg3) this.f5129d).mo6385f();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m3674b(int i, Serializable serializable) {
        ((Executor) this.f5128c).execute(new z40(this, i, 3, serializable));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        C0619a c0619a = (C0619a) this.f5128c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f5129d;
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f5130e;
        RecaptchaAction recaptchaAction = (RecaptchaAction) this.f5131f;
        String str = this.f5126a;
        Activity activity = (Activity) this.f5132v;
        boolean z = this.f5127b;
        km5 km5Var = (km5) this.f5133w;
        if (!task.isSuccessful()) {
            vc4.m10669v("Failed to initialize reCAPTCHA config: ", task.getException().getMessage(), CmcdData.OBJECT_TYPE_AUDIO_ONLY);
        }
        if (firebaseAuth.m2231u() == null || !firebaseAuth.m2231u().m302r("PHONE_PROVIDER")) {
            c0619a.m2244c(firebaseAuth, str, activity, z, false, km5Var, taskCompletionSource);
            return;
        }
        Task taskAddOnSuccessListener = firebaseAuth.m2231u().m294i(firebaseAuth.m2220f(), Boolean.FALSE, recaptchaAction).addOnSuccessListener(new m75(c0619a, taskCompletionSource));
        qg5 qg5Var = new qg5();
        qg5Var.f14143c = firebaseAuth;
        qg5Var.f14141a = str;
        qg5Var.f14144d = activity;
        qg5Var.f14142b = z;
        qg5Var.f14145e = km5Var;
        qg5Var.f14146f = taskCompletionSource;
        Objects.requireNonNull(c0619a);
        qg5Var.f14147v = c0619a;
        taskAddOnSuccessListener.addOnFailureListener(qg5Var);
    }
}
