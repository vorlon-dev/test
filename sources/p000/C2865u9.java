package p000;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: u9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2865u9 extends Exception {

    @Deprecated
    protected final Status mStatus;

    public C2865u9(Status status) {
        int i = status.f2424a;
        String str = status.f2425b;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2 + String.valueOf(str).length());
        sb.append(i);
        sb.append(": ");
        sb.append(str);
        super(sb.toString());
        this.mStatus = status;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.f2424a;
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.f2425b;
    }
}
