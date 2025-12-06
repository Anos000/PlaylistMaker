package com.example.playlistmaker.network

import com.example.playlistmaker.model.Track
import com.example.playlistmaker.util.TimeFormatter

object TrackMapper {
    fun map(apiTrack: ApiTrack): Track {
        return Track(
            trackId = apiTrack.trackId ?: 0,
            trackName = apiTrack.trackName ?: "",
            artistName = apiTrack.artistName ?: "",
            trackTime = TimeFormatter.formatTime(apiTrack.trackTimeMillis),
            artworkUrl100 = apiTrack.artworkUrl100
        )
    }
}