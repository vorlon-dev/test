package p000;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n50 extends l50 {

    /* JADX INFO: renamed from: d */
    public final boolean f10975d;

    public n50(uy1 uy1Var, boolean z) {
        super(uy1Var, 0);
        this.f10975d = z;
    }

    @Override // p000.l50
    /* JADX INFO: renamed from: b */
    public final void mo7094b(byte b) {
        if (this.f10975d) {
            mo7099j(String.valueOf(b & 255));
            return;
        }
        String strValueOf = String.valueOf(b & 255);
        strValueOf.getClass();
        ((uy1) this.f9679c).mo4286i(strValueOf);
    }

    @Override // p000.l50
    /* JADX INFO: renamed from: f */
    public final void mo7096f(int i) {
        if (this.f10975d) {
            mo7099j(Long.toString(((long) i) & KeyboardMap.kValueMask, 10));
            return;
        }
        String string = Long.toString(((long) i) & KeyboardMap.kValueMask, 10);
        string.getClass();
        ((uy1) this.f9679c).mo4286i(string);
    }

    @Override // p000.l50
    /* JADX INFO: renamed from: h */
    public final void mo7097h(long j) {
        boolean z = this.f10975d;
        int i = 63;
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (z) {
            if (j != 0) {
                if (j > 0) {
                    str = Long.toString(j, 10);
                } else {
                    char[] cArr = new char[64];
                    long j2 = (j >>> 1) / 5;
                    cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
                    while (j2 > 0) {
                        i--;
                        cArr[i] = Character.forDigit((int) (j2 % 10), 10);
                        j2 /= 10;
                    }
                    str = new String(cArr, i, 64 - i);
                }
            }
            mo7099j(str);
            return;
        }
        if (j != 0) {
            if (j > 0) {
                str = Long.toString(j, 10);
            } else {
                char[] cArr2 = new char[64];
                long j3 = (j >>> 1) / 5;
                cArr2[63] = Character.forDigit((int) (j - (j3 * 10)), 10);
                while (j3 > 0) {
                    i--;
                    cArr2[i] = Character.forDigit((int) (j3 % 10), 10);
                    j3 /= 10;
                }
                str = new String(cArr2, i, 64 - i);
            }
        }
        str.getClass();
        ((uy1) this.f9679c).mo4286i(str);
    }

    @Override // p000.l50
    /* JADX INFO: renamed from: i */
    public final void mo7098i(short s) {
        if (this.f10975d) {
            mo7099j(String.valueOf(s & 65535));
            return;
        }
        String strValueOf = String.valueOf(s & 65535);
        strValueOf.getClass();
        ((uy1) this.f9679c).mo4286i(strValueOf);
    }
}
