package com.zen.music.zenmusic;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.EventChannel;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import p000.RunnableC1480gg;
import p000.RunnableC2780s6;
import p000.c93;
import p000.jh2;
import p000.nl4;
import p000.nz1;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DiagnosticsLogCapture {
    public static final DiagnosticsLogCapture INSTANCE = new DiagnosticsLogCapture();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static volatile Process process;
    private static volatile Thread thread;

    /* JADX INFO: renamed from: com.zen.music.zenmusic.DiagnosticsLogCapture$register$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C12581 implements EventChannel.StreamHandler {
        private volatile EventChannel.EventSink sink;

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onListen$lambda$0(int i, C12581 c12581) {
            EventChannel.EventSink eventSink;
            try {
                Process processStart = new ProcessBuilder("logcat", "-v", "brief", "--pid=" + i).redirectErrorStream(true).start();
                DiagnosticsLogCapture.process = processStart;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        return;
                    }
                    nl4 brief = DiagnosticsLogCapture.INSTANCE.parseBrief(line);
                    if (brief != null && !nz1.m7903b(brief.f11263b, "flutter") && (eventSink = c12581.sink) != null) {
                        DiagnosticsLogCapture.mainHandler.post(new RunnableC2780s6(26, eventSink, brief));
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onListen$lambda$0$0(EventChannel.EventSink eventSink, nl4 nl4Var) {
            eventSink.success(jh2.m6506L(new c93("level", nl4Var.f11262a), new c93("tag", nl4Var.f11263b), new c93("message", nl4Var.f11264c)));
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onCancel(Object obj) {
            this.sink = null;
            DiagnosticsLogCapture.INSTANCE.stop();
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onListen(Object obj, EventChannel.EventSink eventSink) {
            DiagnosticsLogCapture.INSTANCE.stop();
            this.sink = eventSink;
            Thread thread = new Thread(new RunnableC1480gg(Process.myPid(), this));
            thread.setDaemon(true);
            thread.setName("DiagLogcat");
            thread.start();
            DiagnosticsLogCapture.thread = thread;
        }
    }

    private DiagnosticsLogCapture() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nl4 parseBrief(String str) {
        int iM7983d1;
        int iM7984e1;
        if (str.length() < 8) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (!o74.m7976W0("VDIWEF", cCharAt) || (iM7983d1 = o74.m7983d1(str, '/', 0, 6)) != 1) {
            return null;
        }
        int iM7983d2 = o74.m7983d1(str, '(', iM7983d1, 4);
        int iM7983d3 = o74.m7983d1(str, ')', iM7983d2, 4);
        if (iM7983d2 <= iM7983d1 || iM7983d3 <= iM7983d2 || (iM7984e1 = o74.m7984e1(str, ": ", iM7983d3, false, 4)) <= iM7983d3) {
            return null;
        }
        String string = o74.m7974G1(str.substring(iM7983d1 + 1, iM7983d2)).toString();
        String strSubstring = str.substring(iM7984e1 + 2);
        if (string.length() == 0) {
            return null;
        }
        return new nl4(String.valueOf(cCharAt), string, strSubstring);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stop() {
        try {
            Process process2 = process;
            if (process2 != null) {
                process2.destroy();
            }
        } catch (Throwable unused) {
        }
        process = null;
        Thread thread2 = thread;
        if (thread2 != null) {
            thread2.interrupt();
        }
        thread = null;
    }

    public final void register(FlutterEngine flutterEngine) {
        flutterEngine.getClass();
        new EventChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "zen/diag_logs").setStreamHandler(new C12581());
    }
}
