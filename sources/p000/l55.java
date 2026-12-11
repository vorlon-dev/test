package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l55 extends od1 {

    /* JADX INFO: renamed from: F */
    public final GoogleSignInOptions f9689F;

    public l55(Context context, Looper looper, kz0 kz0Var, GoogleSignInOptions googleSignInOptions, ee1 ee1Var, fe1 fe1Var) {
        pe1 pe1Var;
        super(context, looper, 91, kz0Var, ee1Var, fe1Var, 0);
        Set<Scope> set = (Set) kz0Var.f9546c;
        if (googleSignInOptions != null) {
            pe1Var = new pe1();
            pe1Var.f13376a = new HashSet();
            pe1Var.f13383h = new HashMap();
            pe1Var.f13376a = new HashSet(googleSignInOptions.f2394b);
            pe1Var.f13377b = googleSignInOptions.f2397e;
            pe1Var.f13378c = googleSignInOptions.f2398f;
            pe1Var.f13379d = googleSignInOptions.f2396d;
            pe1Var.f13380e = googleSignInOptions.f2399v;
            pe1Var.f13381f = googleSignInOptions.f2395c;
            pe1Var.f13382g = googleSignInOptions.f2400w;
            pe1Var.f13383h = GoogleSignInOptions.m2031j(googleSignInOptions.f2401x);
            pe1Var.f13384i = googleSignInOptions.f2402y;
        } else {
            pe1Var = new pe1();
            pe1Var.f13376a = new HashSet();
            pe1Var.f13383h = new HashMap();
        }
        pe1Var.f13384i = i55.m4822a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = pe1Var.f13376a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = pe1Var.f13376a;
        if (hashSet2.contains(GoogleSignInOptions.f2390C)) {
            Scope scope2 = GoogleSignInOptions.f2389B;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (pe1Var.f13379d && (pe1Var.f13381f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.f2388A);
        }
        this.f9689F = new GoogleSignInOptions(3, new ArrayList(hashSet2), pe1Var.f13381f, pe1Var.f13379d, pe1Var.f13377b, pe1Var.f13378c, pe1Var.f13380e, pe1Var.f13382g, pe1Var.f13383h, pe1Var.f13384i);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: c */
    public final IInterface mo3291c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof t55 ? (t55) iInterfaceQueryLocalInterface : new t55(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 2);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: j */
    public final int mo3293j() {
        return 12451000;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: n */
    public final String mo3294n() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: o */
    public final Intent mo7104o() {
        q55.f13860a.m11949a("getSignInIntent()", new Object[0]);
        Context context = this.f19860h;
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), this.f9689F);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: p */
    public final String mo3295p() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
