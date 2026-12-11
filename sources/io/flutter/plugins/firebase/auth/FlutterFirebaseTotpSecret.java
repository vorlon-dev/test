package io.flutter.plugins.firebase.auth;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import kotlin.Result;
import kotlin.Unit;
import p000.C0522cg;
import p000.i95;
import p000.jm5;
import p000.lh0;
import p000.m21;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseTotpSecret implements MultiFactorTotpSecretHostApi {
    @Override // io.flutter.plugins.firebase.auth.MultiFactorTotpSecretHostApi
    public void generateQrCodeUrl(String str, String str2, String str3, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        jm5 jm5Var = FlutterFirebaseTotpMultiFactor.Companion.getMultiFactorSecret().get(str);
        if (jm5Var == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        if (str2 != null && str3 != null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(jm5Var.m6549a(str2, str3))));
            return;
        }
        FirebaseAuth firebaseAuth = jm5Var.f8574g;
        m21 m21VarM2218d = firebaseAuth.m2218d();
        lh0.m7229l(m21VarM2218d, "Current user cannot be null, since user is required to be logged in to enroll for TOTP MFA.");
        String str4 = ((i95) m21VarM2218d).f7079b.f8449f;
        lh0.m7226i(str4, "Email cannot be empty, since verified email is required to use MFA.");
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(jm5Var.m6549a(str4, firebaseAuth.f2655a.getName()))));
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorTotpSecretHostApi
    public void openInOtpApp(String str, String str2, n91 n91Var) {
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        jm5 jm5Var = FlutterFirebaseTotpMultiFactor.Companion.getMultiFactorSecret().get(str);
        if (jm5Var == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        FirebaseAuth firebaseAuth = jm5Var.f8574g;
        lh0.m7226i(str2, "qrCodeUrl cannot be empty.");
        try {
            C0618a c0618a = firebaseAuth.f2655a;
            c0618a.m2200a();
            c0618a.f2641a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)).addFlags(268435456));
        } catch (ActivityNotFoundException unused) {
            C0618a c0618a2 = firebaseAuth.f2655a;
            c0618a2.m2200a();
            c0618a2.f2641a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=otpauth&c=apps")).addFlags(268435456));
        }
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
    }
}
