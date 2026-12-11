package io.flutter.plugins.firebase.auth;

import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import p000.C0522cg;
import p000.InterfaceC2792sg;
import p000.ab3;
import p000.ba0;
import p000.bb3;
import p000.bg5;
import p000.bn2;
import p000.d41;
import p000.f55;
import p000.i01;
import p000.i95;
import p000.j01;
import p000.kx4;
import p000.l95;
import p000.ld5;
import p000.lh0;
import p000.m21;
import p000.n91;
import p000.n95;
import p000.nc5;
import p000.pi5;
import p000.q26;
import p000.rj4;
import p000.si0;
import p000.sj4;
import p000.uk5;
import p000.w11;
import p000.wa3;
import p000.ym2;
import p000.zm2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseMultiFactor implements MultiFactorUserHostApi, MultiFactoResolverHostApi {
    public static final Companion Companion = new Companion(null);
    private static final Map<String, Map<String, ym2>> multiFactorUserMap = new HashMap();
    private static final Map<String, bn2> multiFactorSessionMap = new HashMap();
    private static final Map<String, bg5> multiFactorResolverMap = new HashMap();
    private static final Map<String, zm2> multiFactorAssertionMap = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enrollPhone$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enrollTotp$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSession$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        bn2 bn2Var = (bn2) task.getResult();
        String string = UUID.randomUUID().toString();
        string.getClass();
        multiFactorSessionMap.put(string, bn2Var);
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new InternalMultiFactorSession(string))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resolveSignIn$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        PigeonParser pigeonParser = PigeonParser.INSTANCE;
        Object result = task.getResult();
        result.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseAuthResult((InterfaceC2792sg) result))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unenroll$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorUserHostApi
    public void enrollPhone(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalPhoneMultiFactorAssertion internalPhoneMultiFactorAssertion, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        internalPhoneMultiFactorAssertion.getClass();
        n91Var.getClass();
        try {
            getAppMultiFactor(authPigeonFirebaseApp).mo7183a(new ab3(wa3.m10965l(internalPhoneMultiFactorAssertion.getVerificationId(), internalPhoneMultiFactorAssertion.getVerificationCode())), str).addOnCompleteListener(new d41(16, n91Var));
        } catch (w11 e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorUserHostApi
    public void enrollTotp(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        try {
            ym2 appMultiFactor = getAppMultiFactor(authPigeonFirebaseApp);
            zm2 zm2Var = multiFactorAssertionMap.get(str);
            if (zm2Var != null) {
                appMultiFactor.mo7183a(zm2Var, str2).addOnCompleteListener(new d41(15, n91Var));
            } else {
                C0522cg.m1953m("Required value was null.");
            }
        } catch (w11 e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    public final ym2 getAppMultiFactor(AuthPigeonFirebaseApp authPigeonFirebaseApp) throws w11 {
        authPigeonFirebaseApp.getClass();
        m21 currentUserFromPigeon = FlutterFirebaseAuthUser.Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            throw new w11("No user is signed in");
        }
        Map<String, Map<String, ym2>> map = multiFactorUserMap;
        String appName = authPigeonFirebaseApp.getAppName();
        Map<String, ym2> map2 = map.get(appName);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(appName, map2);
        }
        Map<String, ym2> map3 = map2;
        i95 i95Var = (i95) currentUserFromPigeon;
        String str = i95Var.f7079b.f8444a;
        ym2 ld5Var = map3.get(str);
        if (ld5Var == null) {
            ld5Var = new ld5(i95Var);
            map3.put(str, ld5Var);
        }
        return ld5Var;
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorUserHostApi
    public void getEnrolledFactors(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        ArrayList arrayList;
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        try {
            ym2 appMultiFactor = getAppMultiFactor(authPigeonFirebaseApp);
            PigeonParser pigeonParser = PigeonParser.INSTANCE;
            uk5 uk5Var = ((ld5) appMultiFactor).f9841a.f7076A;
            if (uk5Var != null) {
                arrayList = new ArrayList();
                Iterator it = uk5Var.f17063a.iterator();
                while (it.hasNext()) {
                    arrayList.add((bb3) it.next());
                }
                Iterator it2 = uk5Var.f17064b.iterator();
                while (it2.hasNext()) {
                    arrayList.add((sj4) it2.next());
                }
            } else {
                arrayList = new ArrayList();
            }
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.multiFactorInfoToPigeon(arrayList))));
        } catch (w11 e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorUserHostApi
    public void getSession(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        try {
            ld5 ld5Var = (ld5) getAppMultiFactor(authPigeonFirebaseApp);
            i95 i95Var = ld5Var.f9841a;
            i95Var.getClass();
            FirebaseAuth.getInstance(C0618a.m2197f(i95Var.f7080c)).m2230p(i95Var, false).continueWithTask(new f55(ld5Var, 5)).addOnCompleteListener(new d41(13, n91Var));
        } catch (w11 e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactoResolverHostApi
    public void resolveSignIn(String str, InternalPhoneMultiFactorAssertion internalPhoneMultiFactorAssertion, String str2, n91 n91Var) {
        Task taskM6982B;
        str.getClass();
        n91Var.getClass();
        bg5 bg5Var = multiFactorResolverMap.get(str);
        if (bg5Var == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.parserExceptionToFlutter(new Exception("Resolver not found"))))));
            return;
        }
        zm2 ab3Var = internalPhoneMultiFactorAssertion != null ? new ab3(wa3.m10965l(internalPhoneMultiFactorAssertion.getVerificationId(), internalPhoneMultiFactorAssertion.getVerificationCode())) : multiFactorAssertionMap.get(str2);
        ab3Var.getClass();
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(bg5Var.f1530c));
        pi5 pi5Var = bg5Var.f1529b;
        i95 i95Var = bg5Var.f1532e;
        C0618a c0618a = firebaseAuth.f2655a;
        kx4 kx4Var = firebaseAuth.f2659e;
        lh0.m7228k(pi5Var);
        if (ab3Var instanceof ab3) {
            String str3 = pi5Var.f13474b;
            lh0.m7225h(str3);
            j01 j01Var = new j01(firebaseAuth);
            kx4Var.getClass();
            nc5.m7719a();
            n95 n95Var = new n95((ab3) ab3Var, str3, (String) null);
            n95Var.m11241e(c0618a);
            n95Var.f18865e = j01Var;
            if (i95Var != null) {
                n95Var.f18864d = i95Var;
            }
            taskM6982B = kx4Var.m6982B(n95Var);
        } else {
            if (!(ab3Var instanceof rj4)) {
                C0522cg.m1952l("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
                return;
            }
            String str4 = pi5Var.f13474b;
            lh0.m7225h(str4);
            String str5 = firebaseAuth.f2665k;
            j01 j01Var2 = new j01(firebaseAuth);
            kx4Var.getClass();
            n95 n95Var2 = new n95((rj4) ab3Var, str4, str5);
            n95Var2.m11241e(c0618a);
            n95Var2.f18865e = j01Var2;
            if (i95Var != null) {
                n95Var2.f18864d = i95Var;
            }
            taskM6982B = kx4Var.m6982B(n95Var2);
        }
        taskM6982B.continueWithTask(new l95(bg5Var, 1)).addOnCompleteListener(new d41(14, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorUserHostApi
    public void unenroll(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        try {
            ld5 ld5Var = (ld5) getAppMultiFactor(authPigeonFirebaseApp);
            ld5Var.getClass();
            lh0.m7225h(str);
            i95 i95Var = ld5Var.f9841a;
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(i95Var.f7080c));
            firebaseAuth.getClass();
            lh0.m7225h(str);
            kx4 kx4Var = firebaseAuth.f2659e;
            C0618a c0618a = firebaseAuth.f2655a;
            String str2 = firebaseAuth.f2665k;
            i01 i01Var = new i01(firebaseAuth, 0);
            kx4Var.getClass();
            n95 n95Var = new n95(i95Var.f7078a.m10377j(), str, str2);
            n95Var.m11241e(c0618a);
            n95Var.f18864d = i95Var;
            n95Var.f18865e = i01Var;
            n95Var.m11242g(i01Var);
            kx4Var.m6982B(n95Var).continueWithTask(new q26(1)).addOnCompleteListener(new d41(12, n91Var));
        } catch (w11 e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.parserExceptionToFlutter(e)))));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Map<String, zm2> getMultiFactorAssertionMap() {
            return FlutterFirebaseMultiFactor.multiFactorAssertionMap;
        }

        public final Map<String, bg5> getMultiFactorResolverMap() {
            return FlutterFirebaseMultiFactor.multiFactorResolverMap;
        }

        public final Map<String, bn2> getMultiFactorSessionMap() {
            return FlutterFirebaseMultiFactor.multiFactorSessionMap;
        }

        public final Map<String, Map<String, ym2>> getMultiFactorUserMap() {
            return FlutterFirebaseMultiFactor.multiFactorUserMap;
        }

        private Companion() {
        }
    }
}
