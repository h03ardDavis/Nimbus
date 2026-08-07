package com.roxok.nimbus.ui.screen.playerScreen.data

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import androidx.lifecycle.ViewModel
import jakarta.inject.Inject

class PlayerViewModel @Inject constructor(

): ViewModel() {
    private var _player: MediaPlayer? = null

    private fun initPlayer(context: Context, uri: Uri) {
        _player = MediaPlayer().apply {
            setDataSource(context,uri)
            prepare()

            audioSessionId
        }
    }

    private fun play() {
        _player?.start()
    }

    private fun pause() {
        _player?.pause()
    }

    private fun stop() {
        _player?.stop()
        _player?.reset()
        _player?.release()
        _player = null
    }

    private fun seek(position: Int) {
        _player?.seekTo((position))
    }
}