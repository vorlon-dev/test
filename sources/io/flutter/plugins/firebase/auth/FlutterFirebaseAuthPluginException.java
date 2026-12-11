package io.flutter.plugins.firebase.auth;

import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import p000.AbstractC2744rg;
import p000.b01;
import p000.bg5;
import p000.l21;
import p000.n01;
import p000.o74;
import p000.pi5;
import p000.r01;
import p000.s01;
import p000.u01;
import p000.v11;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseAuthPluginException {
    public static final FlutterFirebaseAuthPluginException INSTANCE = new FlutterFirebaseAuthPluginException();

    private FlutterFirebaseAuthPluginException() {
    }

    public final FlutterError alreadyLinkedProvider() {
        return new FlutterError("PROVIDER_ALREADY_LINKED", "User has already been linked to the given provider.", null);
    }

    public final FlutterError invalidCredential() {
        return new FlutterError("INVALID_CREDENTIAL", "The supplied auth credential is malformed, has expired or is not currently supported.", null);
    }

    public final FlutterError noSuchProvider() {
        return new FlutterError("NO_SUCH_PROVIDER", "User was not linked to an account with the given provider.", null);
    }

    public final FlutterError noUser() {
        return new FlutterError("NO_CURRENT_USER", "No user currently signed in.", null);
    }

    public final FlutterError parserExceptionToFlutter(Exception exc) {
        String str = "UNKNOWN";
        if (exc == null) {
            return new FlutterError("UNKNOWN", null, null);
        }
        String message = exc.getMessage();
        HashMap map = new HashMap();
        if (exc instanceof r01) {
            HashMap map2 = new HashMap();
            r01 r01Var = (r01) exc;
            bg5 bg5Var = r01Var.f14495b;
            bg5Var.getClass();
            ArrayList arrayListM1460i = bg5Var.m1460i();
            pi5 pi5Var = bg5Var.f1529b;
            pi5Var.getClass();
            String string = UUID.randomUUID().toString();
            string.getClass();
            FlutterFirebaseMultiFactor.Companion companion = FlutterFirebaseMultiFactor.Companion;
            companion.getMultiFactorSessionMap().put(string, pi5Var);
            String string2 = UUID.randomUUID().toString();
            string2.getClass();
            companion.getMultiFactorResolverMap().put(string2, bg5Var);
            List<List<Object>> listMultiFactorInfoToMap = PigeonParser.INSTANCE.multiFactorInfoToMap(arrayListM1460i);
            map2.put(Constants.APP_NAME, FirebaseAuth.getInstance(C0618a.m2197f(bg5Var.f1530c)).f2655a.getName());
            map2.put(Constants.MULTI_FACTOR_HINTS, listMultiFactorInfoToMap);
            map2.put(Constants.MULTI_FACTOR_SESSION_ID, string);
            map2.put(Constants.MULTI_FACTOR_RESOLVER_ID, string2);
            String str2 = r01Var.f10904a;
            str2.getClass();
            return new FlutterError(str2, r01Var.getLocalizedMessage(), map2);
        }
        if ((exc instanceof v11) || (exc.getCause() instanceof v11)) {
            return new FlutterError("network-request-failed", "A network error (such as timeout, interrupted connection or unreachable host) has occurred.", null);
        }
        if ((exc instanceof b01) || (exc.getCause() instanceof b01)) {
            return new FlutterError("api-not-available", "The requested API is not available.", null);
        }
        if ((exc instanceof l21) || (exc.getCause() instanceof l21)) {
            return new FlutterError("too-many-requests", "We have blocked all requests from this device due to unusual activity. Try again later.", null);
        }
        if (exc.getMessage() != null) {
            String message2 = exc.getMessage();
            message2.getClass();
            if (v74.m10604R0(message2, "Cannot create PhoneAuthCredential without either verificationProof", false)) {
                return new FlutterError("invalid-verification-code", "The verification ID used to create the phone auth credential is invalid.", null);
            }
        }
        if (message != null && o74.m7975V0(message, "User has already been linked to the given provider.", false)) {
            return alreadyLinkedProvider();
        }
        if (exc instanceof n01) {
            str = ((n01) exc).f10904a;
            str.getClass();
        }
        if (exc instanceof u01) {
            message = ((u01) exc).f16651b;
        }
        if (exc instanceof s01) {
            s01 s01Var = (s01) exc;
            String str3 = s01Var.f15103c;
            if (str3 != null) {
                map.put(Constants.EMAIL, str3);
            }
            AbstractC2744rg abstractC2744rg = s01Var.f15102b;
            if (abstractC2744rg != null) {
                map.put("authCredential", PigeonParser.INSTANCE.parseAuthCredential(abstractC2744rg));
            }
        }
        return new FlutterError(str, message, map);
    }
}
