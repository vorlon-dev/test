package io.flutter.embedding.engine;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.webkit.ProxyConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import p000.gu0;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class ShorebirdHttpClient {
    private static final int IDLE_TIMEOUT_MS = 60000;
    static final int INVALID_REQUEST = 5;
    private static final int MAX_REDIRECTS = 10;

    /* JADX INFO: renamed from: OK */
    static final int f7335OK = 0;
    static final int PROTOCOL_ERROR = 3;
    static final int TLS_ERROR = 2;
    static final int TRANSPORT_ERROR = 1;
    private static final String USER_AGENT = "Shorebird-Updater";
    private static final ScheduledThreadPoolExecutor deadlines = newDeadlineExecutor();
    private InputStream body;
    private HttpURLConnection connection;
    private ScheduledFuture<?> deadline;
    private final long deadlineNanos;
    String error;
    String[] headers;
    int status;
    private final int timeoutMs;
    int result = 0;
    private volatile boolean timedOut = false;

    private ShorebirdHttpClient(int i) {
        this.timeoutMs = i;
        this.deadlineNanos = TimeUnit.MILLISECONDS.toNanos(i) + System.nanoTime();
    }

    private static String describe(Throwable th) {
        StringBuilder sb = new StringBuilder(th.toString());
        int i = 0;
        for (Throwable cause = th.getCause(); cause != null && i < 4; cause = cause.getCause()) {
            String message = cause.getMessage();
            if (message == null || sb.indexOf(message) < 0) {
                sb.append("; caused by ");
                sb.append(cause);
            }
            i++;
        }
        return sb.toString();
    }

    private void fail(Throwable th, boolean z) {
        if (!this.timedOut) {
            fail(resultFor(th, z), describe(th));
        } else {
            fail(1, n32.m7630f(this.timeoutMs, " ms.", new StringBuilder("The request timed out after ")));
        }
    }

    private int idleTimeoutMs() throws IOException {
        if (this.timeoutMs == 0) {
            return 60000;
        }
        long jNanoTime = (this.deadlineNanos - System.nanoTime()) / 1000000;
        if (jNanoTime > 0) {
            return (int) Math.min(jNanoTime, 60000L);
        }
        this.timedOut = true;
        gu0.m4318i("timed out");
        return 0;
    }

    private void invalid(String str) {
        fail(5, str);
    }

    private static boolean isHeaderText(String str, boolean z) {
        if (str == null) {
            return false;
        }
        if (str.isEmpty()) {
            return z;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\r' || cCharAt == '\n' || cCharAt == 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean isHttpScheme(URL url) {
        return isHttps(url) || url.getProtocol().equalsIgnoreCase(ProxyConfig.MATCH_HTTP);
    }

    private static boolean isHttps(URL url) {
        return url.getProtocol().equalsIgnoreCase(ProxyConfig.MATCH_HTTPS);
    }

    private static boolean isRedirect(int i) {
        return i == 301 || i == 302 || i == 303 || i == 307 || i == 308;
    }

    private static boolean isReservedHeader(String str) {
        String[] strArr = {"Host", RtspHeaders.CONTENT_LENGTH, "Transfer-Encoding", RtspHeaders.CONNECTION};
        for (int i = 0; i < 4; i++) {
            if (strArr[i].equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$newDeadlineExecutor$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "ShorebirdHttpDeadline");
        thread.setDaemon(true);
        return thread;
    }

    private static ScheduledThreadPoolExecutor newDeadlineExecutor() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC1604b());
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setKeepAliveTime(30L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    public static ShorebirdHttpClient open(String str, String str2, String[] strArr, byte[] bArr, int i) {
        ShorebirdHttpClient shorebirdHttpClient = new ShorebirdHttpClient(i);
        shorebirdHttpClient.send(str, str2, strArr, bArr);
        return shorebirdHttpClient;
    }

    private static String[] responseHeaders(HttpURLConnection httpURLConnection) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null && !entry.getKey().regionMatches(true, 0, "X-Android-", 0, 10)) {
                for (String str : entry.getValue()) {
                    if (str != null) {
                        arrayList.add(entry.getKey());
                        arrayList.add(str);
                    }
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private static int resultFor(Throwable th, boolean z) {
        if (!(th instanceof SSLHandshakeException) && !(th instanceof SSLPeerUnverifiedException)) {
            return (!(th instanceof ProtocolException) || z) ? 1 : 3;
        }
        do {
            th = th.getCause();
            if (th == null) {
                return 2;
            }
            if (th instanceof SocketException) {
                break;
            }
        } while (!(th instanceof EOFException));
        return 1;
    }

    private void send(String str, String str2, String[] strArr, byte[] bArr) {
        URL url;
        if (!str.equals("GET") && !str.equals(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST)) {
            invalid("The method is not GET or POST.");
            return;
        }
        if (str.equals("GET") && bArr != null && bArr.length > 0) {
            invalid("A GET request has a body.");
            return;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap.put(RtspHeaders.USER_AGENT, USER_AGENT);
        treeMap.put(RtspHeaders.ACCEPT, "*/*");
        treeMap.put("Accept-Encoding", "identity");
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 < strArr.length) {
                String str3 = strArr[i];
                String str4 = strArr[i2];
                if (!isHeaderText(str3, false) || !isHeaderText(str4, true) || str3.indexOf(58) >= 0 || isReservedHeader(str3)) {
                    invalid("A request header is not valid.");
                    return;
                } else {
                    treeMap.put(str3, str4);
                    i += 2;
                }
            } else {
                try {
                    URL url2 = new URL(str2);
                    if (!isHttpScheme(url2) || url2.getHost().isEmpty()) {
                        invalid("The URL is not an absolute http or https URL.");
                        return;
                    }
                    int i3 = this.timeoutMs;
                    if (i3 > 0) {
                        this.deadline = deadlines.schedule(new Runnable() { // from class: io.flutter.embedding.engine.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f7336a.timeOut();
                            }
                        }, i3, TimeUnit.MILLISECONDS);
                    }
                    boolean zEquals = str.equals("GET");
                    int i4 = 0;
                    while (true) {
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
                            synchronized (this) {
                                this.connection = httpURLConnection;
                            }
                            if (this.timedOut) {
                                httpURLConnection.disconnect();
                                throw new IOException("timed out");
                            }
                            int iIdleTimeoutMs = idleTimeoutMs();
                            httpURLConnection.setConnectTimeout(iIdleTimeoutMs);
                            httpURLConnection.setReadTimeout(iIdleTimeoutMs);
                            httpURLConnection.setInstanceFollowRedirects(false);
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.setRequestMethod(str);
                            for (Map.Entry entry : treeMap.entrySet()) {
                                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                            if (!zEquals) {
                                byte[] bArr2 = bArr == null ? new byte[0] : bArr;
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setFixedLengthStreamingMode(bArr2.length);
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                try {
                                    outputStream.write(bArr2);
                                    outputStream.close();
                                } catch (Throwable th) {
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            }
                            this.status = httpURLConnection.getResponseCode();
                            if (this.timedOut) {
                                throw new IOException("timed out");
                            }
                            int i5 = this.status;
                            if (i5 < 100 || i5 > 599) {
                                fail(3, "The response had no valid HTTP status.");
                                return;
                            }
                            String headerField = httpURLConnection.getHeaderField(RtspHeaders.LOCATION);
                            if (!zEquals || !isRedirect(this.status) || headerField == null) {
                                this.headers = responseHeaders(httpURLConnection);
                                try {
                                    this.body = this.status >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                                    return;
                                } catch (IOException e) {
                                    e = e;
                                    fail(e, true);
                                    return;
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    fail(e, true);
                                    return;
                                }
                            }
                            try {
                                url = new URL(url2, headerField);
                            } catch (MalformedURLException unused) {
                                url = null;
                            }
                            if (i4 >= 10 || url == null || !isHttpScheme(url) || url.getHost().isEmpty() || (isHttps(url2) && !isHttps(url))) {
                                httpURLConnection.disconnect();
                                fail(3, "Too many redirects, or a redirect to an unsupported or less secure URL.");
                                return;
                            } else {
                                httpURLConnection.disconnect();
                                i4++;
                                url2 = url;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            fail(e, false);
                            return;
                        } catch (RuntimeException e4) {
                            e = e4;
                            fail(e, false);
                            return;
                        }
                    }
                } catch (MalformedURLException unused2) {
                    invalid("The URL is not an absolute http or https URL.");
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void timeOut() {
        HttpURLConnection httpURLConnection;
        this.timedOut = true;
        synchronized (this) {
            httpURLConnection = this.connection;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public void close() {
        HttpURLConnection httpURLConnection;
        ScheduledFuture<?> scheduledFuture = this.deadline;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        synchronized (this) {
            httpURLConnection = this.connection;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public int read(byte[] bArr) {
        InputStream inputStream;
        if (this.result == 0 && (inputStream = this.body) != null) {
            try {
                int i = inputStream.read(bArr);
                if (this.timedOut) {
                    throw new IOException("timed out");
                }
                return i;
            } catch (IOException | RuntimeException e) {
                fail(e, true);
            }
        }
        return -1;
    }

    private void fail(int i, String str) {
        if (this.result == 0) {
            this.result = i;
            this.error = str;
        }
        close();
    }
}
