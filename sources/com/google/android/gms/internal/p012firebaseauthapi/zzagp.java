package com.google.android.gms.internal.p012firebaseauthapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import java.util.regex.Matcher;
import p000.lh0;
import p000.vc5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class zzagp extends BroadcastReceiver {
    private final String zza;
    private final /* synthetic */ C0535a zzb;

    public zzagp(C0535a c0535a, String str) {
        Objects.requireNonNull(c0535a);
        this.zzb = c0535a;
        this.zza = str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).f2424a == 0) {
                String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                vc5 vc5Var = (vc5) this.zzb.f2447c.get(this.zza);
                if (vc5Var == null) {
                    C0535a.f2444e.m11951c("Verification code received with no active retrieval session.", new Object[0]);
                } else {
                    Matcher matcher = C0535a.f2443d.matcher(str);
                    String strGroup = matcher.find() ? matcher.group() : null;
                    vc5Var.f17587e = strGroup;
                    if (strGroup == null) {
                        C0535a.f2444e.m11951c("Unable to extract verification code.", new Object[0]);
                    } else if (!lh0.m7219T(vc5Var.f17586d)) {
                        C0535a.m2043d(this.zzb, this.zza);
                    }
                }
            }
            context.getApplicationContext().unregisterReceiver(this);
        }
    }
}
