package com.twittervideodownloader

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/**
 * Service for downloading Twitter/X videos
 * This uses multiple fallback methods to extract video URLs
 */
object VideoDownloadService {
    
    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()
    
    /**
     * Get video URL from tweet using multiple methods
     */
    suspend fun getVideoUrl(tweetId: String): Result<String> = withContext(Dispatchers.IO) {
        try {
            // Method 1: Try using Twitter syndication API (no auth required)
            val syndicationResult = getSyndicationVideoUrl(tweetId)
            if (syndicationResult.isSuccess) {
                return@withContext syndicationResult
            }
            
            // Method 2: Try using a third-party API service
            val thirdPartyResult = getThirdPartyVideoUrl(tweetId)
            if (thirdPartyResult.isSuccess) {
                return@withContext thirdPartyResult
            }
            
            Result.failure(Exception("Unable to fetch video URL. Please try another method."))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Method 1: Use Twitter's syndication endpoint
     */
    private suspend fun getSyndicationVideoUrl(tweetId: String): Result<String> = withContext(Dispatchers.IO) {
        try {
            val url = "https://cdn.syndication.twimg.com/tweet-result?id=$tweetId&lang=en"
            
            val request = Request.Builder()
                .url(url)
                .header("User-Agent", "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36")
                .build()
            
            val response = client.newCall(request).execute()
            
            if (!response.isSuccessful) {
                return@withContext Result.failure(Exception("Failed to fetch tweet data"))
            }
            
            val responseBody = response.body?.string() ?: ""
            val json = JSONObject(responseBody)
            
            // Navigate through JSON to find video
            if (json.has("mediaDetails")) {
                val mediaDetails = json.getJSONArray("mediaDetails")
                for (i in 0 until mediaDetails.length()) {
                    val media = mediaDetails.getJSONObject(i)
                    if (media.has("video_info")) {
                        val videoInfo = media.getJSONObject("video_info")
                        val variants = videoInfo.getJSONArray("variants")
                        
                        // Find highest quality mp4 video
                        var bestUrl = ""
                        var maxBitrate = 0
                        
                        for (j in 0 until variants.length()) {
                            val variant = variants.getJSONObject(j)
                            if (variant.optString("content_type") == "video/mp4") {
                                val bitrate = variant.optInt("bitrate", 0)
                                if (bitrate > maxBitrate) {
                                    maxBitrate = bitrate
                                    bestUrl = variant.getString("url")
                                }
                            }
                        }
                        
                        if (bestUrl.isNotEmpty()) {
                            return@withContext Result.success(bestUrl)
                        }
                    }
                }
            }
            
            Result.failure(Exception("No video found in tweet"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Method 2: Use third-party API as fallback
     * Note: You would need to implement a specific API here
     * Popular options include:
     * - twdownload.net API
     * - savetweetvid.com API
     * - downloadtwittervideo.com API
     */
    private suspend fun getThirdPartyVideoUrl(tweetId: String): Result<String> = withContext(Dispatchers.IO) {
        try {
            // Example implementation using a hypothetical API
            // Replace with actual API endpoint
            val apiUrl = "https://api.example.com/download?id=$tweetId"
            
            val request = Request.Builder()
                .url(apiUrl)
                .header("User-Agent", "Mozilla/5.0")
                .build()
            
            val response = client.newCall(request).execute()
            
            if (!response.isSuccessful) {
                return@withContext Result.failure(Exception("API request failed"))
            }
            
            val responseBody = response.body?.string() ?: ""
            val json = JSONObject(responseBody)
            
            // Parse response based on API structure
            if (json.has("video_url")) {
                return@withContext Result.success(json.getString("video_url"))
            }
            
            Result.failure(Exception("No video URL in API response"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Extract tweet ID from various URL formats
     */
    fun extractTweetId(url: String): String? {
        val patterns = listOf(
            Regex("(?:twitter|x)\\.com/[^/]+/status/(\\d+)"),
            Regex("mobile\\.(?:twitter|x)\\.com/[^/]+/status/(\\d+)"),
            Regex("\\b(\\d{19})\\b") // Direct tweet ID
        )
        
        for (pattern in patterns) {
            val match = pattern.find(url)
            if (match != null) {
                return match.groupValues[1]
            }
        }
        return null
    }
    
    /**
     * Validate if URL is a valid Twitter/X URL
     */
    fun isValidTwitterUrl(url: String): Boolean {
        val twitterPattern = Regex("(?:https?://)?(?:www\\.|mobile\\.)?(?:twitter|x)\\.com/[^/]+/status/\\d+")
        return twitterPattern.containsMatchIn(url) || url.matches(Regex("\\d{19}"))
    }
}
