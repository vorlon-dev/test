package p000;

import android.app.Activity;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.PhoneNumberVerificationStreamHandler$onListen$callbacks$1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xa3 {

    /* JADX INFO: renamed from: a */
    public final FirebaseAuth f18836a;

    /* JADX INFO: renamed from: b */
    public final Long f18837b;

    /* JADX INFO: renamed from: c */
    public final PhoneNumberVerificationStreamHandler$onListen$callbacks$1 f18838c;

    /* JADX INFO: renamed from: d */
    public final Executor f18839d;

    /* JADX INFO: renamed from: e */
    public final String f18840e;

    /* JADX INFO: renamed from: f */
    public final Activity f18841f;

    /* JADX INFO: renamed from: g */
    public final ya3 f18842g;

    /* JADX INFO: renamed from: h */
    public final bn2 f18843h;

    /* JADX INFO: renamed from: i */
    public final bb3 f18844i;

    /* JADX INFO: renamed from: j */
    public boolean f18845j;

    /* JADX INFO: renamed from: k */
    public boolean f18846k;

    public xa3(FirebaseAuth firebaseAuth, Long l, PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$1, Executor executor, String str, Activity activity, ya3 ya3Var, bn2 bn2Var, bb3 bb3Var) {
        this.f18836a = firebaseAuth;
        this.f18840e = str;
        this.f18837b = l;
        this.f18838c = phoneNumberVerificationStreamHandler$onListen$callbacks$1;
        this.f18841f = activity;
        this.f18839d = executor;
        this.f18842g = ya3Var;
        this.f18843h = bn2Var;
        this.f18844i = bb3Var;
    }
}
