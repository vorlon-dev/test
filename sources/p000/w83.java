package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import androidx.media3.common.C0104C;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.auth.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w83 implements MethodChannel.MethodCallHandler, FlutterPlugin {
    public static final v83 Companion = new v83();

    /* JADX INFO: renamed from: a */
    public Context f18148a;

    /* JADX INFO: renamed from: b */
    public MethodChannel f18149b;

    /* JADX INFO: renamed from: b */
    public static String m10853b(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArrDigest.length * 2];
        int length = bArrDigest.length;
        for (int i = 0; i < length; i++) {
            byte b = bArrDigest[i];
            int i2 = i * 2;
            cArr2[i2] = cArr[(b & 255) >>> 4];
            cArr2[i2 + 1] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    /* JADX INFO: renamed from: a */
    public final String m10854a(PackageManager packageManager) {
        try {
            int i = Build.VERSION.SDK_INT;
            Context context = this.f18148a;
            if (i < 28) {
                context.getClass();
                Signature[] signatureArr = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr != null && signatureArr.length != 0 && AbstractC2606oe.m8109y(signatureArr) != null) {
                    byte[] byteArray = ((Signature) AbstractC2606oe.m8109y(signatureArr)).toByteArray();
                    byteArray.getClass();
                    return m10853b(byteArray);
                }
                return null;
            }
            context.getClass();
            SigningInfo signingInfo = packageManager.getPackageInfo(context.getPackageName(), C0104C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
            if (signingInfo == null) {
                return null;
            }
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                apkContentsSigners.getClass();
                byte[] byteArray2 = ((Signature) AbstractC2606oe.m8109y(apkContentsSigners)).toByteArray();
                byteArray2.getClass();
                return m10853b(byteArray2);
            }
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            signingCertificateHistory.getClass();
            byte[] byteArray3 = ((Signature) AbstractC2606oe.m8109y(signingCertificateHistory)).toByteArray();
            byteArray3.getClass();
            return m10853b(byteArray3);
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        this.f18148a = flutterPluginBinding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dev.fluttercommunity.plus/package_info");
        this.f18149b = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        this.f18148a = null;
        MethodChannel methodChannel = this.f18149b;
        methodChannel.getClass();
        methodChannel.setMethodCallHandler(null);
        this.f18149b = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String string;
        CharSequence charSequenceLoadLabel;
        methodCall.getClass();
        result.getClass();
        try {
            if (!nz1.m7903b(methodCall.method, "getAll")) {
                result.notImplemented();
                return;
            }
            Context context = this.f18148a;
            context.getClass();
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.f18148a;
            context2.getClass();
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            String strM10854a = m10854a(packageManager);
            Context context3 = this.f18148a;
            context3.getClass();
            PackageManager packageManager2 = context3.getPackageManager();
            Context context4 = this.f18148a;
            context4.getClass();
            String packageName = context4.getPackageName();
            int i = Build.VERSION.SDK_INT;
            String initiatingPackageName = i >= 30 ? packageManager2.getInstallSourceInfo(packageName).getInitiatingPackageName() : packageManager2.getInstallerPackageName(packageName);
            long j = packageInfo.firstInstallTime;
            long j2 = packageInfo.lastUpdateTime;
            HashMap map = new HashMap();
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str = "";
            if (applicationInfo == null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null || (string = charSequenceLoadLabel.toString()) == null) {
                string = "";
            }
            map.put(Constants.APP_NAME, string);
            Context context5 = this.f18148a;
            context5.getClass();
            map.put("packageName", context5.getPackageName());
            String str2 = packageInfo.versionName;
            if (str2 != null) {
                str = str2;
            }
            map.put("version", str);
            map.put("buildNumber", String.valueOf(i >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
            if (strM10854a != null) {
                map.put("buildSignature", strM10854a);
            }
            if (initiatingPackageName != null) {
                map.put("installerStore", initiatingPackageName);
            }
            map.put("installTime", String.valueOf(j));
            map.put("updateTime", String.valueOf(j2));
            result.success(map);
        } catch (PackageManager.NameNotFoundException e) {
            result.error("Name not found", e.getMessage(), null);
        }
    }
}
