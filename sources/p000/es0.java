package p000;

import java.io.IOException;
import kotlin.Unit;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class es0 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4547a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4548b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4549c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f4550d;

    public /* synthetic */ es0(int i, String str, fs0 fs0Var) {
        this.f4548b = i;
        this.f4549c = str;
        this.f4550d = fs0Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f4547a;
        Object obj = this.f4550d;
        int i2 = this.f4548b;
        Object obj2 = this.f4549c;
        switch (i) {
            case 0:
                String str = (String) obj2;
                fs0 fs0Var = (fs0) obj;
                ww3[] ww3VarArr = new ww3[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    ww3VarArr[i3] = t93.m9970e(str + '.' + fs0Var.f19607e[i3], d84.f3512r, new ww3[0]);
                }
                return ww3VarArr;
            default:
                Http2Connection http2Connection = (Http2Connection) obj2;
                ErrorCode errorCode = (ErrorCode) obj;
                Http2Connection.Companion companion = Http2Connection.Companion;
                try {
                    http2Connection.f12530M.m8473Q(i2, errorCode);
                    break;
                } catch (IOException e) {
                    ErrorCode errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.m8447b(errorCode2, errorCode2, e);
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ es0(Http2Connection http2Connection, int i, ErrorCode errorCode) {
        this.f4549c = http2Connection;
        this.f4548b = i;
        this.f4550d = errorCode;
    }
}
