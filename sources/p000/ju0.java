package p000;

import android.util.Log;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ju0 {

    /* JADX INFO: renamed from: a */
    public final int f8704a;

    /* JADX INFO: renamed from: b */
    public final int f8705b;

    /* JADX INFO: renamed from: c */
    public final long f8706c;

    /* JADX INFO: renamed from: d */
    public final byte[] f8707d;

    public ju0(long j, byte[] bArr, int i, int i2) {
        this.f8704a = i;
        this.f8705b = i2;
        this.f8706c = j;
        this.f8707d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static ju0 m6583a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[nu0.f11361E[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new ju0(byteBufferWrap.array(), 4, 1);
    }

    /* JADX INFO: renamed from: b */
    public static ju0 m6584b(lu0 lu0Var, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[nu0.f11361E[5]]);
        byteBufferWrap.order(byteOrder);
        lu0 lu0Var2 = new lu0[]{lu0Var}[0];
        byteBufferWrap.putInt((int) lu0Var2.f10182a);
        byteBufferWrap.putInt((int) lu0Var2.f10183b);
        return new ju0(byteBufferWrap.array(), 5, 1);
    }

    /* JADX INFO: renamed from: c */
    public static ju0 m6585c(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[nu0.f11361E[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i}[0]);
        return new ju0(byteBufferWrap.array(), 3, 1);
    }

    /* JADX INFO: renamed from: d */
    public final double m6586d(ByteOrder byteOrder) throws Throwable {
        Object objM6589g = m6589g(byteOrder);
        if (objM6589g == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objM6589g instanceof String) {
            return Double.parseDouble((String) objM6589g);
        }
        if (objM6589g instanceof long[]) {
            long[] jArr = (long[]) objM6589g;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM6589g instanceof int[]) {
            int[] iArr = (int[]) objM6589g;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM6589g instanceof double[]) {
            double[] dArr = (double[]) objM6589g;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM6589g instanceof lu0[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        lu0[] lu0VarArr = (lu0[]) objM6589g;
        if (lu0VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        lu0 lu0Var = lu0VarArr[0];
        return lu0Var.f10182a / lu0Var.f10183b;
    }

    /* JADX INFO: renamed from: e */
    public final int m6587e(ByteOrder byteOrder) {
        Object objM6589g = m6589g(byteOrder);
        if (objM6589g == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objM6589g instanceof String) {
            return Integer.parseInt((String) objM6589g);
        }
        if (objM6589g instanceof long[]) {
            long[] jArr = (long[]) objM6589g;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM6589g instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objM6589g;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* JADX INFO: renamed from: f */
    public final String m6588f(ByteOrder byteOrder) throws Throwable {
        Object objM6589g = m6589g(byteOrder);
        if (objM6589g == null) {
            return null;
        }
        if (objM6589g instanceof String) {
            return (String) objM6589g;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objM6589g instanceof long[]) {
            long[] jArr = (long[]) objM6589g;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM6589g instanceof int[]) {
            int[] iArr = (int[]) objM6589g;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM6589g instanceof double[]) {
            double[] dArr = (double[]) objM6589g;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objM6589g instanceof lu0[])) {
            return null;
        }
        lu0[] lu0VarArr = (lu0[]) objM6589g;
        while (i < lu0VarArr.length) {
            sb.append(lu0VarArr[i].f10182a);
            sb.append('/');
            sb.append(lu0VarArr[i].f10183b);
            i++;
            if (i != lu0VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:17:0x0032 */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [lu0[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [lu0[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    /* JADX INFO: renamed from: g */
    public final Serializable m6589g(ByteOrder byteOrder) throws Throwable {
        iu0 iu0Var;
        InputStream inputStream;
        String str;
        byte b;
        ?? r13;
        byte[] bArr = this.f8707d;
        InputStream inputStream2 = null;
        try {
            try {
                iu0Var = new iu0(bArr);
                try {
                    iu0Var.f7532c = byteOrder;
                    int i = this.f8704a;
                    int length = 0;
                    int i2 = this.f8705b;
                    switch (i) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                str = new String(bArr, nu0.f11370N);
                                try {
                                    iu0Var.close();
                                    return str;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                iu0Var.close();
                                return str2;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return str2;
                            }
                        case 2:
                        case 7:
                            if (i2 >= nu0.f11362F.length) {
                                int i3 = 0;
                                while (true) {
                                    byte[] bArr2 = nu0.f11362F;
                                    if (i3 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i3] == bArr2[i3]) {
                                        i3++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    str = sb.toString();
                                    iu0Var.close();
                                    return str;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            str = sb.toString();
                            iu0Var.close();
                            return str;
                        case 3:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = iu0Var.readUnsignedShort();
                                length++;
                            }
                            try {
                                iu0Var.close();
                                return r13;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return r13;
                            }
                        case 4:
                            r13 = new long[i2];
                            while (length < i2) {
                                r13[length] = ((long) iu0Var.readInt()) & KeyboardMap.kValueMask;
                                length++;
                            }
                            iu0Var.close();
                            return r13;
                        case 5:
                            r13 = new lu0[i2];
                            while (length < i2) {
                                r13[length] = new lu0(((long) iu0Var.readInt()) & KeyboardMap.kValueMask, ((long) iu0Var.readInt()) & KeyboardMap.kValueMask);
                                length++;
                            }
                            iu0Var.close();
                            return r13;
                        case 8:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = iu0Var.readShort();
                                length++;
                            }
                            iu0Var.close();
                            return r13;
                        case 9:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = iu0Var.readInt();
                                length++;
                            }
                            iu0Var.close();
                            return r13;
                        case 10:
                            r13 = new lu0[i2];
                            while (length < i2) {
                                r13[length] = new lu0(iu0Var.readInt(), iu0Var.readInt());
                                length++;
                            }
                            iu0Var.close();
                            return r13;
                        case 11:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = iu0Var.readFloat();
                                length++;
                            }
                            iu0Var.close();
                            return r13;
                        case 12:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = iu0Var.readDouble();
                                length++;
                            }
                            iu0Var.close();
                            return r13;
                        default:
                            try {
                                iu0Var.close();
                                return null;
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                return null;
                            }
                    }
                } catch (IOException e5) {
                    e = e5;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (iu0Var != null) {
                        try {
                            iu0Var.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e7) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            iu0Var = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(nu0.f11360D[this.f8704a]);
        sb.append(", data length:");
        return n32.m7630f(this.f8707d.length, ")", sb);
    }

    public ju0(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }
}
