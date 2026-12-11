package com.pichillilorenzo.flutter_inappwebview_android.plugin_scripts_js;

import com.pichillilorenzo.flutter_inappwebview_android.types.PluginScript;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserScriptInjectionTime;
import java.util.Set;
import p000.yk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class PrintJS {
    public static final String PRINT_JS_PLUGIN_SCRIPT_GROUP_NAME = "IN_APP_WEBVIEW_PRINT_JS_PLUGIN_SCRIPT";

    public static PluginScript PRINT_JS_PLUGIN_SCRIPT(Set<String> set, boolean z) {
        return new PluginScript(PRINT_JS_PLUGIN_SCRIPT_GROUP_NAME, PRINT_JS_SOURCE(), UserScriptInjectionTime.AT_DOCUMENT_START, null, false, set, z);
    }

    public static String PRINT_JS_SOURCE() {
        return yk3.m11641b(".callHandler('onPrintRequest', window.location.href);  } else {     window.top.print();  }};", new StringBuilder("window.print = function() {  if (window.top == null || window.top === window) {     window."));
    }
}
