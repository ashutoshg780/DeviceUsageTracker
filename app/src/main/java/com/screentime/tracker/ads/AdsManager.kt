package com.screentime.tracker.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.google.android.gms.ads.*
import com.google.android.gms.ads.appopen.AppOpenAd
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.screentime.tracker.R
import com.screentime.tracker.utils.Constants

class AdsManager(private val context: Context) {

    private val remoteConfig = FirebaseRemoteConfig.getInstance()
    private val prefs = context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)

    private var admobInterstitial: InterstitialAd? = null
    private var admobAppOpenAd: AppOpenAd? = null
    private var admobRewardedAd: RewardedAd? = null

    private var isShowingAd = false
    private var interstitialCounter = 0

    companion object {
        private const val TAG = "AdsManager"
    }

    fun initialize() {
        loadInterstitialCounter()
    }

    // ============ Remote Config Helpers ============

    private fun isAdsEnabled(): Boolean {
        return remoteConfig.getBoolean(Constants.RC_ADS_GLOBAL_ENABLE)
    }

    private fun getSplashAdType(): String {
        return remoteConfig.getString(Constants.RC_SPLASH_AD_TYPE)
    }

    private fun isHomeInterstitialEnabled(): Boolean {
        return remoteConfig.getBoolean(Constants.RC_HOME_INTERSTITIAL_ENABLE)
    }

    private fun getInterstitialCounter(): Int {
        return remoteConfig.getLong(Constants.RC_HOME_INTERSTITIAL_COUNTER).toInt()
    }

    private fun isBannerEnabled(): Boolean {
        return remoteConfig.getBoolean(Constants.RC_BANNER_ENABLE)
    }

    private fun isNativeEnabled(): Boolean {
        return remoteConfig.getBoolean(Constants.RC_NATIVE_ENABLE)
    }

    private fun isRewardedEnabled(): Boolean {
        return remoteConfig.getBoolean(Constants.RC_REWARDED_ENABLE)
    }

    // ============ Counter Management ============

    private fun loadInterstitialCounter() {
        interstitialCounter = prefs.getInt(Constants.PREFS_INTERSTITIAL_COUNTER, 0)
    }

    private fun saveInterstitialCounter() {
        prefs.edit().putInt(Constants.PREFS_INTERSTITIAL_COUNTER, interstitialCounter).apply()
    }

    fun incrementCounter() {
        interstitialCounter++
        saveInterstitialCounter()
        Log.d(TAG, "Counter incremented: $interstitialCounter")
    }

    private fun resetCounter() {
        interstitialCounter = 0
        saveInterstitialCounter()
        Log.d(TAG, "Counter reset")
    }

    fun shouldShowInterstitial(): Boolean {
        val threshold = getInterstitialCounter()
        return isAdsEnabled() && isHomeInterstitialEnabled() && interstitialCounter >= threshold
    }

    // ============ Banner Ads ============

    fun loadBannerAd(adView: com.google.android.gms.ads.AdView) {
        if (!isAdsEnabled() || !isBannerEnabled()) {
            adView.visibility = View.GONE
            return
        }

        adView.visibility = View.VISIBLE
        adView.loadAd(AdRequest.Builder().build())
    }

    // ============ Interstitial Ads ============

    fun loadInterstitialAd() {
        if (!isAdsEnabled()) return

        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            context,
            Constants.ADMOB_INTERSTITIAL_ID,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    admobInterstitial = ad
                    Log.d(TAG, "AdMob Interstitial loaded")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.e(TAG, "AdMob Interstitial failed: ${error.message}")
                    admobInterstitial = null
                }
            }
        )
    }

    fun showInterstitial(activity: Activity, onAdClosed: (() -> Unit)? = null) {
        if (!shouldShowInterstitial()) {
            onAdClosed?.invoke()
            return
        }

        if (isShowingAd) {
            onAdClosed?.invoke()
            return
        }

        if (admobInterstitial != null) {
            showAdmobInterstitial(activity, onAdClosed)
        } else {
            onAdClosed?.invoke()
        }
    }

    private fun showAdmobInterstitial(activity: Activity, onAdClosed: (() -> Unit)?) {
        admobInterstitial?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                isShowingAd = false
                admobInterstitial = null
                resetCounter()
                loadInterstitialAd()
                onAdClosed?.invoke()
            }

            override fun onAdFailedToShowFullScreenContent(error: com.google.android.gms.ads.AdError) {
                isShowingAd = false
                admobInterstitial = null
                onAdClosed?.invoke()
            }

            override fun onAdShowedFullScreenContent() {
                isShowingAd = true
            }
        }

        admobInterstitial?.show(activity)
    }

    // ============ App Open Ads ============

    fun loadAppOpenAd() {
        if (!isAdsEnabled()) return

        val adRequest = AdRequest.Builder().build()
        AppOpenAd.load(
            context,
            Constants.ADMOB_APP_OPEN_ID,
            adRequest,
            object : AppOpenAd.AppOpenAdLoadCallback() {
                override fun onAdLoaded(ad: AppOpenAd) {
                    admobAppOpenAd = ad
                    Log.d(TAG, "App Open Ad loaded")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.e(TAG, "App Open Ad failed: ${error.message}")
                }
            }
        )
    }

    fun showAppOpenAd(activity: Activity, onAdClosed: (() -> Unit)? = null) {
        if (admobAppOpenAd == null || isShowingAd) {
            onAdClosed?.invoke()
            return
        }

        admobAppOpenAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                isShowingAd = false
                admobAppOpenAd = null
                onAdClosed?.invoke()
            }

            override fun onAdFailedToShowFullScreenContent(error: com.google.android.gms.ads.AdError) {
                isShowingAd = false
                admobAppOpenAd = null
                onAdClosed?.invoke()
            }

            override fun onAdShowedFullScreenContent() {
                isShowingAd = true
            }
        }

        admobAppOpenAd?.show(activity)
    }

    fun showSplashAd(activity: Activity, onAdClosed: () -> Unit) {
        if (!isAdsEnabled()) {
            onAdClosed()
            return
        }

        when (getSplashAdType()) {
            Constants.AD_TYPE_INTERSTITIAL -> {
                if (admobInterstitial != null) {
                    showAdmobInterstitial(activity, onAdClosed)
                } else {
                    loadInterstitialAd()
                    onAdClosed()
                }
            }
            Constants.AD_TYPE_APP_OPEN -> {
                showAppOpenAd(activity, onAdClosed)
            }
            else -> onAdClosed()
        }
    }

    // ============ Native Ads ============

    fun loadNativeAd(nativeAdView: NativeAdView, onAdLoaded: ((NativeAd) -> Unit)? = null) {
        if (!isAdsEnabled() || !isNativeEnabled()) {
            nativeAdView.visibility = View.GONE
            return
        }

        val adLoader = AdLoader.Builder(context, Constants.ADMOB_NATIVE_ID)
            .forNativeAd { ad ->
                populateNativeAdView(ad, nativeAdView)
                onAdLoaded?.invoke(ad)
            }
            .withAdListener(object : com.google.android.gms.ads.AdListener() {
                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.e(TAG, "Native Ad failed: ${error.message}")
                    nativeAdView.visibility = View.GONE
                }
            })
            .build()

        adLoader.loadAd(AdRequest.Builder().build())
    }

    private fun populateNativeAdView(nativeAd: NativeAd, nativeAdView: NativeAdView) {
        nativeAdView.visibility = View.VISIBLE

        nativeAdView.headlineView = nativeAdView.findViewById(R.id.ad_headline)
        nativeAdView.bodyView = nativeAdView.findViewById(R.id.ad_body)
        nativeAdView.callToActionView = nativeAdView.findViewById(R.id.ad_call_to_action)
        nativeAdView.iconView = nativeAdView.findViewById(R.id.ad_icon)

        (nativeAdView.headlineView as? TextView)?.text = nativeAd.headline
        (nativeAdView.bodyView as? TextView)?.text = nativeAd.body
        (nativeAdView.callToActionView as? Button)?.text = nativeAd.callToAction

        nativeAd.icon?.let {
            (nativeAdView.iconView as? ImageView)?.setImageDrawable(it.drawable)
        }

        nativeAdView.setNativeAd(nativeAd)
    }

    // ============ Rewarded Ads ============

    fun loadRewardedAd() {
        if (!isAdsEnabled() || !isRewardedEnabled()) return

        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(
            context,
            Constants.ADMOB_REWARDED_ID,
            adRequest,
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    admobRewardedAd = ad
                    Log.d(TAG, "Rewarded Ad loaded")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.e(TAG, "Rewarded Ad failed: ${error.message}")
                    admobRewardedAd = null
                }
            }
        )
    }

    fun showRewardedAd(activity: Activity, onRewarded: (Int) -> Unit, onAdClosed: () -> Unit) {
        if (admobRewardedAd == null) {
            onAdClosed()
            return
        }

        admobRewardedAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                admobRewardedAd = null
                loadRewardedAd()
                onAdClosed()
            }

            override fun onAdFailedToShowFullScreenContent(error: com.google.android.gms.ads.AdError) {
                admobRewardedAd = null
                onAdClosed()
            }
        }

        admobRewardedAd?.show(activity) { rewardItem ->
            onRewarded(rewardItem.amount)
        }
    }
}