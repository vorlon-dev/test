package io.flutter.plugins.firebase.auth;

import android.app.Activity;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p000.C0522cg;
import p000.bb3;
import p000.bn2;
import p000.lh0;
import p000.o60;
import p000.pi5;
import p000.si0;
import p000.wa3;
import p000.xa3;
import p000.ya3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PhoneNumberVerificationStreamHandler implements EventChannel.StreamHandler {
    public static final Companion Companion = new Companion(null);
    private static final HashMap<Integer, ya3> forceResendingTokens = new HashMap<>();
    private final AtomicReference<Activity> activityRef;
    private String autoRetrievedSmsCodeForTesting;
    private EventChannel.EventSink eventSink;
    private final FirebaseAuth firebaseAuth;
    private Integer forceResendingToken;
    private final bb3 multiFactorInfo;
    private final bn2 multiFactorSession;
    private final OnCredentialsListener onCredentialsListener;
    private final String phoneNumber;
    private final int timeout;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface OnCredentialsListener {
        void onCredentialsReceived(wa3 wa3Var);
    }

    public PhoneNumberVerificationStreamHandler(Activity activity, AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalVerifyPhoneNumberRequest internalVerifyPhoneNumberRequest, bn2 bn2Var, bb3 bb3Var, OnCredentialsListener onCredentialsListener) {
        authPigeonFirebaseApp.getClass();
        internalVerifyPhoneNumberRequest.getClass();
        onCredentialsListener.getClass();
        this.multiFactorSession = bn2Var;
        this.multiFactorInfo = bb3Var;
        this.onCredentialsListener = onCredentialsListener;
        AtomicReference<Activity> atomicReference = new AtomicReference<>(null);
        this.activityRef = atomicReference;
        this.firebaseAuth = FlutterFirebaseAuthPlugin.Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        this.phoneNumber = internalVerifyPhoneNumberRequest.getPhoneNumber();
        this.timeout = Math.toIntExact(internalVerifyPhoneNumberRequest.getTimeout());
        this.autoRetrievedSmsCodeForTesting = internalVerifyPhoneNumberRequest.getAutoRetrievedSmsCodeForTesting();
        Long forceResendingToken = internalVerifyPhoneNumberRequest.getForceResendingToken();
        this.forceResendingToken = forceResendingToken != null ? Integer.valueOf(Math.toIntExact(forceResendingToken.longValue())) : null;
        atomicReference.set(activity);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.eventSink = null;
        this.activityRef.set(null);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        ya3 ya3Var;
        eventSink.getClass();
        this.eventSink = eventSink;
        PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$1 = new PhoneNumberVerificationStreamHandler$onListen$callbacks$1(this);
        String str = this.autoRetrievedSmsCodeForTesting;
        if (str != null) {
            o60 o60Var = this.firebaseAuth.f2661g;
            o60Var.f11634c = this.phoneNumber;
            o60Var.f11635d = str;
        }
        FirebaseAuth firebaseAuth = this.firebaseAuth;
        lh0.m7228k(firebaseAuth);
        Activity activity = this.activityRef.get();
        Activity activity2 = activity != null ? activity : null;
        String str2 = this.phoneNumber;
        String str3 = str2 != null ? str2 : null;
        bn2 bn2Var = this.multiFactorSession;
        bn2 bn2Var2 = bn2Var != null ? bn2Var : null;
        bb3 bb3Var = this.multiFactorInfo;
        bb3 bb3Var2 = bb3Var != null ? bb3Var : null;
        long j = ((long) this.timeout) / 1000;
        Long lValueOf = Long.valueOf(j);
        Integer num = this.forceResendingToken;
        ya3 ya3Var2 = (num == null || (ya3Var = forceResendingTokens.get(num)) == null) ? null : ya3Var;
        Executor executor = firebaseAuth.f2680z;
        if (j < 0 || j > 120) {
            C0522cg.m1952l("We only support 0-120 seconds for sms-auto-retrieval timeout");
            return;
        }
        if (bn2Var2 == null) {
            lh0.m7226i(str3, "The given phoneNumber is empty. Please set a non-empty phone number with #setPhoneNumber()");
            lh0.m7222e("A phoneMultiFactorInfo must be set for second factor sign-in.", bb3Var2 == null);
        } else if (((pi5) bn2Var2).f13473a != null) {
            lh0.m7225h(str3);
            lh0.m7222e("Invalid MultiFactorSession - use the getSession method in MultiFactorResolver to get a valid sign-in session.", bb3Var2 == null);
        } else {
            lh0.m7222e("A phoneMultiFactorInfo must be set for second factor sign-in.", bb3Var2 != null);
            lh0.m7222e("A phone number must not be set for MFA sign-in. A PhoneMultiFactorInfo should be set instead.", str3 == null);
        }
        FirebaseAuth.m2211r(new xa3(firebaseAuth, lValueOf, phoneNumberVerificationStreamHandler$onListen$callbacks$1, executor, str3, activity2, ya3Var2, bn2Var2, bb3Var2));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
