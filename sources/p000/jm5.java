package p000;

import com.google.firebase.auth.FirebaseAuth;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jm5 {

    /* JADX INFO: renamed from: a */
    public final String f8568a;

    /* JADX INFO: renamed from: b */
    public final String f8569b;

    /* JADX INFO: renamed from: c */
    public final int f8570c;

    /* JADX INFO: renamed from: d */
    public final int f8571d;

    /* JADX INFO: renamed from: e */
    public final long f8572e;

    /* JADX INFO: renamed from: f */
    public final String f8573f;

    /* JADX INFO: renamed from: g */
    public final FirebaseAuth f8574g;

    public jm5(String str, String str2, int i, int i2, long j, String str3, FirebaseAuth firebaseAuth) {
        lh0.m7226i(str3, "sessionInfo cannot be empty.");
        lh0.m7229l(firebaseAuth, "firebaseAuth cannot be null.");
        lh0.m7226i(str, "sharedSecretKey cannot be empty. This is required to generate QR code URL.");
        this.f8568a = str;
        lh0.m7226i(str2, "hashAlgorithm cannot be empty.");
        this.f8569b = str2;
        this.f8570c = i;
        this.f8571d = i2;
        this.f8572e = j;
        this.f8573f = str3;
        this.f8574g = firebaseAuth;
    }

    /* JADX INFO: renamed from: a */
    public final String m6549a(String str, String str2) {
        lh0.m7226i(str, "accountName cannot be empty.");
        lh0.m7226i(str2, "issuer cannot be empty.");
        StringBuilder sbM10666s = vc4.m10666s("otpauth://totp/", str2, ServerSentEventKt.COLON, str, "?secret=");
        ba0.m1356B(sbM10666s, this.f8568a, "&issuer=", str2, "&algorithm=");
        sbM10666s.append(this.f8569b);
        sbM10666s.append("&digits=");
        sbM10666s.append(this.f8570c);
        return sbM10666s.toString();
    }
}
