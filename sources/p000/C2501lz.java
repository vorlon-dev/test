package p000;

import android.service.credentials.ClearCredentialStateRequest;

/* JADX INFO: renamed from: lz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2501lz {
    /* JADX INFO: renamed from: a */
    public static vh3 m7353a(ClearCredentialStateRequest clearCredentialStateRequest) {
        String packageName = clearCredentialStateRequest.getCallingAppInfo().getPackageName();
        packageName.getClass();
        clearCredentialStateRequest.getCallingAppInfo().getSigningInfo().getClass();
        clearCredentialStateRequest.getCallingAppInfo().getOrigin();
        if (packageName.length() > 0) {
            return new vh3();
        }
        C0522cg.m1952l("packageName must not be empty");
        return null;
    }
}
