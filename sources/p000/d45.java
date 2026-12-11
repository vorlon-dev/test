package p000;

import com.google.android.gms.common.api.Scope;
import io.flutter.plugins.firebase.auth.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d45 {

    /* JADX INFO: renamed from: a */
    public static final p25 f3435a;

    /* JADX INFO: renamed from: b */
    public static final C2826t9 f3436b;

    static {
        C2647p9 c2647p9 = new C2647p9();
        p25 p25Var = new p25(0);
        f3435a = p25Var;
        new Scope(1, "profile");
        new Scope(1, Constants.EMAIL);
        f3436b = new C2826t9("SignIn.API", p25Var, c2647p9);
    }
}
