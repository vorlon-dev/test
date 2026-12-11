package com.zen.music.zenmusic;

import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import kotlin.Unit;
import p000.AbstractC3062yw;
import p000.C2465le;
import p000.bz3;
import p000.is0;
import p000.l91;
import p000.lf2;
import p000.nz1;
import p000.ul2;
import p000.yl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ZenWallPlugin {
    private static final String CHANNEL = "zen/zenwall";
    public static final ZenWallPlugin INSTANCE = new ZenWallPlugin();
    private static final Handler main = new Handler(Looper.getMainLooper());

    private ZenWallPlugin() {
    }

    private final Bitmap bitmapFromImage(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(8000);
            httpURLConnection.setReadTimeout(8000);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestProperty(RtspHeaders.USER_AGENT, "Mozilla/5.0 (Linux; Android) ZenMusic");
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                AbstractC3062yw.m11776e(inputStream, null);
                return bitmapDecodeStream;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(inputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    private final Bitmap fitToScreen(Bitmap bitmap, MainActivity mainActivity) {
        DisplayMetrics displayMetrics = mainActivity.getResources().getDisplayMetrics();
        int iMin = Math.min(displayMetrics.widthPixels, 2560);
        if (iMin < 1) {
            iMin = 1;
        }
        int iMin2 = Math.min(displayMetrics.heightPixels, 2560);
        int i = iMin2 >= 1 ? iMin2 : 1;
        float f = iMin;
        float f2 = i;
        float fMax = Math.max(f / bitmap.getWidth(), f2 / bitmap.getHeight());
        float width = bitmap.getWidth() * fMax;
        float height = bitmap.getHeight() * fMax;
        float f3 = (f - width) / 2.0f;
        float f4 = (f2 - height) / 2.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, new RectF(f3, f4, width + f3, height + f4), new Paint(3));
        if (bitmap != bitmapCreateBitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    private final Bitmap frameFromCanvas(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(str, new HashMap());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(1000000L, 2);
                if (frameAtTime == null) {
                    frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
                }
                try {
                    mediaMetadataRetriever.release();
                    return frameAtTime;
                } catch (Exception unused) {
                    return frameAtTime;
                }
            } catch (Exception unused2) {
                return null;
            }
        } catch (Exception unused3) {
            mediaMetadataRetriever.release();
            return null;
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused4) {
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void register$lambda$0(MainActivity mainActivity, MethodCall methodCall, MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        if (!nz1.m7903b(methodCall.method, "set")) {
            result.notImplemented();
            return;
        }
        String str = (String) methodCall.argument(WebViewActivity.URL_EXTRA);
        Boolean bool = (Boolean) methodCall.argument("fromCanvas");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (str == null || str.length() == 0) {
            result.error("INVALID", "url missing", null);
        } else {
            new Thread(new bz3(zBooleanValue, str, mainActivity, result)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void register$lambda$0$0(boolean z, String str, MainActivity mainActivity, MethodChannel.Result result) {
        yl3 yl3Var = new yl3();
        try {
            Bitmap bitmapFrameFromCanvas = z ? INSTANCE.frameFromCanvas(str) : INSTANCE.bitmapFromImage(str);
            if (bitmapFrameFromCanvas == null) {
                register$lambda$0$0$answer(yl3Var, new is0(14, result, str));
            } else {
                WallpaperManager.getInstance(mainActivity).setBitmap(INSTANCE.fitToScreen(bitmapFrameFromCanvas, mainActivity), null, true, 1);
                register$lambda$0$0$answer(yl3Var, new C2465le(result, 26));
            }
        } catch (Exception e) {
            register$lambda$0$0$answer(yl3Var, new is0(15, result, e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit register$lambda$0$0$1(MethodChannel.Result result, String str) {
        result.error("DECODE", "no bitmap for " + str, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit register$lambda$0$0$2(MethodChannel.Result result) {
        result.success(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit register$lambda$0$0$3(MethodChannel.Result result, Exception exc) {
        result.error("FAIL", exc.getMessage(), null);
        return Unit.INSTANCE;
    }

    private static final void register$lambda$0$0$answer(yl3 yl3Var, l91 l91Var) {
        main.post(new ul2(22, yl3Var, l91Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void register$lambda$0$0$answer$0(yl3 yl3Var, l91 l91Var) {
        if (yl3Var.f19827a) {
            return;
        }
        yl3Var.f19827a = true;
        l91Var.invoke();
    }

    public final void register(FlutterEngine flutterEngine, MainActivity mainActivity) {
        flutterEngine.getClass();
        mainActivity.getClass();
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL).setMethodCallHandler(new lf2(mainActivity, 4));
    }
}
