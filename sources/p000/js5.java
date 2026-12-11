package p000;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.google.android.gms.measurement.internal.C0538b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class js5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8683a = 1;

    /* JADX INFO: renamed from: b */
    public final URL f8684b;

    /* JADX INFO: renamed from: c */
    public final byte[] f8685c;

    /* JADX INFO: renamed from: d */
    public final String f8686d;

    /* JADX INFO: renamed from: e */
    public final Map f8687e;

    /* JADX INFO: renamed from: f */
    public final Object f8688f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ xj0 f8689v;

    public js5(ls5 ls5Var, String str, URL url, byte[] bArr, Map map, gs5 gs5Var) {
        Objects.requireNonNull(ls5Var);
        this.f8689v = ls5Var;
        lh0.m7225h(str);
        lh0.m7228k(url);
        this.f8684b = url;
        this.f8685c = bArr;
        this.f8688f = gs5Var;
        this.f8686d = str;
        this.f8687e = map;
    }

    /* JADX INFO: renamed from: a */
    public void m6581a(int i, IOException iOException, byte[] bArr, Map map) {
        au5 au5Var = ((gu5) ((iy5) this.f8689v).f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new j81(this, i, iOException, bArr, map));
    }

    /* JADX WARN: Code duplicated, block: B:164:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:174:0x0302  */
    /* JADX WARN: Code duplicated, block: B:177:0x02af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x02ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0158  */
    /* JADX WARN: Code duplicated, block: B:91:0x017c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [js5] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.Map] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        int responseCode;
        HttpURLConnection httpURLConnection;
        IOException iOException;
        Map map;
        yr5 yr5Var;
        au5 au5Var;
        InputStream inputStream;
        Throwable th2;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection2;
        ?? r7;
        IOException iOException2;
        OutputStream outputStream2;
        ?? r6;
        String str;
        Object obj;
        String str2;
        InputStream inputStream2;
        Object obj2 = this.f8688f;
        int i = this.f8683a;
        String str3 = RtspHeaders.CONTENT_ENCODING;
        byte[] bArr = this.f8685c;
        Map map2 = this.f8687e;
        URL url = this.f8684b;
        xj0 xj0Var = this.f8689v;
        int responseCode2 = 0;
        String str4 = this.f8686d;
        switch (i) {
            case 0:
                OutputStream outputStream3 = null;
                Map map3 = null;
                outputStream = null;
                outputStream3 = null;
                outputStream = null;
                outputStream3 = null;
                OutputStream outputStream4 = null;
                ls5 ls5Var = (ls5) xj0Var;
                gu5 gu5Var = (gu5) ls5Var.f19021a;
                gu5 gu5Var2 = (gu5) ls5Var.f19021a;
                au5 au5Var2 = gu5Var.f6171v;
                gu5.m4323m(au5Var2);
                au5Var2.m1244S();
                try {
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setDefaultUseCaches(false);
                    gu5Var2.getClass();
                    httpURLConnection.setConnectTimeout(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    if (map2 != null) {
                        try {
                            for (Map.Entry entry : map2.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        } catch (IOException e) {
                            iOException = e;
                            responseCode = 0;
                            map = null;
                            if (outputStream4 != null) {
                                try {
                                    outputStream4.close();
                                } catch (IOException e2) {
                                    cs5 cs5Var = gu5Var2.f6170f;
                                    gu5.m4323m(cs5Var);
                                    cs5Var.f3248f.m12037c(cs5.m2778W(str4), e2, "Error closing HTTP compressed POST connection output stream. appId");
                                }
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            au5Var = gu5Var2.f6171v;
                            gu5.m4323m(au5Var);
                            yr5Var = new yr5(this.f8686d, (gs5) obj2, responseCode, iOException, (byte[]) null, map);
                            au5Var.m1249X(yr5Var);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            responseCode = 0;
                            th = th;
                            if (outputStream3 != null) {
                                try {
                                    outputStream3.close();
                                } catch (IOException e3) {
                                    cs5 cs5Var2 = gu5Var2.f6170f;
                                    gu5.m4323m(cs5Var2);
                                    cs5Var2.f3248f.m12037c(cs5.m2778W(str4), e3, "Error closing HTTP compressed POST connection output stream. appId");
                                }
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            au5 au5Var3 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var3);
                            au5Var3.m1249X(new yr5(this.f8686d, (gs5) obj2, responseCode, (IOException) null, (byte[]) null, map3));
                            throw th;
                        }
                    }
                    if (bArr != null) {
                        d46 d46Var = ls5Var.f17438b.f2489v;
                        C0538b.m2059U(d46Var);
                        byte[] bArrM2901y0 = d46Var.m2901y0(bArr);
                        cs5 cs5Var3 = gu5Var2.f6170f;
                        gu5.m4323m(cs5Var3);
                        zr5 zr5Var = cs5Var3.f3244C;
                        int length = bArrM2901y0.length;
                        zr5Var.m12036b(Integer.valueOf(length), "Uploading data. size");
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.addRequestProperty(RtspHeaders.CONTENT_ENCODING, "gzip");
                        httpURLConnection.setFixedLengthStreamingMode(length);
                        httpURLConnection.connect();
                        OutputStream outputStream5 = httpURLConnection.getOutputStream();
                        try {
                            outputStream5.write(bArrM2901y0);
                            outputStream5.close();
                        } catch (IOException e4) {
                            iOException = e4;
                            responseCode = 0;
                            map = null;
                            outputStream4 = outputStream5;
                            if (outputStream4 != null) {
                                outputStream4.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            au5Var = gu5Var2.f6171v;
                            gu5.m4323m(au5Var);
                            yr5Var = new yr5(this.f8686d, (gs5) obj2, responseCode, iOException, (byte[]) null, map);
                            au5Var.m1249X(yr5Var);
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            responseCode = 0;
                            outputStream3 = outputStream5;
                            httpURLConnection = httpURLConnection;
                            th = th;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            au5 au5Var4 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var4);
                            au5Var4.m1249X(new yr5(this.f8686d, (gs5) obj2, responseCode, (IOException) null, (byte[]) null, map3));
                            throw th;
                        }
                    }
                    responseCode = httpURLConnection.getResponseCode();
                    try {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    byte[] bArr2 = new byte[1024];
                                    while (true) {
                                        int i2 = inputStream.read(bArr2);
                                        if (i2 <= 0) {
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            inputStream.close();
                                            httpURLConnection.disconnect();
                                            au5Var = gu5Var2.f6171v;
                                            gu5.m4323m(au5Var);
                                            yr5Var = new yr5(this.f8686d, (gs5) obj2, responseCode, (IOException) null, byteArray, headerFields);
                                            au5Var.m1249X(yr5Var);
                                            return;
                                        }
                                        byteArrayOutputStream.write(bArr2, 0, i2);
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                inputStream = null;
                            }
                        } catch (IOException e5) {
                            iOException = e5;
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            au5Var = gu5Var2.f6171v;
                            gu5.m4323m(au5Var);
                            yr5Var = new yr5(this.f8686d, (gs5) obj2, responseCode, iOException, (byte[]) null, map);
                            break;
                        } catch (Throwable th7) {
                            th = th7;
                            httpURLConnection = httpURLConnection;
                            th = th;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            au5 au5Var5 = gu5Var2.f6171v;
                            gu5.m4323m(au5Var5);
                            au5Var5.m1249X(new yr5(this.f8686d, (gs5) obj2, responseCode, (IOException) null, (byte[]) null, map3));
                            throw th;
                        }
                    } catch (IOException e6) {
                        iOException = e6;
                        map = null;
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        au5Var = gu5Var2.f6171v;
                        gu5.m4323m(au5Var);
                        yr5Var = new yr5(this.f8686d, (gs5) obj2, responseCode, iOException, (byte[]) null, map);
                        break;
                    } catch (Throwable th8) {
                        th = th8;
                        th = th;
                        if (outputStream3 != null) {
                            outputStream3.close();
                            break;
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        au5 au5Var6 = gu5Var2.f6171v;
                        gu5.m4323m(au5Var6);
                        au5Var6.m1249X(new yr5(this.f8686d, (gs5) obj2, responseCode, (IOException) null, (byte[]) null, map3));
                        throw th;
                    }
                } catch (IOException e7) {
                    iOException = e7;
                    responseCode = 0;
                    httpURLConnection = null;
                    map = null;
                } catch (Throwable th9) {
                    th = th9;
                    responseCode = 0;
                    httpURLConnection = null;
                    map3 = null;
                }
                break;
            default:
                iy5 iy5Var = (iy5) xj0Var;
                gu5 gu5Var3 = (gu5) iy5Var.f19021a;
                gu5 gu5Var4 = (gu5) iy5Var.f19021a;
                au5 au5Var7 = gu5Var3.f6171v;
                gu5.m4323m(au5Var7);
                au5Var7.m1244S();
                try {
                    URLConnection uRLConnectionOpenConnection2 = url.openConnection();
                    if (!(uRLConnectionOpenConnection2 instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection2;
                    httpURLConnection2.setDefaultUseCaches(false);
                    gu5Var4.getClass();
                    httpURLConnection2.setConnectTimeout(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);
                    httpURLConnection2.setReadTimeout(61000);
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setDoInput(true);
                    if (map2 != null) {
                        try {
                            try {
                                for (Map.Entry entry2 : map2.entrySet()) {
                                    httpURLConnection2.addRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                outputStream = null;
                                obj = null;
                                th2 = th;
                                r7 = obj;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e8) {
                                        cs5 cs5Var4 = gu5Var4.f6170f;
                                        gu5.m4323m(cs5Var4);
                                        cs5Var4.f3248f.m12037c(cs5.m2778W(str4), e8, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                m6581a(responseCode2, null, null, r7);
                                throw th2;
                            }
                        } catch (IOException e9) {
                            e = e9;
                            str = null;
                            iOException2 = e;
                            outputStream2 = null;
                            r6 = str;
                            if (outputStream2 != null) {
                                try {
                                    outputStream2.close();
                                } catch (IOException e10) {
                                    cs5 cs5Var5 = gu5Var4.f6170f;
                                    gu5.m4323m(cs5Var5);
                                    cs5Var5.f3248f.m12037c(cs5.m2778W(str4), e10, "Error closing HTTP compressed POST connection output stream. appId");
                                }
                                break;
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            m6581a(responseCode2, iOException2, null, r6);
                            return;
                        }
                    }
                    if (bArr != null) {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.close();
                            byteArrayOutputStream2.close();
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            cs5 cs5Var6 = gu5Var4.f6170f;
                            gu5.m4323m(cs5Var6);
                            zr5 zr5Var2 = cs5Var6.f3244C;
                            int length2 = byteArray2.length;
                            zr5Var2.m12036b(Integer.valueOf(length2), "Uploading data. size");
                            httpURLConnection2.setDoOutput(true);
                            httpURLConnection2.addRequestProperty(RtspHeaders.CONTENT_ENCODING, "gzip");
                            httpURLConnection2.setFixedLengthStreamingMode(length2);
                            httpURLConnection2.connect();
                            outputStream = httpURLConnection2.getOutputStream();
                            try {
                                outputStream.write(byteArray2);
                                outputStream.close();
                            } catch (IOException e11) {
                                iOException2 = e11;
                                outputStream2 = outputStream;
                                httpURLConnection2 = httpURLConnection2;
                                r6 = 0;
                                if (outputStream2 != null) {
                                    outputStream2.close();
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                m6581a(responseCode2, iOException2, null, r6);
                                return;
                            } catch (Throwable th11) {
                                th = th11;
                                httpURLConnection2 = httpURLConnection2;
                                obj = null;
                                th2 = th;
                                r7 = obj;
                                if (outputStream != null) {
                                    outputStream.close();
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                m6581a(responseCode2, null, null, r7);
                                throw th2;
                            }
                        } catch (IOException e12) {
                            cs5 cs5Var7 = gu5Var4.f6170f;
                            gu5.m4323m(cs5Var7);
                            cs5Var7.f3248f.m12036b(e12, "Failed to gzip post request content");
                            throw e12;
                        }
                    }
                    responseCode2 = httpURLConnection2.getResponseCode();
                    try {
                        try {
                            Map<String, List<String>> headerFields2 = httpURLConnection2.getHeaderFields();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                inputStream2 = httpURLConnection2.getInputStream();
                                try {
                                    byte[] bArr3 = new byte[1024];
                                    while (true) {
                                        int i3 = inputStream2.read(bArr3);
                                        if (i3 <= 0) {
                                            byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                                            inputStream2.close();
                                            httpURLConnection2.disconnect();
                                            m6581a(responseCode2, null, byteArray3, headerFields2);
                                            return;
                                        }
                                        byteArrayOutputStream3.write(bArr3, 0, i3);
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                inputStream2 = null;
                            }
                        } catch (IOException e13) {
                            e = e13;
                            str2 = null;
                            str = str2;
                            iOException2 = e;
                            outputStream2 = null;
                            r6 = str;
                            if (outputStream2 != null) {
                                outputStream2.close();
                                break;
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            m6581a(responseCode2, iOException2, null, r6);
                            return;
                        } catch (Throwable th14) {
                            th = th14;
                            responseCode2 = responseCode2;
                            outputStream = null;
                            obj = null;
                            th2 = th;
                            r7 = obj;
                            if (outputStream != null) {
                                outputStream.close();
                                break;
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            m6581a(responseCode2, null, null, r7);
                            throw th2;
                        }
                    } catch (IOException e14) {
                        e = e14;
                        str2 = str3;
                        str = str2;
                        iOException2 = e;
                        outputStream2 = null;
                        r6 = str;
                        if (outputStream2 != null) {
                            outputStream2.close();
                            break;
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        m6581a(responseCode2, iOException2, null, r6);
                        return;
                    } catch (Throwable th15) {
                        th = th15;
                        responseCode2 = responseCode2;
                        obj = RtspHeaders.CONTENT_ENCODING;
                        outputStream = null;
                        httpURLConnection2 = httpURLConnection2;
                        th2 = th;
                        r7 = obj;
                        if (outputStream != null) {
                            outputStream.close();
                            break;
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        m6581a(responseCode2, null, null, r7);
                        throw th2;
                    }
                } catch (IOException e15) {
                    iOException2 = e15;
                    outputStream2 = null;
                    httpURLConnection2 = null;
                } catch (Throwable th16) {
                    th2 = th16;
                    outputStream = null;
                    httpURLConnection2 = null;
                    r7 = 0;
                }
                break;
        }
    }

    public js5(iy5 iy5Var, String str, URL url, byte[] bArr, HashMap map, ey5 ey5Var) {
        Objects.requireNonNull(iy5Var);
        this.f8689v = iy5Var;
        lh0.m7225h(str);
        this.f8684b = url;
        this.f8685c = bArr;
        this.f8688f = ey5Var;
        this.f8686d = str;
        this.f8687e = map;
    }
}
