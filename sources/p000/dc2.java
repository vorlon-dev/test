package p000;

import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dc2 {

    /* JADX INFO: renamed from: a */
    public final nm1 f3586a;

    public dc2(nm1 nm1Var) {
        nm1Var.getClass();
        this.f3586a = nm1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3038a(z80 z80Var) {
        cc2 cc2Var;
        String str;
        c93[] c93VarArr;
        dc2 dc2Var;
        String str2;
        c93[] c93VarArr2;
        if (z80Var instanceof cc2) {
            cc2Var = (cc2) z80Var;
            int i = cc2Var.f2174v;
            if ((i & Integer.MIN_VALUE) != 0) {
                cc2Var.f2174v = i - Integer.MIN_VALUE;
            } else {
                cc2Var = new cc2(this, z80Var);
            }
        } else {
            cc2Var = new cc2(this, z80Var);
        }
        Object obj = cc2Var.f2172e;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = cc2Var.f2174v;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c93[] c93VarArr3 = new c93[11];
            cc2Var.f2168a = this;
            cc2Var.f2169b = c93VarArr3;
            cc2Var.f2170c = c93VarArr3;
            cc2Var.f2171d = "ossdk.install_id";
            cc2Var.f2174v = 1;
            dd2 dd2Var = ((ld2) this.f3586a).f9811f;
            dd2Var.getClass();
            try {
                SharedPreferences sharedPreferencesM3050a = dd2Var.m3050a();
                String string = sharedPreferencesM3050a != null ? sharedPreferencesM3050a.getString("PREFS_OS_INSTALL_ID", "InstallId-Null") : null;
                str = string == null ? "InstallId-Null" : string;
            } catch (Exception unused) {
                str = "InstallId-NotFound";
            }
            if (str == coroutine_suspended) {
                return coroutine_suspended;
            }
            c93VarArr = c93VarArr3;
            obj = str;
            dc2Var = this;
            str2 = "ossdk.install_id";
            c93VarArr2 = c93VarArr;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = cc2Var.f2171d;
            c93VarArr = cc2Var.f2170c;
            c93VarArr2 = cc2Var.f2169b;
            dc2Var = cc2Var.f2168a;
            AbstractC2425a.m6890b(obj);
        }
        c93VarArr[0] = new c93(str2, obj);
        nm1 nm1Var = dc2Var.f3586a;
        ld2 ld2Var = (ld2) nm1Var;
        c93VarArr2[1] = new c93("ossdk.sdk_base", ld2Var.f9812g);
        c93VarArr2[2] = new c93("ossdk.sdk_base_version", ld2Var.f9813h);
        c93VarArr2[3] = new c93("ossdk.kmp_version", "v0.6.0");
        c93VarArr2[4] = new c93("ossdk.app_package_id", ld2Var.f9807b);
        c93VarArr2[5] = new c93("ossdk.app_version", ld2Var.f9808c);
        c93VarArr2[6] = new c93("device.manufacturer", ld2Var.f9814i);
        c93VarArr2[7] = new c93("device.model.identifier", ld2Var.f9815j);
        c93VarArr2[8] = new c93("os.name", ld2Var.f9816k);
        c93VarArr2[9] = new c93("os.version", ld2Var.f9817l);
        c93VarArr2[10] = new c93("os.build_id", ld2Var.f9818m);
        LinkedHashMap linkedHashMapM6507M = jh2.m6507M(c93VarArr2);
        ld2 ld2Var2 = (ld2) nm1Var;
        String str3 = ld2Var2.f9819n;
        Set set = ac2.f192a;
        if (str3 != null) {
            linkedHashMapM6507M.put("ossdk.sdk_wrapper", str3);
        }
        String str4 = ld2Var2.f9820o;
        if (str4 != null) {
            linkedHashMapM6507M.put("ossdk.sdk_wrapper_version", str4);
        }
        String str5 = ld2Var2.f9821p;
        if (str5 != null && !o74.m7986g1(str5)) {
            linkedHashMapM6507M.put("ossdk.kotlin_version", str5);
        }
        for (Map.Entry entry : ld2Var2.f9822q.entrySet()) {
            String str6 = (String) entry.getKey();
            String str7 = (String) entry.getValue();
            str6.getClass();
            String string2 = o74.m7974G1(str6).toString();
            while (v74.m10604R0(string2, "ossdk.", false)) {
                string2 = o74.m7974G1(string2.substring(6)).toString();
            }
            if (string2.length() != 0 && !ac2.f192a.contains(string2) && str7 != null && !o74.m7986g1(str7)) {
                linkedHashMapM6507M.put("ossdk.".concat(string2), str7);
            }
        }
        return jh2.m6514T(linkedHashMapM6507M);
    }
}
