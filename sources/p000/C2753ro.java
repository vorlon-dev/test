package p000;

import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.CallingAppInfo;
import org.json.JSONObject;

/* JADX INFO: renamed from: ro */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2753ro {
    /* JADX INFO: renamed from: a */
    public static AbstractC2710qo m9616a(BeginCreateCredentialRequest beginCreateCredentialRequest) {
        try {
            String type = beginCreateCredentialRequest.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != -543568185) {
                if (iHashCode == -95037569 && type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    C2968wo c2968wo = C3010xo.Companion;
                    Bundle data = beginCreateCredentialRequest.getData();
                    data.getClass();
                    CallingAppInfo callingAppInfo = beginCreateCredentialRequest.getCallingAppInfo();
                    if (callingAppInfo != null) {
                        String packageName = callingAppInfo.getPackageName();
                        packageName.getClass();
                        callingAppInfo.getSigningInfo().getClass();
                        callingAppInfo.getOrigin();
                        if (packageName.length() <= 0) {
                            throw new IllegalArgumentException("packageName must not be empty");
                        }
                    }
                    c2968wo.getClass();
                    try {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                        data.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                        string.getClass();
                        C3010xo c3010xo = new C3010xo();
                        mo3.Companion.getClass();
                        if (string.length() != 0) {
                            try {
                                new JSONObject(string);
                                data.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", string);
                                return c3010xo;
                            } catch (Exception unused) {
                            }
                        }
                        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
                    } catch (Exception unused2) {
                        throw new u81();
                    }
                }
            } else if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                C2880uo c2880uo = C2926vo.Companion;
                beginCreateCredentialRequest.getData().getClass();
                CallingAppInfo callingAppInfo2 = beginCreateCredentialRequest.getCallingAppInfo();
                if (callingAppInfo2 != null) {
                    String packageName2 = callingAppInfo2.getPackageName();
                    packageName2.getClass();
                    callingAppInfo2.getSigningInfo().getClass();
                    callingAppInfo2.getOrigin();
                    if (packageName2.length() <= 0) {
                        throw new IllegalArgumentException("packageName must not be empty");
                    }
                }
                c2880uo.getClass();
                try {
                    return new C2926vo();
                } catch (Exception unused3) {
                    throw new u81();
                }
            }
            String type2 = beginCreateCredentialRequest.getType();
            type2.getClass();
            Bundle data2 = beginCreateCredentialRequest.getData();
            data2.getClass();
            CallingAppInfo callingAppInfo3 = beginCreateCredentialRequest.getCallingAppInfo();
            if (callingAppInfo3 != null) {
                String packageName3 = callingAppInfo3.getPackageName();
                packageName3.getClass();
                callingAppInfo3.getSigningInfo().getClass();
                callingAppInfo3.getOrigin();
                if (packageName3.length() <= 0) {
                    throw new IllegalArgumentException("packageName must not be empty");
                }
            }
            return new C2841to(type2, data2);
        } catch (u81 unused4) {
            String type3 = beginCreateCredentialRequest.getType();
            type3.getClass();
            Bundle data3 = beginCreateCredentialRequest.getData();
            data3.getClass();
            CallingAppInfo callingAppInfo4 = beginCreateCredentialRequest.getCallingAppInfo();
            if (callingAppInfo4 != null) {
                String packageName4 = callingAppInfo4.getPackageName();
                packageName4.getClass();
                callingAppInfo4.getSigningInfo().getClass();
                callingAppInfo4.getOrigin();
                if (packageName4.length() <= 0) {
                    C0522cg.m1952l("packageName must not be empty");
                    return null;
                }
            }
            return new C2841to(type3, data3);
        }
    }
}
