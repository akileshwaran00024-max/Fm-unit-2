package com.example.util

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient

object PrintHelper {
    // Keep reference briefly until print dialog starts to prevent premature GC of offscreen WebView
    private var activeWebView: WebView? = null

    fun printStudyGuide(context: Context) {
        val webView = WebView(context).apply {
            settings.javaScriptEnabled = true
            webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView, url: String) {
                    val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
                    if (printManager != null) {
                        val jobName = "CE25C12_Unit2_Fluid_Mechanics_Guide"
                        val adapter = view.createPrintDocumentAdapter(jobName)
                        val attrs = PrintAttributes.Builder()
                            .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
                            .setResolution(PrintAttributes.Resolution("pdf", "pdf", 300, 300))
                            .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
                            .build()
                        printManager.print(jobName, adapter, attrs)
                    }
                    activeWebView = null
                }
            }
        }
        activeWebView = webView
        webView.loadUrl("file:///android_asset/ce25c12_unit2_guide.html")
    }
}
