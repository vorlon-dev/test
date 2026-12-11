package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p25 extends gk5 {

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f13098o;

    public /* synthetic */ p25(int i) {
        this.f13098o = i;
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: b */
    public od1 mo4223b(Context context, Looper looper, kz0 kz0Var, Object obj, ee1 ee1Var, fe1 fe1Var) {
        switch (this.f13098o) {
            case 0:
                kz0Var.getClass();
                Integer num = (Integer) kz0Var.f9550v;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new t24(context, looper, kz0Var, bundle, ee1Var, fe1Var);
            case 1:
                obj.getClass();
                throw new ClassCastException();
            case 4:
                return new s55(context, looper, kz0Var, (C2659pg) obj, ee1Var, fe1Var);
            case 6:
                return new l55(context, looper, kz0Var, (GoogleSignInOptions) obj, ee1Var, fe1Var);
            case 10:
                return new gx5(context, looper, 51, kz0Var, ee1Var, fe1Var, 0);
            case 11:
                return new r36(context, looper, 148, kz0Var, ee1Var, fe1Var, 0);
            default:
                return super.mo4223b(context, looper, kz0Var, obj, ee1Var, fe1Var);
        }
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: c */
    public od1 mo4224c(Context context, Looper looper, kz0 kz0Var, Object obj, ee1 ee1Var, fe1 fe1Var) {
        switch (this.f13098o) {
            case 2:
                return new e35(context, looper, 449, kz0Var, ee1Var, fe1Var, 0);
            case 3:
                return new x45(context, looper, kz0Var, (uc4) obj, ee1Var, fe1Var);
            case 4:
            case 6:
            default:
                return super.mo4224c(context, looper, kz0Var, obj, ee1Var, fe1Var);
            case 5:
                return new w55(context, looper, kz0Var, ee1Var, fe1Var);
            case 7:
                return new h55(context, looper, kz0Var, ee1Var, fe1Var);
            case 8:
                return new ib6(context, looper, 126, kz0Var, ee1Var, fe1Var, 0);
            case 9:
                return new mn5(context, looper, 457, kz0Var, ee1Var, fe1Var, 0);
        }
    }

    @Override // p000.gk5
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ List mo4225m() {
        switch (this.f13098o) {
            case 6:
                return Collections.EMPTY_LIST;
            default:
                return super.mo4225m();
        }
    }
}
