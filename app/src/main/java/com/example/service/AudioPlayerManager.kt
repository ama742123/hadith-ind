package com.example.service

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AudioPlayerState(
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val currentSurahNumber: Int = 0,
    val currentAyahNumber: Int = 0,
    val surahName: String = "",
    val reciterName: String = "মিশারী রাশিদ আল-আফাসী (Mishary Rashid Alafasy)",
    val progressMs: Int = 0,
    val durationMs: Int = 0,
    val isRepeatAyah: Boolean = false,
    val isRepeatSurah: Boolean = false,
    val errorMessage: String? = null
)

class AudioPlayerManager(private val context: Context) {

    private var mediaPlayer: MediaPlayer? = null
    private val handler = Handler(Looper.getMainLooper())
    private var progressRunnable: Runnable? = null

    private val _playerState = MutableStateFlow(AudioPlayerState())
    val playerState: StateFlow<AudioPlayerState> = _playerState.asStateFlow()

    private var onAyahCompletedListener: ((Int, Int) -> Unit)? = null

    fun setOnAyahCompletedListener(listener: (Int, Int) -> Unit) {
        onAyahCompletedListener = listener
    }

    fun setReciterName(name: String) {
        _playerState.value = _playerState.value.copy(reciterName = name)
    }

    fun playAyah(surahNumber: Int, ayahNumber: Int, surahName: String, audioUrl: String) {
        release()

        _playerState.value = _playerState.value.copy(
            isBuffering = true,
            currentSurahNumber = surahNumber,
            currentAyahNumber = ayahNumber,
            surahName = surahName,
            errorMessage = null
        )

        try {
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(audioUrl)
                setOnPreparedListener { mp ->
                    mp.start()
                    _playerState.value = _playerState.value.copy(
                        isPlaying = true,
                        isBuffering = false,
                        durationMs = mp.duration
                    )
                    startProgressTracker()
                }
                setOnCompletionListener {
                    stopProgressTracker()
                    if (_playerState.value.isRepeatAyah) {
                        playAyah(surahNumber, ayahNumber, surahName, audioUrl)
                    } else {
                        _playerState.value = _playerState.value.copy(isPlaying = false, progressMs = 0)
                        onAyahCompletedListener?.invoke(surahNumber, ayahNumber)
                    }
                }
                setOnErrorListener { _, what, extra ->
                    _playerState.value = _playerState.value.copy(
                        isPlaying = false,
                        isBuffering = false,
                        errorMessage = "অডিও প্লে করতে সমস্যা হয়েছে (কোড: $what/$extra)"
                    )
                    true
                }
                prepareAsync()
            }
            mediaPlayer = player
        } catch (e: Exception) {
            _playerState.value = _playerState.value.copy(
                isPlaying = false,
                isBuffering = false,
                errorMessage = e.localizedMessage ?: "অডিও লোড করা যায়নি"
            )
        }
    }

    fun pause() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.pause()
                _playerState.value = _playerState.value.copy(isPlaying = false)
            }
        }
    }

    fun resume() {
        mediaPlayer?.let {
            it.start()
            _playerState.value = _playerState.value.copy(isPlaying = true)
            startProgressTracker()
        }
    }

    fun togglePlayPause() {
        if (_playerState.value.isPlaying) {
            pause()
        } else {
            resume()
        }
    }

    fun toggleRepeatAyah() {
        _playerState.value = _playerState.value.copy(
            isRepeatAyah = !_playerState.value.isRepeatAyah
        )
    }

    fun toggleRepeatSurah() {
        _playerState.value = _playerState.value.copy(
            isRepeatSurah = !_playerState.value.isRepeatSurah
        )
    }

    fun seekTo(progressMs: Int) {
        mediaPlayer?.seekTo(progressMs)
        _playerState.value = _playerState.value.copy(progressMs = progressMs)
    }

    private fun startProgressTracker() {
        stopProgressTracker()
        progressRunnable = object : Runnable {
            override fun run() {
                mediaPlayer?.let { mp ->
                    if (mp.isPlaying) {
                        _playerState.value = _playerState.value.copy(progressMs = mp.currentPosition)
                        handler.postDelayed(this, 500)
                    }
                }
            }
        }
        progressRunnable?.let { handler.post(it) }
    }

    private fun stopProgressTracker() {
        progressRunnable?.let { handler.removeCallbacks(it) }
        progressRunnable = null
    }

    fun stop() {
        stopProgressTracker()
        mediaPlayer?.stop()
        _playerState.value = _playerState.value.copy(isPlaying = false, progressMs = 0)
    }

    fun release() {
        stopProgressTracker()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
