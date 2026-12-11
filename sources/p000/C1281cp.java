package p000;

import android.os.Bundle;
import android.service.credentials.BeginGetCredentialOption;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.CallingAppInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: cp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1281cp {
    /* JADX INFO: renamed from: a */
    public static C0488bp m2758a(BeginGetCredentialRequest beginGetCredentialRequest) throws u81 {
        AbstractC3100zo c1449fp;
        AbstractC3100zo c1540hp;
        ArrayList arrayList = new ArrayList();
        List<BeginGetCredentialOption> beginGetCredentialOptions = beginGetCredentialRequest.getBeginGetCredentialOptions();
        beginGetCredentialOptions.getClass();
        Iterator<T> it = beginGetCredentialOptions.iterator();
        while (true) {
            if (!it.hasNext()) {
                CallingAppInfo callingAppInfo = beginGetCredentialRequest.getCallingAppInfo();
                if (callingAppInfo != null) {
                    String packageName = callingAppInfo.getPackageName();
                    packageName.getClass();
                    callingAppInfo.getSigningInfo().getClass();
                    callingAppInfo.getOrigin();
                    if (packageName.length() <= 0) {
                        C0522cg.m1952l("packageName must not be empty");
                        return null;
                    }
                }
                return new C0488bp();
            }
            BeginGetCredentialOption beginGetCredentialOption = (BeginGetCredentialOption) it.next();
            C3054yo c3054yo = AbstractC3100zo.Companion;
            String id = beginGetCredentialOption.getId();
            id.getClass();
            String type = beginGetCredentialOption.getType();
            type.getClass();
            Bundle candidateQueryData = beginGetCredentialOption.getCandidateQueryData();
            candidateQueryData.getClass();
            c3054yo.getClass();
            if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                C1540hp.Companion.getClass();
                ArrayList<String> stringArrayList = candidateQueryData.getStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS");
                if (stringArrayList != null) {
                    h10.m4391g1(stringArrayList);
                }
                c1540hp = new C1540hp();
            } else {
                if (type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    C2376jp.Companion.getClass();
                    try {
                        String string = candidateQueryData.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                        candidateQueryData.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                        string.getClass();
                        c1449fp = new C2376jp();
                        mo3.Companion.getClass();
                        if (string.length() == 0) {
                            break;
                        }
                        try {
                            new JSONObject(string);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        throw new u81();
                    }
                } else {
                    c1449fp = new C1449fp();
                    if (id.length() <= 0) {
                        C0522cg.m1952l("id should not be empty");
                        return null;
                    }
                    if (type.length() <= 0) {
                        C0522cg.m1952l("type should not be empty");
                        return null;
                    }
                }
                c1540hp = c1449fp;
            }
            arrayList.add(c1540hp);
        }
        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
    }
}
