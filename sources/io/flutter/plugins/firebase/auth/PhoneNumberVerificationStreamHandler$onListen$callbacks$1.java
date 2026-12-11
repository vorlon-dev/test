package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;
import java.util.Locale;
import p000.a11;
import p000.v74;
import p000.wa3;
import p000.ya3;
import p000.za3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PhoneNumberVerificationStreamHandler$onListen$callbacks$1 extends za3 {
    final /* synthetic */ PhoneNumberVerificationStreamHandler this$0;

    public PhoneNumberVerificationStreamHandler$onListen$callbacks$1(PhoneNumberVerificationStreamHandler phoneNumberVerificationStreamHandler) {
        this.this$0 = phoneNumberVerificationStreamHandler;
    }

    @Override // p000.za3
    public void onCodeAutoRetrievalTimeOut(String str) {
        str.getClass();
        HashMap map = new HashMap();
        map.put(Constants.VERIFICATION_ID, str);
        map.put("name", "Auth#phoneCodeAutoRetrievalTimeout");
        EventChannel.EventSink eventSink = this.this$0.eventSink;
        if (eventSink != null) {
            eventSink.success(map);
        }
    }

    @Override // p000.za3
    public void onCodeSent(String str, ya3 ya3Var) {
        str.getClass();
        ya3Var.getClass();
        int iHashCode = ya3Var.hashCode();
        PhoneNumberVerificationStreamHandler.forceResendingTokens.put(Integer.valueOf(iHashCode), ya3Var);
        HashMap map = new HashMap();
        map.put(Constants.VERIFICATION_ID, str);
        map.put(Constants.FORCE_RESENDING_TOKEN, Integer.valueOf(iHashCode));
        map.put("name", "Auth#phoneCodeSent");
        EventChannel.EventSink eventSink = this.this$0.eventSink;
        if (eventSink != null) {
            eventSink.success(map);
        }
    }

    @Override // p000.za3
    public void onVerificationCompleted(wa3 wa3Var) {
        wa3Var.getClass();
        int iHashCode = wa3Var.hashCode();
        this.this$0.onCredentialsListener.onCredentialsReceived(wa3Var);
        HashMap map = new HashMap();
        map.put(Constants.TOKEN, Integer.valueOf(iHashCode));
        String str = wa3Var.f18182b;
        if (str != null) {
            map.put(Constants.SMS_CODE, str);
        }
        map.put("name", "Auth#phoneVerificationCompleted");
        EventChannel.EventSink eventSink = this.this$0.eventSink;
        if (eventSink != null) {
            eventSink.success(map);
        }
    }

    @Override // p000.za3
    public void onVerificationFailed(a11 a11Var) {
        a11Var.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        FlutterError flutterError = FlutterFirebaseAuthPluginException.INSTANCE.parserExceptionToFlutter(a11Var);
        String strM10603Q0 = v74.m10603Q0(flutterError.getCode(), "ERROR_", "");
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = strM10603Q0.toLowerCase(locale);
        lowerCase.getClass();
        map2.put("code", v74.m10603Q0(lowerCase, "_", "-"));
        map2.put("message", flutterError.getMessage());
        map2.put("details", flutterError.getDetails());
        map.put("error", map2);
        map.put("name", "Auth#phoneVerificationFailed");
        EventChannel.EventSink eventSink = this.this$0.eventSink;
        if (eventSink != null) {
            eventSink.success(map);
        }
    }
}
