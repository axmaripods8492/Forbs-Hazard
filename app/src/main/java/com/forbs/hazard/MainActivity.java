// Java 17 | Forbs Hazard | Android API 23+ | Android WebView
package com.forbs.hazard;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

public final class MainActivity extends Activity {
    private static final String SITE = "https://hazard.forbsvpn.lol/hazard/";
    private static final String HOST = "hazard.forbsvpn.lol";
    private static final int BG = Color.rgb(16,17,22);
    private WebView web_view;
    private ProgressBar progress;
    private LinearLayout error_panel;
    private TextView error_text;
    private boolean page_failed;
    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        setVolumeControlStream(AudioManager.STREAM_MUSIC);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(12),dp(4),dp(4),dp(4));
        TextView title = new TextView(this);
        title.setText("Forbs Hazard"); title.setTextColor(Color.WHITE); title.setTextSize(19);
        header.addView(title,new LinearLayout.LayoutParams(0,dp(48),1));
        title.setGravity(Gravity.CENTER_VERTICAL);
        Button menu = new Button(this); menu.setText("Меню"); menu.setAllCaps(false);
        menu.setOnClickListener(v -> show_menu()); header.addView(menu);
        root.addView(header);
        progress = new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
        progress.setMax(100); root.addView(progress,new LinearLayout.LayoutParams(-1,dp(3)));
        error_panel = new LinearLayout(this); error_panel.setOrientation(LinearLayout.VERTICAL);
        error_panel.setGravity(Gravity.CENTER); error_panel.setPadding(dp(24),dp(24),dp(24),dp(24));
        error_text = new TextView(this); error_text.setTextColor(Color.WHITE); error_text.setTextSize(17);
        error_text.setGravity(Gravity.CENTER); error_panel.addView(error_text);
        Button retry = new Button(this); retry.setText("Повторить"); retry.setOnClickListener(v -> load_site());
        error_panel.addView(retry); error_panel.setVisibility(View.GONE);
        root.addView(error_panel,new LinearLayout.LayoutParams(-1,0,1));
        web_view = new WebView(this); web_view.setBackgroundColor(BG);
        root.addView(web_view,new LinearLayout.LayoutParams(-1,0,1));
        setContentView(root);
        WebSettings settings = web_view.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setSupportMultipleWindows(false);
        web_view.setWebChromeClient(new WebChromeClient() {
            @Override public void onProgressChanged(WebView view,int value) {
                progress.setProgress(value); progress.setVisibility(value < 100 && !page_failed ? View.VISIBLE : View.GONE);
            }
        });
        web_view.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view,WebResourceRequest request) {
                return request.isForMainFrame() && handle_navigation(request.getUrl());
            }
            @SuppressWarnings("deprecation")
            @Override public boolean shouldOverrideUrlLoading(WebView view,String url) {
                return handle_navigation(Uri.parse(url));
            }
            @Override public void onReceivedError(WebView view,WebResourceRequest request,WebResourceError error) {
                if (request.isForMainFrame()) show_error("Сайт недоступен. Проверь интернет, DNS и HTTPS.");
            }
            @Override public void onReceivedHttpError(WebView view,WebResourceRequest request,WebResourceResponse response) {
                if (request.isForMainFrame()) show_error("Сервер вернул HTTP " + response.getStatusCode());
            }
        });
        load_site();
    }

    private static boolean trusted(Uri url) {
        return "https".equalsIgnoreCase(url.getScheme()) && HOST.equalsIgnoreCase(url.getHost()) && (url.getPort() == -1 || url.getPort() == 443);
    }
    private boolean handle_navigation(Uri url) {
        if (trusted(url)) return false;
        if ("https".equalsIgnoreCase(url.getScheme()) || "tg".equalsIgnoreCase(url.getScheme())) open_external(url.toString());
        return true;
    }
    private void load_site() {
        page_failed=false; error_panel.setVisibility(View.GONE); web_view.setVisibility(View.VISIBLE);
        progress.setVisibility(View.VISIBLE); web_view.loadUrl(SITE);
    }
    private void show_error(String message) {
        page_failed=true; progress.setVisibility(View.GONE); error_text.setText(message);
        web_view.setVisibility(View.GONE); error_panel.setVisibility(View.VISIBLE);
    }
    private void open_external(String url) {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
        catch (ActivityNotFoundException ex) { Toast.makeText(this,"Нет приложения для открытия ссылки",Toast.LENGTH_SHORT).show(); }
    }
    private void show_menu() {
        String[] items={"Обновить сайт","Новости @ForbsHazard","Канал @ForbsVPN","Бот @forbsvpn_bot","Поделиться","О приложении"};
        new AlertDialog.Builder(this).setTitle("Forbs Hazard").setItems(items,(dialog,index)-> {
            switch(index) {
                case 0: load_site(); break;
                case 1: open_external("https://t.me/ForbsHazard"); break;
                case 2: open_external("https://t.me/ForbsVPN"); break;
                case 3: open_external("https://t.me/forbsvpn_bot"); break;
                case 4: startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT,"Forbs Hazard\n"+SITE),"Поделиться")); break;
                case 5: new AlertDialog.Builder(this).setTitle("Forbs Hazard 1.0.0").setMessage("Веб-приложение звуковых сигналов. Требуется интернет. Используйте звуки безопасно, не имитируя реальные экстренные ситуации. Вход управляется сайтом.").setPositiveButton("OK",null).show(); break;
            }
        }).show();
    }
    @Override public void onBackPressed() {
        if (!page_failed && web_view.canGoBack()) web_view.goBack(); else super.onBackPressed();
    }
    @Override protected void onPause() {
        super.onPause();
        if (web_view != null) {
            web_view.evaluateJavascript("document.querySelectorAll('audio,video').forEach(e=>e.pause())",null);
            web_view.onPause();
        }
    }
    @Override protected void onResume() { super.onResume(); if(web_view!=null) web_view.onResume(); }
    @Override protected void onDestroy() {
        if(web_view!=null) {
            web_view.stopLoading();
            if (web_view.getParent() instanceof android.view.ViewGroup) ((android.view.ViewGroup)web_view.getParent()).removeView(web_view);
            web_view.destroy(); web_view=null;
        }
        super.onDestroy();
    }
}
