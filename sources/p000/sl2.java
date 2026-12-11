package p000;

import com.google.protobuf.CodedInputStream;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sl2 {

    /* JADX INFO: renamed from: a */
    public final rl2 f15522a;

    /* JADX INFO: renamed from: b */
    public final String f15523b;

    /* JADX INFO: renamed from: c */
    public final String f15524c;

    /* JADX INFO: renamed from: d */
    public final ih3 f15525d;

    /* JADX INFO: renamed from: e */
    public final ih3 f15526e;

    /* JADX INFO: renamed from: f */
    public final boolean f15527f;

    public sl2(rl2 rl2Var, String str, ih3 ih3Var, ih3 ih3Var2, boolean z) {
        new AtomicReferenceArray(2);
        jd1.m6448t(rl2Var, "type");
        this.f15522a = rl2Var;
        jd1.m6448t(str, "fullMethodName");
        this.f15523b = str;
        int iLastIndexOf = str.lastIndexOf(47);
        this.f15524c = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        jd1.m6448t(ih3Var, "requestMarshaller");
        this.f15525d = ih3Var;
        jd1.m6448t(ih3Var2, "responseMarshaller");
        this.f15526e = ih3Var2;
        this.f15527f = z;
    }

    /* JADX INFO: renamed from: a */
    public static String m9859a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        jd1.m6448t(str, "fullServiceName");
        sb.append(str);
        sb.append("/");
        jd1.m6448t(str2, "methodName");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static C2635p m9860b() {
        C2635p c2635p = new C2635p();
        c2635p.f13039b = null;
        c2635p.f13040c = null;
        return c2635p;
    }

    /* JADX INFO: renamed from: c */
    public final MessageLite m9861c(InputStream inputStream) {
        byte[] bArr;
        ih3 ih3Var = this.f15526e;
        if (!(inputStream instanceof hh3)) {
            ih3Var.getClass();
        } else if (((hh3) inputStream).f6617b == ih3Var.f7219a) {
            try {
                MessageLite messageLite = ((hh3) inputStream).f6616a;
                if (messageLite != null) {
                    return messageLite;
                }
                throw new IllegalStateException("message not available");
            } catch (IllegalStateException unused) {
            }
        }
        CodedInputStream codedInputStreamNewInstance = null;
        try {
            if (inputStream instanceof g52) {
                int iAvailable = inputStream.available();
                if (iAvailable > 0 && iAvailable <= 4194304) {
                    ThreadLocal threadLocal = ih3.f7218d;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i = iAvailable;
                    while (i > 0) {
                        int i2 = inputStream.read(bArr, iAvailable - i, i);
                        if (i2 == -1) {
                            break;
                        }
                        i -= i2;
                    }
                    if (i != 0) {
                        throw new RuntimeException("size inaccurate: " + iAvailable + " != " + (iAvailable - i));
                    }
                    codedInputStreamNewInstance = CodedInputStream.newInstance(bArr, 0, iAvailable);
                } else if (iAvailable == 0) {
                    return ih3Var.f7220b;
                }
            }
            if (codedInputStreamNewInstance == null) {
                codedInputStreamNewInstance = CodedInputStream.newInstance(inputStream);
            }
            codedInputStreamNewInstance.setSizeLimit(Integer.MAX_VALUE);
            int i3 = ih3Var.f7221c;
            if (i3 >= 0) {
                codedInputStreamNewInstance.setRecursionLimit(i3);
            }
            try {
                MessageLite messageLite2 = (MessageLite) ih3Var.f7219a.parseFrom(codedInputStreamNewInstance, jh3.f8456a);
                try {
                    codedInputStreamNewInstance.checkLastTagWas(0);
                    return messageLite2;
                } catch (InvalidProtocolBufferException e) {
                    e.setUnfinishedMessage(messageLite2);
                    throw e;
                }
            } catch (InvalidProtocolBufferException e2) {
                throw j64.f8226n.m6334h("Invalid protobuf byte sequence").m6333g(e2).m6330a();
            }
        } catch (IOException e3) {
            qg1.m9205m(e3);
            return null;
        }
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f15523b, "fullMethodName");
        u11VarM9565A.m10230b(this.f15522a, "type");
        u11VarM9565A.m10231c("idempotent", false);
        u11VarM9565A.m10231c("safe", false);
        u11VarM9565A.m10231c("sampledToLocalTracing", this.f15527f);
        u11VarM9565A.m10230b(this.f15525d, "requestMarshaller");
        u11VarM9565A.m10230b(this.f15526e, "responseMarshaller");
        u11VarM9565A.m10230b(null, "schemaDescriptor");
        u11VarM9565A.f16666b = true;
        return u11VarM9565A.toString();
    }
}
