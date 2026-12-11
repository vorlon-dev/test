package p000;

import android.os.Bundle;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c13 {

    /* JADX INFO: renamed from: a */
    public final Bundle f1950a;

    public c13(Bundle bundle) {
        this.f1950a = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static bm0 m1769a(String str, FirebaseAuth firebaseAuth) {
        lh0.m7225h(str);
        lh0.m7228k(firebaseAuth);
        if (!Constants.SIGN_IN_METHOD_FACEBOOK.equals(str) || xc5.m11257c(firebaseAuth.f2655a)) {
            return new bm0(str, firebaseAuth);
        }
        C0522cg.m1952l("Sign in with Facebook is not supported via this method; the Facebook TOS dictate that you must use the Facebook Android SDK for Facebook login.");
        return null;
    }
}
