package com.example.qollanma.audio

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.media.MediaPlayer
import android.util.Log

class AudioPlayer(private val context: Context) {

    private var player: MediaPlayer? = null

    fun play(assetPath: String, onCompletion: (() -> Unit)? = null) {
        stop()
        try {
            val afd: AssetFileDescriptor = context.assets.openFd(assetPath)
            player = MediaPlayer().apply {
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                prepare()
                setOnCompletionListener {
                    onCompletion?.invoke()
                    release()
                    player = null
                }
                start()
            }
            afd.close()
        } catch (e: Exception) {
            Log.e("AudioPlayer", "Audio o'ynatishda xato: $assetPath", e)
        }
    }

    fun setSpeed(speed: Float) {
        try {
            player?.let {
                if (it.isPlaying) {
                    val params = it.playbackParams
                    params.speed = speed
                    it.playbackParams = params
                }
            }
        } catch (_: Exception) { }
    }

    fun stop() {
        try {
            player?.let {
                if (it.isPlaying) it.stop()
                it.release()
            }
        } catch (_: Exception) { }
        player = null
    }
}
