package com.pichillilorenzo.flutter_inappwebview_android.webview;

import android.os.Handler;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.pichillilorenzo.flutter_inappwebview_android.AbstractC1129a;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.content_blocker.AbstractC1137a;
import com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobController;
import com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobManager;
import com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobSettings;
import com.pichillilorenzo.flutter_inappwebview_android.types.JavaScriptHandlerFunctionData;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebView;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.ba0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class JavaScriptBridgeInterface {
    private static final String LOG_TAG = "JSBridgeInterface";
    private final String expectedBridgeSecret;
    private InAppWebView inAppWebView;

    public JavaScriptBridgeInterface(InAppWebView inAppWebView, String str) {
        this.inAppWebView = inAppWebView;
        this.expectedBridgeSecret = str;
    }

    @JavascriptInterface
    public void _callHandler(String str) {
        if (this.inAppWebView == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("handlerName") || jSONObject.isNull("handlerName")) {
                Log.d(LOG_TAG, "handlerName is null or undefined");
                return;
            }
            final String strOptString = jSONObject.optString("handlerName");
            String strOptString2 = jSONObject.optString("_bridgeSecret");
            final Integer numValueOf = Integer.valueOf(jSONObject.optInt("_callHandlerID"));
            final String strOptString3 = jSONObject.optString(TtmlNode.ATTR_TTS_ORIGIN);
            final String strOptString4 = jSONObject.optString("requestUrl");
            boolean zOptBoolean = jSONObject.optBoolean("isMainFrame");
            final Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
            final String strOptString5 = jSONObject.optString("args");
            if (!this.expectedBridgeSecret.equals(strOptString2)) {
                vc4.m10669v("Bridge access attempt with wrong secret token, possibly from malicious code from origin: ", strOptString3, LOG_TAG);
                return;
            }
            Set<Pattern> set = this.inAppWebView.customSettings.javaScriptHandlersOriginAllowList;
            if (set != null) {
                Iterator<Pattern> it = set.iterator();
                do {
                    if (!it.hasNext()) {
                        vc4.m10669v("Bridge access attempt from an origin not allowed: ", strOptString3, LOG_TAG);
                        return;
                    }
                } while (!it.next().matcher(strOptString3).matches());
            }
            if (!this.inAppWebView.customSettings.javaScriptHandlersForMainFrameOnly.booleanValue() || zOptBoolean) {
                new Handler(this.inAppWebView.getWebViewLooper()).post(new Runnable() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.JavaScriptBridgeInterface.2
                    @Override // java.lang.Runnable
                    public void run() {
                        WebViewChannelDelegate webViewChannelDelegate;
                        if (JavaScriptBridgeInterface.this.inAppWebView == null) {
                            return;
                        }
                        String str2 = strOptString;
                        str2.getClass();
                        switch (str2) {
                            case "evaluateJavaScriptWithContentWorld":
                                try {
                                    JSONObject jSONObject2 = new JSONArray(strOptString5).getJSONObject(0);
                                    String string = jSONObject2.getString("resultUuid");
                                    ValueCallback<String> valueCallback = JavaScriptBridgeInterface.this.inAppWebView.evaluateJavaScriptContentWorldCallbacks.get(string);
                                    if (valueCallback != null) {
                                        valueCallback.onReceiveValue(jSONObject2.has("value") ? jSONObject2.get("value").toString() : "null");
                                        JavaScriptBridgeInterface.this.inAppWebView.evaluateJavaScriptContentWorldCallbacks.remove(string);
                                    }
                                    break;
                                } catch (JSONException e) {
                                    Log.e(JavaScriptBridgeInterface.LOG_TAG, "", e);
                                    break;
                                }
                                break;
                            case "onPrintRequest":
                                PrintJobSettings printJobSettings = new PrintJobSettings();
                                printJobSettings.handledByClient = Boolean.TRUE;
                                final String strPrintCurrentPage = JavaScriptBridgeInterface.this.inAppWebView.printCurrentPage(printJobSettings);
                                InAppWebView inAppWebView = JavaScriptBridgeInterface.this.inAppWebView;
                                if (inAppWebView != null && (webViewChannelDelegate = inAppWebView.channelDelegate) != null) {
                                    webViewChannelDelegate.onPrintRequest(inAppWebView.getUrl(), strPrintCurrentPage, new WebViewChannelDelegate.PrintRequestCallback() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.JavaScriptBridgeInterface.2.1
                                        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, com.pichillilorenzo.flutter_inappwebview_android.types.ICallbackResult
                                        public void defaultBehaviour(Boolean bool) {
                                            InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin;
                                            PrintJobManager printJobManager;
                                            PrintJobController printJobController;
                                            InAppWebView inAppWebView2 = JavaScriptBridgeInterface.this.inAppWebView;
                                            if (inAppWebView2 == null || (inAppWebViewFlutterPlugin = inAppWebView2.plugin) == null || (printJobManager = inAppWebViewFlutterPlugin.printJobManager) == null || (printJobController = printJobManager.jobs.get(strPrintCurrentPage)) == null) {
                                                return;
                                            }
                                            printJobController.disposeNoCancel();
                                        }

                                        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, io.flutter.plugin.common.MethodChannel.Result
                                        public void error(String str3, String str4, Object obj) {
                                            StringBuilder sbM2631a = AbstractC1129a.m2631a(str3, ", ");
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            AbstractC1170a.m2636a(sbM2631a, str4, JavaScriptBridgeInterface.LOG_TAG);
                                            defaultBehaviour((Boolean) null);
                                        }

                                        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, com.pichillilorenzo.flutter_inappwebview_android.types.ICallbackResult
                                        public boolean nonNullSuccess(Boolean bool) {
                                            return !bool.booleanValue();
                                        }
                                    });
                                    break;
                                }
                                break;
                            case "callAsyncJavaScript":
                                try {
                                    JSONObject jSONObject3 = new JSONArray(strOptString5).getJSONObject(0);
                                    String string2 = jSONObject3.getString("resultUuid");
                                    ValueCallback<String> valueCallback2 = JavaScriptBridgeInterface.this.inAppWebView.callAsyncJavaScriptCallbacks.get(string2);
                                    if (valueCallback2 != null) {
                                        valueCallback2.onReceiveValue(jSONObject3.toString());
                                        JavaScriptBridgeInterface.this.inAppWebView.callAsyncJavaScriptCallbacks.remove(string2);
                                    }
                                    break;
                                } catch (JSONException e2) {
                                    Log.e(JavaScriptBridgeInterface.LOG_TAG, "", e2);
                                    break;
                                }
                                break;
                            default:
                                if (JavaScriptBridgeInterface.this.inAppWebView.channelDelegate != null) {
                                    JavaScriptBridgeInterface.this.inAppWebView.channelDelegate.onCallJsHandler(strOptString, new JavaScriptHandlerFunctionData(strOptString3, strOptString4, boolValueOf.booleanValue(), strOptString5), new WebViewChannelDelegate.CallJsHandlerCallback() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.JavaScriptBridgeInterface.2.2
                                        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, com.pichillilorenzo.flutter_inappwebview_android.types.ICallbackResult
                                        public void defaultBehaviour(Object obj) {
                                            if (JavaScriptBridgeInterface.this.inAppWebView == null) {
                                                return;
                                            }
                                            StringBuilder sbM2632a = AbstractC1137a.m2632a(new StringBuilder("if (window."), "[");
                                            sbM2632a.append(numValueOf);
                                            sbM2632a.append("] != null) { window.");
                                            StringBuilder sbM2632a2 = AbstractC1137a.m2632a(sbM2632a, "[");
                                            sbM2632a2.append(numValueOf);
                                            sbM2632a2.append("].resolve(");
                                            sbM2632a2.append(obj);
                                            sbM2632a2.append("); delete window.");
                                            StringBuilder sbM2632a3 = AbstractC1137a.m2632a(sbM2632a2, "[");
                                            sbM2632a3.append(numValueOf);
                                            sbM2632a3.append("]; }");
                                            JavaScriptBridgeInterface.this.inAppWebView.evaluateJavascript(sbM2632a3.toString(), null);
                                        }

                                        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, io.flutter.plugin.common.MethodChannel.Result
                                        public void error(String str3, String str4, Object obj) {
                                            StringBuilder sbM1381t = ba0.m1381t(str3);
                                            sbM1381t.append(str4 != null ? ", ".concat(str4) : "");
                                            String string3 = sbM1381t.toString();
                                            Log.e(JavaScriptBridgeInterface.LOG_TAG, string3);
                                            if (JavaScriptBridgeInterface.this.inAppWebView == null) {
                                                return;
                                            }
                                            StringBuilder sbM2632a = AbstractC1137a.m2632a(new StringBuilder("if (window."), "[");
                                            sbM2632a.append(numValueOf);
                                            sbM2632a.append("] != null) { window.");
                                            StringBuilder sbM2632a2 = AbstractC1137a.m2632a(sbM2632a, "[");
                                            sbM2632a2.append(numValueOf);
                                            sbM2632a2.append("].reject(new Error(");
                                            sbM2632a2.append(JSONObject.quote(string3));
                                            sbM2632a2.append(")); delete window.");
                                            StringBuilder sbM2632a3 = AbstractC1137a.m2632a(sbM2632a2, "[");
                                            sbM2632a3.append(numValueOf);
                                            sbM2632a3.append("]; }");
                                            JavaScriptBridgeInterface.this.inAppWebView.evaluateJavascript(sbM2632a3.toString(), null);
                                        }
                                    });
                                    return;
                                }
                                return;
                        }
                        if (JavaScriptBridgeInterface.this.inAppWebView != null) {
                            StringBuilder sbM2632a = AbstractC1137a.m2632a(new StringBuilder("if (window."), "[");
                            sbM2632a.append(numValueOf);
                            sbM2632a.append("] != null) { window.");
                            StringBuilder sbM2632a2 = AbstractC1137a.m2632a(sbM2632a, "[");
                            sbM2632a2.append(numValueOf);
                            sbM2632a2.append("].resolve(); delete window.");
                            StringBuilder sbM2632a3 = AbstractC1137a.m2632a(sbM2632a2, "[");
                            sbM2632a3.append(numValueOf);
                            sbM2632a3.append("]; }");
                            JavaScriptBridgeInterface.this.inAppWebView.evaluateJavascript(sbM2632a3.toString(), null);
                        }
                    }
                });
            } else {
                vc4.m10669v("Bridge access attempt from a sub-frame origin: ", strOptString3, LOG_TAG);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(LOG_TAG, "Cannot convert jsonStringifiedData parameter of _callHandler method to a valid JSONObject");
        }
    }

    @JavascriptInterface
    public void _hideContextMenu() {
        if (this.inAppWebView == null) {
            return;
        }
        new Handler(this.inAppWebView.getWebViewLooper()).post(new Runnable() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.JavaScriptBridgeInterface.1
            @Override // java.lang.Runnable
            public void run() {
                InAppWebView inAppWebView = JavaScriptBridgeInterface.this.inAppWebView;
                if (inAppWebView == null || inAppWebView.floatingContextMenu == null) {
                    return;
                }
                inAppWebView.hideContextMenu();
            }
        });
    }

    public void dispose() {
        this.inAppWebView = null;
    }
}
