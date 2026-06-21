package com.ahmed.youtubevideosearch.model

data class YouTubeResponse(
    val items: List<VideoItem> = emptyList()
)

data class VideoItem(
    val id: Id?,
    val snippet: Snippet
)

data class Id(
    val videoId: String?
)

data class Snippet(
    val title: String?,
    val description: String?,
    val channelTitle: String?,
    val publishedAt: String?,
    val thumbnails: Thumbnails?
)

data class Thumbnails(
    val default: Thumbnail?,
    val medium: Thumbnail?,
    val high: Thumbnail?
)

data class Thumbnail(
    val url: String?
)
